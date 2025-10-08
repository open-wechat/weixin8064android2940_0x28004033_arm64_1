package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.result.IntentSenderRequest;
import s3.m;

/* loaded from: classes12.dex */
public class e extends androidx.activity.result.h {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f4887i;

    public e(ComponentActivity componentActivity) {
        this.f4887i = componentActivity;
    }

    @Override // androidx.activity.result.h
    public void b(int i16, e0.b bVar, Object obj, m mVar) {
        Bundle bundleA;
        ComponentActivity componentActivity = this.f4887i;
        e0.a aVarB = bVar.b(componentActivity, obj);
        if (aVarB != null) {
            new Handler(Looper.getMainLooper()).post(new c(this, i16, aVarB));
            return;
        }
        Intent intentA = bVar.a(componentActivity, obj);
        if (intentA.getExtras() != null && intentA.getExtras().getClassLoader() == null) {
            intentA.setExtrasClassLoader(componentActivity.getClassLoader());
        }
        if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundleA = bundleExtra;
        } else {
            bundleA = mVar != null ? mVar.a() : null;
        }
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
            String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            s3.h.d(componentActivity, stringArrayExtra, i16);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
            int i17 = s3.h.f351581c;
            s3.a.b(componentActivity, intentA, i16, bundleA);
            return;
        }
        IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            IntentSender intentSender = intentSenderRequest.f4900d;
            Intent intent = intentSenderRequest.f4901e;
            int i18 = intentSenderRequest.f4902f;
            int i19 = intentSenderRequest.f4903g;
            int i26 = s3.h.f351581c;
            s3.a.c(componentActivity, intentSender, i16, intent, i18, i19, 0, bundleA);
        } catch (IntentSender.SendIntentException e16) {
            new Handler(Looper.getMainLooper()).post(new d(this, i16, e16));
        }
    }
}

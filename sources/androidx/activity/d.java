package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;

/* loaded from: classes11.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f4884d;

    /* renamed from: e */
    public final /* synthetic */ IntentSender.SendIntentException f4885e;

    /* renamed from: f */
    public final /* synthetic */ e f4886f;

    public d(e eVar, int i16, IntentSender.SendIntentException sendIntentException) {
        this.f4886f = eVar;
        this.f4884d = i16;
        this.f4885e = sendIntentException;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f4886f.a(this.f4884d, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f4885e));
    }
}

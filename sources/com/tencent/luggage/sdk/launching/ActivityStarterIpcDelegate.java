package com.tencent.luggage.sdk.launching;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.ResultReceiver;
import com.tencent.mm.plugin.appbrand.ipc.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class ActivityStarterIpcDelegate implements Parcelable {
    public static final Parcelable.Creator<ActivityStarterIpcDelegate> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public final ResultReceiver f29108d;

    public ActivityStarterIpcDelegate(final Activity activity) {
        this.f29108d = u0.a(new ResultReceiver(this, new Handler(Looper.getMainLooper())) { // from class: com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate.1
            @Override // android.support.v4.os.ResultReceiver
            public void a(int i16, Bundle bundle) {
                if (4660 != i16 || bundle == null) {
                    return;
                }
                bundle.setClassLoader(ActivityStarterIpcDelegate.class.getClassLoader());
                Intent intent = (Intent) bundle.getParcelable("intent");
                if (intent != null) {
                    intent.setExtrasClassLoader(ActivityStarterIpcDelegate.class.getClassLoader());
                    Activity activity2 = activity;
                    m2.j("MicroMsg.ActivityStarterIpcDelegate", "onReceiveResult(MSG_START_ACTIVITY) activity:%s --START", activity2);
                    if (intent.getExtras() != null) {
                        for (String str : intent.getExtras().keySet()) {
                            m2.j("MicroMsg.ActivityStarterIpcDelegate", ">>> key(%s) -> value(%s)", str, intent.getExtras().get(str));
                        }
                    }
                    intent.setFlags(intent.getFlags() & (-268435457));
                    Activity activity3 = activity;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(activity3, arrayList.toArray(), "com/tencent/luggage/sdk/launching/ActivityStarterIpcDelegate$1", "onReceiveResult", "(ILandroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity3.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(activity3, "com/tencent/luggage/sdk/launching/ActivityStarterIpcDelegate$1", "onReceiveResult", "(ILandroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    m2.j("MicroMsg.ActivityStarterIpcDelegate", "onReceiveResult(MSG_START_ACTIVITY) activity:%s --END", activity2);
                }
            }
        }, activity);
    }

    public static ActivityStarterIpcDelegate a(Context context) {
        if (context instanceof Activity) {
            return new ActivityStarterIpcDelegate((Activity) context);
        }
        return null;
    }

    public void b(Intent intent) {
        if (intent == null) {
            return;
        }
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("intent", intent);
        this.f29108d.b(4660, bundle);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        this.f29108d.writeToParcel(parcel, i16);
    }

    public ActivityStarterIpcDelegate(Parcel parcel, AnonymousClass1 anonymousClass1) {
        this.f29108d = ResultReceiver.CREATOR.createFromParcel(parcel);
    }
}

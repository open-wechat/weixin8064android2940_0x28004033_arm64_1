package com.tencent.mm.ui;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class oh implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f196298d;

    /* renamed from: e, reason: collision with root package name */
    public final String f196299e;

    public oh(Activity activity, String str) {
        this.f196298d = new WeakReference(activity);
        this.f196299e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity;
        SubscribeMsgRequestResult subscribeMsgRequestResult = (SubscribeMsgRequestResult) obj;
        if (subscribeMsgRequestResult != null) {
            com.tencent.mm.sdk.platformtools.x3.h(new nh(this, subscribeMsgRequestResult));
            return null;
        }
        WeakReference weakReference = this.f196298d;
        if (weakReference.get() == null || (activity = (Activity) weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) {
            return null;
        }
        tw4.u7.makeText(activity, activity.getString(R.string.f46471wu), 1).show();
        return null;
    }
}

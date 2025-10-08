package com.tencent.mm.ui.conversation;

import android.app.Activity;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class eb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f194767d;

    public eb(gb gbVar) {
        this.f194767d = gbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        gb gbVar = this.f194767d;
        Activity activity = gbVar.f194819d;
        tw4.e1.z(activity, activity.getString(R.string.hba), "", gbVar.f194819d.getString(R.string.hbb), gbVar.f194819d.getString(R.string.f46319sg), new cb(this), new db(this));
    }
}

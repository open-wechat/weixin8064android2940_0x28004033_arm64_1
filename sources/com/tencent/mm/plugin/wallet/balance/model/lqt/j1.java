package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.app.Activity;
import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class j1 implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f167637a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Dialog f167638b;

    public j1(Activity activity, Dialog dialog) {
        this.f167637a = activity;
        this.f167638b = dialog;
    }

    @Override // com.tencent.mm.plugin.wallet.balance.model.lqt.c1
    public final void call(Object obj) {
        boolean z16 = obj instanceof Throwable;
        Activity activity = this.f167637a;
        String message = z16 ? ((Throwable) obj).getMessage() : obj instanceof String ? obj.toString() : activity.getString(R.string.kpu);
        Dialog dialog = this.f167638b;
        if (dialog != null) {
            dialog.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("LqtNativeUrlJumpHandler", "fetch detail failed: " + message, null);
        co.a.makeText(activity, message, 1).show();
    }
}

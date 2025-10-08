package com.tencent.mm.plugin.exdevice.model;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;

/* loaded from: classes7.dex */
public class x2 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ n2 f93560d;

    /* renamed from: e */
    public final /* synthetic */ y2 f93561e;

    public x2(y2 y2Var, n2 n2Var) {
        this.f93561e = y2Var;
        this.f93560d = n2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.n().f345592b.d(this.f93560d);
        GetA8KeyRedirectEvent getA8KeyRedirectEvent = this.f93561e.f93569e;
        Runnable runnable = getA8KeyRedirectEvent.f181874d;
        if (runnable != null) {
            getA8KeyRedirectEvent.f51722h.f212600a = 1;
            runnable.run();
        }
    }
}

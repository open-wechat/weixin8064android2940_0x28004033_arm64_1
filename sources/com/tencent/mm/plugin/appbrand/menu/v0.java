package com.tencent.mm.plugin.appbrand.menu;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.page.h7;

/* loaded from: classes6.dex */
public class v0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Runnable f81038d;

    /* renamed from: e */
    public final /* synthetic */ h7 f81039e;

    /* renamed from: f */
    public final /* synthetic */ t0 f81040f;

    public v0(Runnable runnable, h7 h7Var, t0 t0Var) {
        this.f81038d = runnable;
        this.f81039e = h7Var;
        this.f81040f = t0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Runnable runnable = this.f81038d;
        if (runnable != null) {
            runnable.run();
        }
        y0.a(this.f81039e, this.f81040f);
    }
}

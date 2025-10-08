package com.tencent.mm.plugin.appbrand.menu;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.page.h7;

/* loaded from: classes6.dex */
public class w0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f81041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f81042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0 f81043f;

    public w0(Runnable runnable, h7 h7Var, t0 t0Var) {
        this.f81041d = runnable;
        this.f81042e = h7Var;
        this.f81043f = t0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Runnable runnable = this.f81041d;
        if (runnable != null) {
            runnable.run();
        }
        y0.a(this.f81042e, this.f81043f);
    }
}

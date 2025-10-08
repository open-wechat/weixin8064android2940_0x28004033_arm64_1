package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import com.tencent.mm.pointers.PBool;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f86395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f86396e;

    public t(p0 p0Var, PBool pBool) {
        this.f86396e = p0Var;
        this.f86395d = pBool;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputInvokeHandler", "ensureInputFocusedWithSoftKeyboard, before run checkForInput", null);
        this.f86395d.value = true;
        p0 p0Var = this.f86396e;
        WeakReference weakReference = p0Var.f86339o;
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = weakReference == null ? null : (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get();
        if (p5Var == null || p0Var.f86341q == null || q1.b(p5Var) != p0Var) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputInvokeHandler", "ensureInputFocusedWithSoftKeyboard, run checkForInput", null);
        r.f86375b.b(p5Var.L);
        l5.a(p0Var.f86341q);
        t3 t3Var = p0Var.f86342r;
        o3 o3Var = p0Var.F;
        if (t3Var != null && t3Var.f(null)) {
            p0Var.f86342r.m(o3Var);
            p0Var.f86342r.z();
        }
        d4 d4Var = p0Var.f86341q;
        View.OnFocusChangeListener onFocusChangeListener = p0Var.f86334g;
        if (onFocusChangeListener != null) {
            ((t0.n) d4Var.f86140i).put(onFocusChangeListener, d4Var);
        } else {
            d4Var.getClass();
        }
        p0Var.f86341q.setFocusable(true);
        p0Var.f86341q.setFocusableInTouchMode(true);
        t3 t3Var2 = p0Var.f86342r;
        d4 d4Var2 = p0Var.f86341q;
        t3Var2.f86419w = d4Var2;
        d4Var2.requestFocus();
        l5.a(p0Var.f86341q);
        t3 t3Var3 = p0Var.f86342r;
        if (t3Var3 != null) {
            t3Var3.k(o3Var);
            p0Var.f86342r.I();
        }
    }
}

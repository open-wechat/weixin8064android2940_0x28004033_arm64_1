package com.tencent.mm.plugin.finder.extension.reddot;

import java.lang.ref.WeakReference;
import nt0.kc;

/* loaded from: classes9.dex */
public final class n3 implements com.tencent.mm.app.l2 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f99940d;

    public n3(WeakReference rFreqController) {
        kotlin.jvm.internal.o.g(rFreqController, "rFreqController");
        this.f99940d = rFreqController;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        r4 r4Var = (r4) this.f99940d.get();
        if (r4Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "onAppBackground " + str, null);
            r5 r5Var = r4Var.f100046w;
            if (r5Var != null) {
                r5Var.d();
            }
            f5 f5VarA = r4Var.A();
            f5VarA.f99716p = f5VarA.h() ? kc.c() : 0L;
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        r4 r4Var = (r4) this.f99940d.get();
        if (r4Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "onAppForeground " + str, null);
            r5 r5Var = r4Var.f100046w;
            if (r5Var != null) {
                r5Var.f();
            }
            r4Var.A().i(str);
        }
    }
}

package com.tencent.mm.plugin.mv.ui.shake;

import com.tencent.mm.autogen.mmdata.rpt.ShakeActionReport2Struct;

/* loaded from: classes9.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f142123d;

    public c0(int i16) {
        this.f142123d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f142125a;
        ShakeActionReport2Struct shakeActionReport2Struct = d0.f142126b;
        shakeActionReport2Struct.f57390d = this.f142123d;
        if (shakeActionReport2Struct != null) {
            shakeActionReport2Struct.k();
        }
    }
}

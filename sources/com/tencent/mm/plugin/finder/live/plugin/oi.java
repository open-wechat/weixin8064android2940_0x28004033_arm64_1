package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class oi extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi(rk rkVar) {
        super(1);
        this.f107732d = rkVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        if (((Boolean) obj).booleanValue()) {
            boolean z16 = this.f107732d.f108122J;
            this.f107732d.f108122J = false;
            if (z16) {
                this.f107732d.I1();
            }
        } else {
            this.f107732d.K0(8);
            rk rkVar = this.f107732d;
            rkVar.f108140w1 = null;
            aj0.c.e(rkVar.f108124p, aj0.b.N1, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}

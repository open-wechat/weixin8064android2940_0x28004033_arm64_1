package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.view.MMPAGView;
import wq4.tx3;

/* loaded from: classes3.dex */
public final class wa0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tx3 f108844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f108845e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ za0 f108846f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vo2.d f108847g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa0(tx3 tx3Var, boolean z16, za0 za0Var, vo2.d dVar) {
        super(0);
        this.f108844d = tx3Var;
        this.f108845e = z16;
        this.f108846f = za0Var;
        this.f108847g = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("updateAvatarDecoration loadDecorationRes:");
        tx3 tx3Var = this.f108844d;
        sb6.append(tx3Var != null ? tx3Var.getString(1) : null);
        sb6.append(" result:");
        boolean z16 = this.f108845e;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", sb6.toString(), null);
        if (z16) {
            s65.k2 k2Var = s65.k2.f352543a;
            za0 za0Var = this.f108846f;
            MMPAGView mMPAGView = za0Var.f109249t;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            mMPAGView.o(x52.nl.f420402a.a(s65.x5.f352672J));
            vo2.d dVar = this.f108847g;
            String strA3 = dVar.A3(tx3Var);
            MMPAGView mMPAGView2 = za0Var.f109249t;
            mMPAGView2.setComposition(strA3);
            mMPAGView2.setRepeatCount(-1);
            mMPAGView2.g();
            dVar.f385275f = tx3Var;
        }
        return oh5.f0.f319900a;
    }
}

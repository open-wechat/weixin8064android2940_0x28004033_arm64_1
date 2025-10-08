package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.em1;

/* loaded from: classes.dex */
public final class e20 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qd2.b0 f106461a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f106462b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g20 f106463c;

    public e20(qd2.b0 b0Var, boolean z16, g20 g20Var) {
        this.f106461a = b0Var;
        this.f106462b = z16;
        this.f106463c = g20Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        v40 v40Var;
        com.tencent.mm.protobuf.g byteString;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        qd2.b0 b0Var = this.f106461a;
        FinderJumpInfo finderJumpInfo = b0Var.f335569v;
        int i16 = fVar.f66520a;
        g20 g20Var = this.f106463c;
        if (i16 == 0 && fVar.f66521b == 0 && (byteString = ((em1) fVar.f66523d).getByteString(1)) != null) {
            FinderJumpInfo finderJumpInfo2 = new FinderJumpInfo();
            finderJumpInfo2.parseFrom(byteString.g());
            if (((zd2.c6) g20Var.f106698e.a(zd2.c6.class)).f443668w instanceof qd2.b0) {
                tb2.e eVar = g20Var.f106698e;
                sf2.j5 j5Var = ((zd2.c6) eVar.a(zd2.c6.class)).f443668w;
                kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.PromoteOtherItem");
                if (((qd2.b0) j5Var).f335623d == b0Var.f335623d) {
                    b0Var.f335569v = finderJumpInfo2;
                    ((zd2.c6) eVar.a(zd2.c6.class)).Q3(b0Var);
                }
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!this.f106462b) {
            g20.f106696m.a(g20Var.f106697d, b0Var);
            return f0Var;
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var == null || (v40Var = (v40) k0Var.getPlugin(v40.class)) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray("POST_PORTRAIT_DATA", b0Var.f335569v.toByteArray());
        bundle.putInt("POST_PORTRAIT_DATA_TYPE", b0Var.f335570w);
        v40Var.n1("POST_PORTRAIT", bundle);
        return f0Var;
    }
}

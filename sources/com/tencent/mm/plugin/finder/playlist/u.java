package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import wq4.om2;

/* loaded from: classes7.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f115556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f115557e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ om2 f115558f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(m0 m0Var, Context context, om2 om2Var) {
        super(1);
        this.f115556d = m0Var;
        this.f115557e = context;
        this.f115558f = om2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        Context context = this.f115557e;
        om2 om2Var = this.f115558f;
        m0 m0Var = this.f115556d;
        t tVar = new t(context, om2Var, m0Var, username);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        rn0.q qVar = new rn0.q();
        qVar.f347435i = m0Var.v() ? 119 : 120;
        qVar.f347423f = a3.f181960a.getString(R.string.giz);
        qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        pp2.g gVar = new pp2.g();
        kotlin.jvm.internal.o.g(om2Var, "<set-?>");
        gVar.f329451b = om2Var;
        qVar.f(gVar);
        ux4.b bVar = new ux4.b();
        bVar.m(rn0.q.t(qVar, null, null));
        ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
        ds2.t tVar2 = new ds2.t();
        tVar2.f215825a = tVar;
        ((b45.b0) a0Var).aa(context, bVar, username, tVar2);
        m0Var.w("quick_forward_avatar", true, username);
        return oh5.f0.f319900a;
    }
}

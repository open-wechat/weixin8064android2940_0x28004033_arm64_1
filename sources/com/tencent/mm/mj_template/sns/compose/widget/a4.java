package com.tencent.mm.mj_template.sns.compose.widget;

import com.tencent.maas.model.MJTemplateInfo;

/* loaded from: classes12.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f65737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f65738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f65739f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTemplateInfo f65740g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f65741h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(di5.l lVar, di5.l lVar2, d5 d5Var, MJTemplateInfo mJTemplateInfo, j1.u2 u2Var) {
        super(1);
        this.f65737d = lVar;
        this.f65738e = lVar2;
        this.f65739f = d5Var;
        this.f65740g = mJTemplateInfo;
        this.f65741h = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jP0;
        o2.z it = (o2.z) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f65741h.setValue(Boolean.valueOf(((Boolean) this.f65737d.invoke(Float.valueOf(z1.e.d(o2.a0.d(it))))).booleanValue()));
        this.f65738e.invoke(this.f65739f);
        this.f65740g.getDisplayName();
        z1.e.d(o2.a0.d(it));
        o2.z zVarF0 = ((q2.c1) it).f0();
        if (zVarF0 != null) {
            jP0 = ((q2.c1) zVarF0).p0(it, z1.e.f441007b);
        } else {
            jP0 = z1.e.f441007b;
        }
        z1.e.d(jP0);
        return oh5.f0.f319900a;
    }
}

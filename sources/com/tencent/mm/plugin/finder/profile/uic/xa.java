package com.tencent.mm.plugin.finder.profile.uic;

import org.json.JSONException;

/* loaded from: classes.dex */
public final class xa extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117480d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f117481e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(lb lbVar, b32.s1 s1Var) {
        super(1);
        this.f117480d = lbVar;
        this.f117481e = s1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String nickname = (String) obj;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "jumpAtProfileUIOfAtContact nickname:".concat(nickname), null);
        lb lbVar = this.f117480d;
        if (!lbVar.p4()) {
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).sb(lbVar.getContext(), nickname, this.f117481e.O0(), false, null, null);
        }
        return oh5.f0.f319900a;
    }
}

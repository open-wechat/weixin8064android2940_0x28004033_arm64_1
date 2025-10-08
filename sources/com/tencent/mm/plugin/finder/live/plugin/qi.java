package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class qi extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107988d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi(rk rkVar) {
        super(1);
        this.f107988d = rkVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        si contact = (si) obj;
        kotlin.jvm.internal.o.g(contact, "contact");
        rk rkVar = this.f107988d;
        com.tencent.mm.sdk.platformtools.m2.j(rkVar.f108129r, "bottomSheetClickListener contact:" + contact, null);
        rk.t1(rkVar, contact);
        rk.s1(rkVar);
        rkVar.M.h();
        return oh5.f0.f319900a;
    }
}

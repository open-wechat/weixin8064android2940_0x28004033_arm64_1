package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v6 f112060d;

    /* renamed from: e */
    public final /* synthetic */ od2.o1 f112061e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(v6 v6Var, od2.o1 o1Var) {
        super(2);
        this.f112060d = v6Var;
        this.f112061e = o1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        qb2.ee musicItem = (qb2.ee) obj2;
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        this.f112060d.I.P3(musicItem);
        this.f112061e.notifyItemChanged(iIntValue);
        return oh5.f0.f319900a;
    }
}

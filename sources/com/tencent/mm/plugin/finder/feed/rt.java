package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class rt extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ tt f103090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt(tt ttVar) {
        super(1);
        this.f103090d = ttVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue == -1) {
            tt ttVar = this.f103090d;
            return new com.tencent.mm.plugin.finder.convert.n7(new pt(ttVar), new qt(ttVar), null, false, 12, null);
        }
        j42.k.a("RecyclerViewAdapterEx", iIntValue);
        return new com.tencent.mm.plugin.finder.convert.l2();
    }
}

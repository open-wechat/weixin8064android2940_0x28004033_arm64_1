package fe2;

import wq4.m21;

/* loaded from: classes3.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f228273d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        super(4);
        this.f228273d = iVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        ah0.v.V(new o4(this.f228273d, ((Number) obj2).intValue(), iIntValue, (m21) obj4));
        return oh5.f0.f319900a;
    }
}

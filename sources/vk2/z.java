package vk2;

import zd2.y6;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(l1 l1Var) {
        super(1);
        this.f383926d = l1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y6 recordableItem = (y6) obj;
        kotlin.jvm.internal.o.g(recordableItem, "recordableItem");
        this.f383926d.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}

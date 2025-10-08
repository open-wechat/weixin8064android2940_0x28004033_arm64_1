package wk2;

import zd2.y6;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f392884d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p pVar) {
        super(1);
        this.f392884d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y6 productInfo = (y6) obj;
        kotlin.jvm.internal.o.g(productInfo, "productInfo");
        this.f392884d.f393014f.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}

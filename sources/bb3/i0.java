package bb3;

import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;

/* loaded from: classes10.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f14028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(boolean z16) {
        super(2);
        this.f14028d = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        xa3.q itemData = (xa3.q) obj2;
        kotlin.jvm.internal.o.g(itemData, "itemData");
        MvCreateActionStruct mvCreateActionStructC = xa3.g0.f421913a.c();
        mvCreateActionStructC.f56582r = mvCreateActionStructC.b("FeedId", itemData.a(), true);
        mvCreateActionStructC.f56583s = mvCreateActionStructC.b("FinderUin", itemData.b(), true);
        int i16 = xa3.g0.f421915c;
        if (i16 == 3) {
            mvCreateActionStructC.f56586v = xa3.g0.f421916d;
        }
        mvCreateActionStructC.f56588x = iIntValue;
        mvCreateActionStructC.f56589y = i16;
        mvCreateActionStructC.A = itemData.d();
        mvCreateActionStructC.f56590z = this.f14028d ? 1L : 2L;
        mvCreateActionStructC.f56575k = 4L;
        mvCreateActionStructC.k();
        mvCreateActionStructC.o();
        return oh5.f0.f319900a;
    }
}

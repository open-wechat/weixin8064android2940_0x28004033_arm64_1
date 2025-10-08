package b1;

import java.util.List;

/* loaded from: classes12.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ List f10855d;

    /* renamed from: e */
    public final /* synthetic */ int f10856e;

    /* renamed from: f */
    public final /* synthetic */ y1 f10857f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(List list, int i16, y1 y1Var) {
        super(2);
        this.f10855d = list;
        this.f10856e = i16;
        this.f10857f = y1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        List list = this.f10855d;
        int iIntValue3 = (((Number) list.get((iIntValue + iIntValue2) - 1)).intValue() - (iIntValue == 0 ? 0 : ((Number) list.get(iIntValue - 1)).intValue())) + (this.f10856e * (iIntValue2 - 1));
        boolean z16 = this.f10857f.f10860a;
        i3.b bVar = i3.c.f266490b;
        return new i3.c(z16 ? bVar.d(iIntValue3) : bVar.c(iIntValue3));
    }
}

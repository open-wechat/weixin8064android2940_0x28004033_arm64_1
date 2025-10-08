package pi3;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ y f327672d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar) {
        super(2);
        this.f327672d = yVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoBrushPlugin", "click position >> " + iIntValue, null);
        qe0.e eVar = new qe0.e(qe0.h.f335879e, iIntValue2, iIntValue);
        y yVar = this.f327672d;
        yVar.f327710n = eVar;
        yVar.B().P3(yVar.f327710n);
        return oh5.f0.f319900a;
    }
}

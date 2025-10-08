package y62;

/* loaded from: classes3.dex */
public final class b5 extends kotlin.jvm.internal.q implements di5.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f430272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(k5 k5Var) {
        super(10);
        this.f430272d = k5Var;
    }

    @Override // di5.b
    public Object S(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        boolean zN3;
        String sdkUserId = (String) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        String gestureId = (String) obj3;
        String randomId = (String) obj4;
        float fFloatValue2 = ((Number) obj5).floatValue();
        float fFloatValue3 = ((Number) obj6).floatValue();
        float fFloatValue4 = ((Number) obj7).floatValue();
        float fFloatValue5 = ((Number) obj8).floatValue();
        String giftComboId = (String) obj9;
        String giftSoundId = (String) obj10;
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        kotlin.jvm.internal.o.g(gestureId, "gestureId");
        kotlin.jvm.internal.o.g(randomId, "randomId");
        kotlin.jvm.internal.o.g(giftComboId, "giftComboId");
        kotlin.jvm.internal.o.g(giftSoundId, "giftSoundId");
        try {
            zN3 = k5.N3(this.f430272d, sdkUserId, fFloatValue, gestureId, randomId, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, giftComboId, giftSoundId);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.GestureEffectPagController", e16.toString(), null);
            zN3 = false;
        }
        if (zN3) {
            ah0.v.V(new a5(this.f430272d, giftComboId, gestureId));
        }
        return Boolean.valueOf(zN3);
    }
}

package y62;

/* loaded from: classes3.dex */
public final class tm extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ vm f431827d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm(vm vmVar) {
        super(2);
        this.f431827d = vmVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f431827d.f431995m, "[refreshGiftList] doGetGiftList isSucess:" + zBooleanValue + ", errcode = " + iIntValue, null);
        return oh5.f0.f319900a;
    }
}

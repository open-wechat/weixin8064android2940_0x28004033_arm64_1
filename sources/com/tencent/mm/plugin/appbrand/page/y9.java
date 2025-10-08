package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class y9 extends com.tencent.mm.sdk.platformtools.f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f82190h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ba f82191i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(ba baVar, long j16, Boolean bool, int i16) {
        super(j16, bool);
        this.f82191i = baVar;
        this.f82190h = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        ba baVar = this.f82191i;
        int i16 = baVar.f81394d;
        int i17 = this.f82190h;
        boolean z16 = false;
        if (i17 == i16 && baVar.p(i17) != null) {
            baVar.f81398h.g();
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}

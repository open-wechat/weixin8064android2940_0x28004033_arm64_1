package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class v9 extends com.tencent.mm.sdk.platformtools.f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ba f82069h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(ba baVar, long j16, Boolean bool) {
        super(j16, bool);
        this.f82069h = baVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        try {
            ba.d(this.f82069h);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWebViewCustomViewContainer", "removeAll error " + e16, null);
        }
        return Boolean.FALSE;
    }
}

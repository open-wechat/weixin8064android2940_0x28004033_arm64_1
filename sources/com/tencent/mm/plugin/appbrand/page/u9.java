package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class u9 extends com.tencent.mm.sdk.platformtools.f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f82039h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ba f82040i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(ba baVar, long j16, Boolean bool, int i16) {
        super(j16, bool);
        this.f82040i = baVar;
        this.f82039h = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        return Boolean.valueOf(this.f82040i.s(this.f82039h));
    }
}

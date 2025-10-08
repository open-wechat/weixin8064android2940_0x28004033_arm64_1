package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class w9 extends com.tencent.mm.sdk.platformtools.f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f82100h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float[] f82101i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f82102j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Boolean f82103k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Boolean f82104l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ba f82105m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(ba baVar, long j16, Boolean bool, int i16, float[] fArr, int i17, Boolean bool2, Boolean bool3) {
        super(j16, bool);
        this.f82105m = baVar;
        this.f82100h = i16;
        this.f82101i = fArr;
        this.f82102j = i17;
        this.f82103k = bool2;
        this.f82104l = bool3;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        return Boolean.valueOf(this.f82105m.x(this.f82100h, this.f82101i, this.f82102j, this.f82103k, this.f82104l));
    }
}

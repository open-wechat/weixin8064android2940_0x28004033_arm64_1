package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class w4 extends h4 {

    /* renamed from: b, reason: collision with root package name */
    public final float[] f197484b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MMGestureGallery f197485c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(MMGestureGallery mMGestureGallery) {
        super(mMGestureGallery);
        this.f197485c = mMGestureGallery;
        this.f197484b = new float[9];
    }

    @Override // com.tencent.mm.ui.tools.h4
    public void a() {
        this.f197485c.L.post(new v4(this));
    }
}

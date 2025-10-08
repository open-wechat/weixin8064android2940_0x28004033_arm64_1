package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class o4 extends h4 {

    /* renamed from: b, reason: collision with root package name */
    public final float[] f197313b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MMGestureGallery f197314c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(MMGestureGallery mMGestureGallery) {
        super(mMGestureGallery);
        this.f197314c = mMGestureGallery;
        this.f197313b = new float[9];
    }

    @Override // com.tencent.mm.ui.tools.h4
    public void a() {
        this.f197314c.L.post(new n4(this));
    }
}

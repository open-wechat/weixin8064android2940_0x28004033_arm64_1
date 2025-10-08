package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class q4 extends h4 {

    /* renamed from: b, reason: collision with root package name */
    public final float[] f197361b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MMGestureGallery f197362c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(MMGestureGallery mMGestureGallery) {
        super(mMGestureGallery);
        this.f197362c = mMGestureGallery;
        this.f197361b = new float[9];
    }

    @Override // com.tencent.mm.ui.tools.h4
    public void a() {
        this.f197362c.L.post(new p4(this));
    }
}

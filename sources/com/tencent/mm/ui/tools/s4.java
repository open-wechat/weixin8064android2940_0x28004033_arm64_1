package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class s4 extends h4 {

    /* renamed from: b, reason: collision with root package name */
    public final float[] f197403b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MMGestureGallery f197404c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(MMGestureGallery mMGestureGallery) {
        super(mMGestureGallery);
        this.f197404c = mMGestureGallery;
        this.f197403b = new float[9];
    }

    @Override // com.tencent.mm.ui.tools.h4
    public void a() {
        this.f197404c.L.post(new r4(this));
    }
}

package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class a5 extends h4 {

    /* renamed from: b */
    public final float[] f197022b;

    /* renamed from: c */
    public final /* synthetic */ MMGestureGallery f197023c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(MMGestureGallery mMGestureGallery) {
        super(mMGestureGallery);
        this.f197023c = mMGestureGallery;
        this.f197022b = new float[9];
    }

    @Override // com.tencent.mm.ui.tools.h4
    public void a() {
        this.f197023c.L.post(new z4(this));
    }
}

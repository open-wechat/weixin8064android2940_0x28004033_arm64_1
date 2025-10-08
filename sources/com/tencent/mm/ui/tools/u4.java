package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class u4 extends h4 {

    /* renamed from: b */
    public final /* synthetic */ MMGestureGallery f197442b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(MMGestureGallery mMGestureGallery) {
        super(mMGestureGallery);
        this.f197442b = mMGestureGallery;
    }

    @Override // com.tencent.mm.ui.tools.h4
    public void a() {
        this.f197442b.L.post(new t4(this));
    }
}

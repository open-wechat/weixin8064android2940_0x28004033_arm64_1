package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class y4 extends h4 {

    /* renamed from: b */
    public final /* synthetic */ MMGestureGallery f197527b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(MMGestureGallery mMGestureGallery) {
        super(mMGestureGallery);
        this.f197527b = mMGestureGallery;
    }

    @Override // com.tencent.mm.ui.tools.h4
    public void a() {
        this.f197527b.L.post(new x4(this));
    }
}

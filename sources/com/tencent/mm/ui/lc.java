package com.tencent.mm.ui;

/* loaded from: classes12.dex */
public class lc implements y45.u2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFragment f195921d;

    public lc(MMFragment mMFragment) {
        this.f195921d = mMFragment;
    }

    @Override // y45.u2
    public void onCancel() {
        this.f195921d.onCancelDrag();
    }

    @Override // y45.u2
    public void onDrag() {
        this.f195921d.onDragBegin();
    }

    @Override // y45.u2
    public void onSwipeBack() {
        this.f195921d.onSwipeBack();
    }
}

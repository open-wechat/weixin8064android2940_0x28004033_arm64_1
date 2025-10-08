package com.tencent.mm.ui;

/* loaded from: classes13.dex */
public class od implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f196281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd f196282e;

    public od(qd qdVar, int i16) {
        this.f196282e = qdVar;
        this.f196281d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMNewPhotoEditUI mMNewPhotoEditUI = this.f196282e.f196392d;
        int i16 = MMNewPhotoEditUI.f185326u;
        mMNewPhotoEditUI.N6(true);
        mMNewPhotoEditUI.f185327e.g(new rd(mMNewPhotoEditUI, this.f196281d), true);
    }
}

package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class k1 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197205d;

    public k1(CropImageNewUI cropImageNewUI) {
        this.f197205d = cropImageNewUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f197205d.f196780i.b();
        return true;
    }
}

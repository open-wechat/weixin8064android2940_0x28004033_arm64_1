package com.tencent.mm.ui.tools;

/* loaded from: classes13.dex */
public class j1 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197176d;

    public j1(CropImageNewUI cropImageNewUI) {
        this.f197176d = cropImageNewUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f197176d.f196780i.a();
        return true;
    }
}

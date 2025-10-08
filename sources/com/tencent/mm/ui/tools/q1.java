package com.tencent.mm.ui.tools;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class q1 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197355a;

    public q1(CropImageNewUI cropImageNewUI) {
        this.f197355a = cropImageNewUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        CropImageNewUI cropImageNewUI = this.f197355a;
        tw4.e1.t(cropImageNewUI, cropImageNewUI.getString(R.string.f46984bm1, Long.toString(com.tencent.mm.vfs.w6.l(cropImageNewUI.f196784p) / 1024)), cropImageNewUI.getString(R.string.f46545yv), new r1(cropImageNewUI), new s1(cropImageNewUI));
    }
}

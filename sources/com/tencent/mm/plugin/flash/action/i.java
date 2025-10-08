package com.tencent.mm.plugin.flash.action;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f128947d;

    public i(j jVar) {
        this.f128947d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.FaceFlashActionPreviewLayout", "GetFaceCheckLiveType use http timeout!", null);
        j jVar = this.f128947d;
        jVar.f128950f.f128871f.setVisibility(8);
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = jVar.f128950f;
        faceFlashActionPreviewLayout.f128881r.R6(faceFlashActionPreviewLayout.d(90037, is4.a.r(faceFlashActionPreviewLayout.getContext(), R.string.c7q)));
    }
}

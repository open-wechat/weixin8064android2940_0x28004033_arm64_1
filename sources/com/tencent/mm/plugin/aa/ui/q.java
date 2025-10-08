package com.tencent.mm.plugin.aa.ui;

import android.graphics.Bitmap;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes13.dex */
public class q implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiTouchImageView f68560a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AAImagPreviewUI f68561b;

    public q(AAImagPreviewUI aAImagPreviewUI, MultiTouchImageView multiTouchImageView) {
        this.f68561b = aAImagPreviewUI;
        this.f68560a = multiTouchImageView;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewHdHeadImg", "onLoadImageEnd() url:%s path:%s", str, str2);
        com.tencent.mm.sdk.platformtools.x3.h(new p(this, bitmap));
    }
}

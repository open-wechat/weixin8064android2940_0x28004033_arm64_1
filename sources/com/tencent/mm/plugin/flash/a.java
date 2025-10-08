package com.tencent.mm.plugin.flash;

import android.os.CountDownTimer;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* loaded from: classes13.dex */
public class a extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FaceFlashPreviewLayout f128865a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FaceFlashPreviewLayout faceFlashPreviewLayout, long j16, long j17) {
        super(j16, j17);
        this.f128865a = faceFlashPreviewLayout;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        m2.j("MicroMsg.FaceFlashManager", "onFinish", null);
        FaceFlashPreviewLayout faceFlashPreviewLayout = this.f128865a;
        faceFlashPreviewLayout.H = true;
        if (faceFlashPreviewLayout.f128841y || faceFlashPreviewLayout.getVisibility() != 0) {
            return;
        }
        m2.j("MicroMsg.FaceFlashManager", "onFinish break face detect!", null);
        faceFlashPreviewLayout.g();
        YtSDKKitFramework.getInstance().fireEvent(YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_CANCEL_LIVENESS, null);
        lq2.c.b().B = 6;
        faceFlashPreviewLayout.f128833q.R6(((jq2.e) faceFlashPreviewLayout.f128836t).f(is4.a.r(faceFlashPreviewLayout.getContext(), R.string.f47117c81), 90017).toString());
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
    }
}

package com.tencent.mm.plugin.flash.action;

import android.os.CountDownTimer;
import com.tencent.mm.R;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* loaded from: classes13.dex */
public class m extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128963a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout, long j16, long j17) {
        super(j16, j17);
        this.f128963a = faceFlashActionPreviewLayout;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128963a;
        faceFlashActionPreviewLayout.K = true;
        if (faceFlashActionPreviewLayout.A || faceFlashActionPreviewLayout.getVisibility() != 0) {
            return;
        }
        faceFlashActionPreviewLayout.f128880q.g();
        jq2.l lVar = jq2.l.f282156e;
        faceFlashActionPreviewLayout.W = lVar;
        faceFlashActionPreviewLayout.i(lVar);
        YtSDKKitFramework.getInstance().fireEvent(YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_CANCEL_LIVENESS, null);
        lq2.c.c().f53429s = 6;
        faceFlashActionPreviewLayout.f128881r.R6(((jq2.e) faceFlashActionPreviewLayout.f128884u).f(is4.a.r(faceFlashActionPreviewLayout.getContext(), R.string.f47117c81), 90017).toString());
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
    }
}

package com.tencent.mm.plugin.flash.action;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.youtu.sdkkitframework.common.YtCameraSetting;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* loaded from: classes13.dex */
public class s implements com.tencent.mm.plugin.flash.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f128981a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128982b;

    public s(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout, SurfaceTexture surfaceTexture) {
        this.f128982b = faceFlashActionPreviewLayout;
        this.f128981a = surfaceTexture;
    }

    @Override // com.tencent.mm.plugin.flash.b0
    public void a(Boolean bool, com.tencent.mm.plugin.flash.d0 d0Var) {
        if (!bool.booleanValue()) {
            m2.e("MicroMsg.FaceFlashActionPreviewLayout", "open camera failed", null);
            lq2.c.k("openCamera", -1);
            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = this.f128982b;
            faceFlashActionPreviewLayout.f128881r.R6(faceFlashActionPreviewLayout.d(90035, is4.a.r(faceFlashActionPreviewLayout.getContext(), R.string.c7m)));
            return;
        }
        lq2.c.j("openCamera");
        if (!this.f128982b.f128882s.b(d0Var.f129004d.f384764a, d0Var.f129015o)) {
            lq2.c.k("sdkCamera", -1);
            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout2 = this.f128982b;
            faceFlashActionPreviewLayout2.f128881r.R6(faceFlashActionPreviewLayout2.d(90013, is4.a.r(faceFlashActionPreviewLayout2.getContext(), R.string.c7m)));
            return;
        }
        lq2.c.j("sdkCamera");
        int i16 = (int) (nk.b(this.f128982b.getContext()).x * 0.27f * 2.0f);
        int iB = (int) (i16 * d0Var.b());
        YtSDKKitFramework.YtSDKPlatformContext platformContext = YtSDKKitFramework.getInstance().getPlatformContext();
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout3 = this.f128982b;
        platformContext.baseFunctionListener = faceFlashActionPreviewLayout3;
        platformContext.reflectListener = faceFlashActionPreviewLayout3;
        if (!faceFlashActionPreviewLayout3.f128882s.a(faceFlashActionPreviewLayout3.f128886w, faceFlashActionPreviewLayout3)) {
            lq2.c.k("sdkFaceType", -1);
            FaceFlashActionPreviewLayout faceFlashActionPreviewLayout4 = this.f128982b;
            faceFlashActionPreviewLayout4.f128881r.R6(faceFlashActionPreviewLayout4.d(90013, is4.a.r(faceFlashActionPreviewLayout4.getContext(), R.string.c7q)));
            return;
        }
        lq2.c.j("sdkFaceType");
        ((rd5.t0) rd5.t0.f344539d).B(new p(this, i16, iB));
        d0Var.f(this.f128981a, new q(this));
        Point pointC = d0Var.c();
        m2.j("MicroMsg.FaceFlashManager", "set sdk preview size:%sx%s", Integer.valueOf(pointC.x), Integer.valueOf(pointC.y));
        int rotate = YtCameraSetting.getRotate(this.f128982b.getContext(), d0Var.f129015o, 1);
        int i17 = pointC.x;
        int i18 = pointC.y;
        if (rotate >= 5) {
            i18 = i17;
            i17 = i18;
        }
        m2.j("MicroMsg.FaceFlashManager", "setPreviewRect width:%d,height:%d\uff0cenableCopyData\uff1a%s", Integer.valueOf(i17), Integer.valueOf(i18), Boolean.valueOf(this.f128982b.E));
        YtSDKKitFramework.getInstance().setPreviewRect(new Rect(0, 0, i17, i18));
        YtSDKKitFramework.getInstance().setDetectRect(new Rect(0, 0, i17, i18));
        this.f128982b.f128885v.b(d0Var.f129004d.c());
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout5 = this.f128982b;
        if (faceFlashActionPreviewLayout5.N) {
            Context context = faceFlashActionPreviewLayout5.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j0 j0Var = (j0) zVar.a((AppCompatActivity) context).a(j0.class);
            Camera.Parameters parametersC = d0Var.f129004d.c();
            if (j0Var.f128952e) {
                j0Var.f128951d.d(parametersC);
            }
            Context context2 = this.f128982b.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            j0 j0Var2 = (j0) zVar.a((AppCompatActivity) context2).a(j0.class);
            if (j0Var2.f128952e) {
                j0Var2.f128951d.e();
            }
        }
        d0Var.e(new r(this, pointC));
    }
}

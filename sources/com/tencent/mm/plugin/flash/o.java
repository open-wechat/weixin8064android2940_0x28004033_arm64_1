package com.tencent.mm.plugin.flash;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.YtCameraSetting;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* loaded from: classes13.dex */
public class o implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ YtSDKKitFramework.IYTReflectListener f129035a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ YtSDKKitFramework.IYTBaseFunctionListener f129036b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ YtSDKKitFramework.YtSDKKitFrameworkWorkMode f129037c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ YtSDKKitFramework.IYtSDKKitFrameworkEventListener f129038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f129039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f129040f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f129041g;

    public o(p pVar, YtSDKKitFramework.IYTReflectListener iYTReflectListener, YtSDKKitFramework.IYTBaseFunctionListener iYTBaseFunctionListener, YtSDKKitFramework.YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode, YtSDKKitFramework.IYtSDKKitFrameworkEventListener iYtSDKKitFrameworkEventListener, SurfaceTexture surfaceTexture, b0 b0Var) {
        this.f129041g = pVar;
        this.f129035a = iYTReflectListener;
        this.f129036b = iYTBaseFunctionListener;
        this.f129037c = ytSDKKitFrameworkWorkMode;
        this.f129038d = iYtSDKKitFrameworkEventListener;
        this.f129039e = surfaceTexture;
        this.f129040f = b0Var;
    }

    @Override // com.tencent.mm.plugin.flash.b0
    public void a(Boolean bool, d0 d0Var) {
        boolean zBooleanValue = bool.booleanValue();
        p pVar = this.f129041g;
        if (!zBooleanValue) {
            m2.e("MicroMsg.FaceFlashManagerError", "open camera failed", null);
            lq2.c.k("openCamera", -1);
            lq2.c.b().B = 1;
            pVar.f129045c.N6(90035, "open camera failed");
            return;
        }
        lq2.c.j("openCamera");
        if (!pVar.f129043a.b(d0Var.f129004d.f384764a, d0Var.f129015o)) {
            lq2.c.k("sdkCamera", -1);
            lq2.c.b().B = 2;
            pVar.f129045c.N6(90013, "init yt camera failed");
            return;
        }
        lq2.c.j("sdkCamera");
        YtSDKKitFramework.YtSDKPlatformContext platformContext = YtSDKKitFramework.getInstance().getPlatformContext();
        platformContext.reflectListener = this.f129035a;
        platformContext.baseFunctionListener = this.f129036b;
        if (!pVar.f129043a.a(this.f129037c, this.f129038d)) {
            lq2.c.k("sdkFaceType", -1);
            lq2.c.b().B = 2;
            pVar.f129045c.N6(90013, "init yt framework failed");
            return;
        }
        lq2.c.j("sdkFaceType");
        d0Var.f(this.f129039e, new b0() { // from class: com.tencent.mm.plugin.flash.o$$a
            @Override // com.tencent.mm.plugin.flash.b0
            public final void a(Boolean bool2, d0 d0Var2) {
                o oVar = this.f129042a;
                oVar.getClass();
                if (bool2.booleanValue()) {
                    return;
                }
                m2.e("MicroMsg.FaceFlashManagerError", "camera start preview failed", null);
                lq2.c.k("openCamera", -1);
                lq2.c.b().B = 1;
                oVar.f129041g.f129045c.N6(90038, "open camera failed");
            }
        });
        Point pointC = d0Var.c();
        m2.j("MicroMsg.FaceFlashManager", "set sdk preview size:%sx%s", Integer.valueOf(pointC.x), Integer.valueOf(pointC.y));
        int rotate = YtCameraSetting.getRotate(pVar.f129045c, d0Var.f129015o, 1);
        int i16 = pointC.x;
        int i17 = pointC.y;
        if (rotate >= 5) {
            i16 = i17;
            i17 = i16;
        }
        m2.j("MicroMsg.FaceFlashManager", "setPreviewRect width:%d,height:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        lq2.c.k("detect", i16 + "x" + i17);
        YtSDKKitFramework.getInstance().setPreviewRect(new Rect(0, 0, i16, i17));
        YtSDKKitFramework.getInstance().setDetectRect(new Rect(0, 0, i16, i17));
        this.f129040f.a(Boolean.TRUE, d0Var);
        lq2.c.m(11);
    }
}

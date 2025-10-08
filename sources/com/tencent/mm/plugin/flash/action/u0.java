package com.tencent.mm.plugin.flash.action;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import rg0.j1;

/* loaded from: classes13.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FaceFlashActionUI f128987d;

    public u0(FaceFlashActionUI faceFlashActionUI) {
        this.f128987d = faceFlashActionUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceFlashActionUI faceFlashActionUI = this.f128987d;
        FaceFlashActionProcessLayout faceFlashActionProcessLayout = faceFlashActionUI.f128906f;
        faceFlashActionProcessLayout.f128902q.cancel();
        faceFlashActionProcessLayout.f128903r.cancel();
        faceFlashActionProcessLayout.f128904s.cancel();
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = faceFlashActionUI.f128905e;
        faceFlashActionPreviewLayout.getClass();
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "release", null);
        faceFlashActionPreviewLayout.f128872g.clearAnimation();
        faceFlashActionPreviewLayout.f128873h.clearAnimation();
        faceFlashActionPreviewLayout.f128882s.getClass();
        m2.j("MicroMsg.FaceFlashManager", "releaseYTSdk", null);
        YtSDKKitFramework.getInstance().deInit();
        com.tencent.mm.plugin.flash.d0 d0Var = faceFlashActionPreviewLayout.f128880q;
        q3 q3Var = d0Var.f129003c;
        if (q3Var != null) {
            q3Var.post(new com.tencent.mm.plugin.flash.a0(d0Var));
        } else {
            m2.j("MicroMsg.FaceFlashManagerCamera", "back thread is not running", null);
        }
        jq2.t tVar = faceFlashActionPreviewLayout.f128884u;
        if (tVar != null) {
            tVar.release();
        }
        faceFlashActionPreviewLayout.f128888x0.cancel();
        de5.c cVar = faceFlashActionPreviewLayout.F;
        if (cVar != null) {
            cVar.cancel(false);
            faceFlashActionPreviewLayout.F = null;
        }
        if (faceFlashActionPreviewLayout.N) {
            Context context = faceFlashActionPreviewLayout.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((j0) zVar.a((AppCompatActivity) context).a(j0.class)).f128951d.f282170a) {
                m2.j("MicroMsg.FaceFlashRecordManagerForPay", "releaseRecord", null);
                oz1.s.e().d();
            }
        }
        j1.d().s(5965, faceFlashActionPreviewLayout);
    }
}

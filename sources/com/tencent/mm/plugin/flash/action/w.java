package com.tencent.mm.plugin.flash.action;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f128991d;

    public w(x xVar) {
        this.f128991d = xVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f128991d;
        if (!xVar.f128993a.f128890z) {
            m2.j("MicroMsg.FaceFlashActionPreviewLayout", "prepareVerifying = false ,face not in rect.", null);
            return;
        }
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "onAnimationEnd end......... start face verity.", null);
        lq2.c.j("sdkVerify");
        YtSDKKitFramework.getInstance().fireEvent(YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_BEGIN_LIVENESS, null);
        FaceFlashActionPreviewLayout faceFlashActionPreviewLayout = xVar.f128993a;
        faceFlashActionPreviewLayout.A = true;
        if (faceFlashActionPreviewLayout.f128886w != YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_LIPREAD_TYPE) {
            faceFlashActionPreviewLayout.f128885v.e();
            return;
        }
        View view = faceFlashActionPreviewLayout.f128878p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/flash/action/FaceFlashActionPreviewLayout$7$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/flash/action/FaceFlashActionPreviewLayout$7$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        faceFlashActionPreviewLayout.f128877o.setVisibility(0);
        faceFlashActionPreviewLayout.f128877o.b();
        jq2.i iVar = (jq2.i) faceFlashActionPreviewLayout.f128884u;
        v vVar = new v(this);
        iVar.getClass();
        m2.j("MicroMsg.FaceFlashManagerNumber", b3.NAME, null);
        lz1.f fVar = iVar.E;
        jq2.g gVar = new jq2.g(iVar, vVar);
        fVar.getClass();
        m2.j("MicroMsg.FaceVoiceRecordLogic", "start record", null);
        ot4.d.c(new lz1.d(fVar, gVar, null), "FaceVoice_record", 10);
    }
}

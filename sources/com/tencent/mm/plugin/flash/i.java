package com.tencent.mm.plugin.flash;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceFlashPreviewLayout f129024d;

    public i(FaceFlashPreviewLayout faceFlashPreviewLayout) {
        this.f129024d = faceFlashPreviewLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/flash/FaceFlashPreviewLayout$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FaceFlashPreviewLayout faceFlashPreviewLayout = this.f129024d;
        faceFlashPreviewLayout.f128841y = true;
        faceFlashPreviewLayout.setOnClickListener(null);
        faceFlashPreviewLayout.f128830n.setVisibility(4);
        faceFlashPreviewLayout.f128829m.setVisibility(0);
        faceFlashPreviewLayout.f128836t.reset();
        jq2.i iVar = (jq2.i) faceFlashPreviewLayout.f128836t;
        h hVar = new h(this);
        iVar.getClass();
        m2.j("MicroMsg.FaceFlashManagerNumber", b3.NAME, null);
        lz1.f fVar = iVar.E;
        jq2.g gVar = new jq2.g(iVar, hVar);
        fVar.getClass();
        m2.j("MicroMsg.FaceVoiceRecordLogic", "start record", null);
        ot4.d.c(new lz1.d(fVar, gVar, null), "FaceVoice_record", 10);
        faceFlashPreviewLayout.f128829m.b();
        lq2.c.b().f53407t = System.currentTimeMillis();
        YtSDKKitFramework.getInstance().fireEvent(YtSDKKitFramework.YtFrameworkFireEventType.YT_EVENT_TRIGGER_BEGIN_LIVENESS, null);
        ie0.a.h(this, "com/tencent/mm/plugin/flash/FaceFlashPreviewLayout$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

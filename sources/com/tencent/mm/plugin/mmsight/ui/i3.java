package com.tencent.mm.plugin.mmsight.ui;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140549d;

    public i3(SightCaptureUI sightCaptureUI) {
        this.f140549d = sightCaptureUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SightCaptureUI sightCaptureUI = this.f140549d;
        int i16 = sightCaptureUI.f140428h;
        if (i16 == 3) {
            sightCaptureUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "[gotoPhotoEditUI]", null);
            if (sightCaptureUI.f140432n == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "mediaRecorder == NULL", null);
            } else {
                String stringExtra = sightCaptureUI.getIntent().getStringExtra("GalleryUI_FromUser");
                String stringExtra2 = sightCaptureUI.getIntent().getStringExtra("GalleryUI_ToUser");
                Intent intent = new Intent();
                intent.putExtra("GalleryUI_FromUser", stringExtra);
                intent.putExtra("GalleryUI_ToUser", stringExtra2);
                int i17 = sightCaptureUI.W.f140022o;
                if (i17 == 1) {
                    intent.putExtra("from_scene", com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX);
                } else if (i17 == 2) {
                    intent.putExtra("from_scene", 289);
                }
                intent.putExtra("raw_photo_path", x8.K0(sightCaptureUI.B1) ? sightCaptureUI.f140432n.q() : sightCaptureUI.B1);
                intent.putExtra("after_photo_edit", sightCaptureUI.C1);
                intent.setClassName(sightCaptureUI, "com.tencent.mm.ui.MMNewPhotoEditUI");
                sightCaptureUI.startActivityForResult(intent, 4369);
            }
        } else if (i16 == 4) {
            sightCaptureUI.getClass();
            if (nk.f(sightCaptureUI)) {
                sightCaptureUI.setSelfNavigationBarVisible(0);
            }
            sightCaptureUI.f140424J = (VideoSeekBarEditorView) sightCaptureUI.findViewById(R.id.p09);
            if (nk.f(sightCaptureUI)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sightCaptureUI.f140424J.getLayoutParams();
                marginLayoutParams.bottomMargin = Math.max(nk.c(sightCaptureUI), nk.g(sightCaptureUI));
                sightCaptureUI.f140424J.setLayoutParams(marginLayoutParams);
            }
            a2 a2Var = new a2();
            sightCaptureUI.L = a2Var;
            a2Var.f140491x = 2;
            a2Var.f140487t = true;
            a2Var.d(sightCaptureUI, sightCaptureUI.W.f140022o, sightCaptureUI.f140432n.getFilePath(), sightCaptureUI.f140424J, sightCaptureUI.I, sightCaptureUI.f140447v, sightCaptureUI.f140429i, false);
            sightCaptureUI.L.f140483p = new z2(sightCaptureUI);
            sightCaptureUI.f140437q.setVisibility(8);
            sightCaptureUI.f140439r.setVisibility(8);
            sightCaptureUI.f140454y.setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

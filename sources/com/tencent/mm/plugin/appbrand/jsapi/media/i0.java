package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.AppBrandRecordPluginLayout;

/* loaded from: classes10.dex */
public final class i0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ r0 f77014a;

    public i0(r0 r0Var) {
        this.f77014a = r0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        SightParams sightParams = (SightParams) obj;
        e65.b bVarC = e65.u.c();
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_appbrand_use_mmrecordui, true);
        boolean z16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Media_AppbrandUseMMrecord_Int, 0) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ChooseMediaWorkFlow", "useMMRecordUI %b localConfigEnable:%b", Boolean.valueOf(zNa), Boolean.valueOf(z16));
        v vVar = v.f77244a;
        r0 r0Var = this.f77014a;
        if (!zNa && !z16) {
            Intent intent = new Intent();
            intent.setClassName(r0Var.f77175a.getF139119d(), "com.tencent.mm.plugin.mmsight.ui.SightCaptureUI");
            intent.putExtra("KEY_SIGHT_PARAMS", sightParams);
            Activity activityA = mt4.a.a(r0Var.f77175a.getF139119d());
            if (activityA != null) {
                ue.h.a(activityA).j(intent, new h0(bVarC));
                activityA.overridePendingTransition(R.anim.e0, -1);
                return vVar;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ChooseMediaWorkFlow", "step:goSightCaptureUI context !is activity", null);
            w wVar = new w("fail:internal error invalid android context");
            bVarC.c(wVar);
            return wVar;
        }
        VideoTransPara videoTransPara = sightParams.f140016f;
        RecordConfigProvider recordConfigProviderE = RecordConfigProvider.e(videoTransPara, videoTransPara.f66757h * 1000, 9);
        recordConfigProviderE.f146468t = Boolean.TRUE;
        Boolean bool = Boolean.FALSE;
        recordConfigProviderE.f146467s = bool;
        recordConfigProviderE.f146470v = bool;
        recordConfigProviderE.f146473y = true;
        Bundle bundle = recordConfigProviderE.M;
        bundle.putBoolean("key_show_top_countdown_cover", sightParams.f140026s);
        bundle.putBoolean("key_hide_operation", true);
        bundle.putInt("key_sub_scene", 1);
        bundle.putInt("key_camera_select", sightParams.f140015e);
        bundle.putInt("key_record_bitrate_ratio", 1);
        go.b bVar = new go.b();
        bVar.a(true);
        bVar.f(true);
        bVar.d(true);
        bVar.h(true);
        bVar.e(true);
        bVar.c(true);
        recordConfigProviderE.f146463o = bVar.f254736a;
        recordConfigProviderE.a(2, "com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout");
        ((d80.h) ((j70.n) bv4.n0.c(j70.n.class))).getClass();
        recordConfigProviderE.a(0, AppBrandRecordPluginLayout.class.getName());
        Activity activityA2 = mt4.a.a(r0Var.f77175a.getF139119d());
        if (activityA2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ChooseMediaWorkFlow", "step:goSightCaptureUI context !is activity", null);
            w wVar2 = new w("fail:internal error invalid android context");
            bVarC.c(wVar2);
            return wVar2;
        }
        if (activityA2 instanceof ComponentActivity) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new g0(activityA2, recordConfigProviderE, bVarC, null), 3, null);
            return vVar;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ChooseMediaWorkFlow", "step:goSightCaptureUI context !is activity", null);
        w wVar3 = new w("fail:internal error invalid android context");
        bVarC.c(wVar3);
        return wVar3;
    }
}

package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.appbrand.jsapi.media.GetSightParamsIPCTask;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.AppBrandRecordPluginLayout;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f77246d;

    public v2(b3 b3Var) {
        this.f77246d = b3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws ClassNotFoundException {
        Object objB = com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new GetSightParamsIPCTask.TaskParams(2, 0, false), GetSightParamsIPCTask.class);
        kotlin.jvm.internal.o.f(objB, "invokeSync(...)");
        SightParams sightParams = (SightParams) objB;
        sightParams.f140025r = false;
        sightParams.f140023p = false;
        sightParams.f140020m = vj0.b.L();
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_appbrand_use_mmrecordui, true);
        boolean z16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Media_AppbrandUseMMrecord_Int, 0) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "useMMRecordUI %b localConfigEnable:%b", Boolean.valueOf(zNa), Boolean.valueOf(z16));
        b3 b3Var = this.f77246d;
        if (!zNa && !z16) {
            Intent intent = new Intent();
            intent.setClassName(b3Var.getActivityContext(), "com.tencent.mm.plugin.mmsight.ui.SightCaptureUI");
            intent.putExtra("KEY_SIGHT_PARAMS", sightParams);
            b3Var.startActivityForResult(intent, 2);
            return;
        }
        VideoTransPara videoTransPara = sightParams.f140016f;
        RecordConfigProvider recordConfigProviderE = RecordConfigProvider.e(videoTransPara, videoTransPara.f66757h * 1000, 9);
        Boolean bool = Boolean.FALSE;
        recordConfigProviderE.f146468t = bool;
        recordConfigProviderE.f146470v = bool;
        recordConfigProviderE.f146473y = true;
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        Boolean bool2 = Boolean.TRUE;
        HashMap map2 = (HashMap) map;
        map2.put("plugin_filter", bool2);
        map2.put("plugin_emoji", bool2);
        map2.put("plugin_text", bool2);
        map2.put("plugin_photo_crop", bool2);
        map2.put("plugin_doodle", bool2);
        recordConfigProviderE.f146463o = uICustomParam;
        recordConfigProviderE.M.putBoolean("key_hide_operation", true);
        recordConfigProviderE.M.putInt("key_camera_select", sightParams.f140015e);
        recordConfigProviderE.M.putInt("key_sub_scene", 0);
        ((d80.h) ((j70.n) bv4.n0.c(j70.n.class))).getClass();
        recordConfigProviderE.a(0, AppBrandRecordPluginLayout.class.getName());
        ((d80.d2) ((e80.w0) bv4.n0.c(e80.w0.class))).aa(b3Var.getActivityContext(), recordConfigProviderE, new u2(this));
    }
}

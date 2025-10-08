package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalVideoObject;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes10.dex */
final class x4 extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d */
    private JsApiChooseVideo$ChooseResult f77280d = new JsApiChooseVideo$ChooseResult();

    /* renamed from: e */
    private JsApiChooseVideo$ChooseRequest f77281e;

    /* renamed from: f */
    private String f77282f;

    /* renamed from: g */
    private com.tencent.mm.ui.widget.dialog.r3 f77283g;

    /* renamed from: h */
    private DialogInterface.OnCancelListener f77284h;

    private x4() {
    }

    public AppBrandLocalVideoObject i(String str, boolean z16) throws IOException {
        fo.d dVar;
        int iO;
        int iO2;
        if (z16) {
            try {
                str = p7.e(str);
            } catch (Exception e16) {
                boolean z17 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseVideo", "addVideoItem, remux failed, exp = %s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            }
        }
        try {
            dVar = new fo.d();
            dVar.setDataSource(str);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseVideo", "addVideoItem, MetaDataRetriever setDataSource failed, e = %s", e17);
            dVar = null;
        }
        if (dVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseVideo", "addVideoItem, null meta data", null);
            return null;
        }
        int iO3 = x8.O(dVar.extractMetadata(24), 0);
        if (iO3 == 90 || iO3 == 270) {
            iO = x8.O(dVar.extractMetadata(19), 0);
            iO2 = x8.O(dVar.extractMetadata(18), 0);
        } else {
            iO = x8.O(dVar.extractMetadata(18), 0);
            iO2 = x8.O(dVar.extractMetadata(19), 0);
        }
        int iO4 = x8.O(dVar.extractMetadata(9), 0);
        try {
            dVar.release();
        } catch (IOException unused) {
        }
        AppBrandLocalVideoObject appBrandLocalVideoObject = (AppBrandLocalVideoObject) AppBrandLocalMediaObjectManager.c(this.f77281e.f76835d, str, AppBrandLocalVideoObject.class, "mp4", false);
        if (appBrandLocalVideoObject == null) {
            return null;
        }
        appBrandLocalVideoObject.f71710n = (iO4 + 500) / 1000;
        appBrandLocalVideoObject.f71712p = iO;
        appBrandLocalVideoObject.f71713q = iO2;
        appBrandLocalVideoObject.f71711o = com.tencent.mm.vfs.w6.l(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "addVideoItem, return %s", appBrandLocalVideoObject);
        return appBrandLocalVideoObject;
    }

    private static int j(String str) {
        int iShouldRemuxingVFS;
        boolean zA = ez0.c.a(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "checkRemux, isMp4 = %b", Boolean.valueOf(zA));
        if (zA) {
            iShouldRemuxingVFS = ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).shouldRemuxingVFS(str, com.tencent.mm.plugin.appbrand.jsapi.appdownload.q1.CTRL_INDEX, 500, 26214400, 300000.0d, 1000000);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "checkRemux, ret = %d", Integer.valueOf(iShouldRemuxingVFS));
        } else {
            iShouldRemuxingVFS = ShareConstants.ERROR_LOAD_GET_INTENT_FAIL;
        }
        if (iShouldRemuxingVFS == -1 || !zA) {
            long jL = com.tencent.mm.vfs.w6.l(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "fileLength = %d", Long.valueOf(jL));
            iShouldRemuxingVFS = jL > 26214400 ? -1 : 1;
        }
        switch (iShouldRemuxingVFS) {
            case -6:
            case -5:
            case -4:
            case -3:
            case -2:
            case -1:
                return -50002;
            case 0:
                return -50006;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return 1;
            default:
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseVideo", "unknown check type", null);
                return -50001;
        }
    }

    private void k() {
        getActivityContext().mmSetOnActivityResultCallback(this);
        Intent intent = new Intent();
        intent.putExtra("key_send_raw_image", false);
        intent.putExtra("query_media_type", 2);
        intent.putExtra("GalleryUI_SkipVideoSizeLimit", true);
        intent.putExtra("gallery_report_tag", 16);
        JsApiChooseVideo$ChooseRequest jsApiChooseVideo$ChooseRequest = this.f77281e;
        boolean z16 = jsApiChooseVideo$ChooseRequest.f76837f;
        if (z16 && jsApiChooseVideo$ChooseRequest.f76838g) {
            this.f77282f = com.tencent.mm.vfs.w6.i(vj0.b.m() + "microMsg." + System.currentTimeMillis() + ".mp4", false);
            intent.putExtra("record_video_force_sys_camera", true);
            intent.putExtra("record_video_quality", 1);
            intent.putExtra("record_video_time_limit", this.f77281e.f76836e);
            intent.putExtra("video_full_path", this.f77282f);
            ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).aa(getActivityContext(), 4, 1, 7, intent);
            return;
        }
        if (!z16) {
            if (!jsApiChooseVideo$ChooseRequest.f76838g) {
                JsApiChooseVideo$ChooseResult jsApiChooseVideo$ChooseResult = this.f77280d;
                jsApiChooseVideo$ChooseResult.f76840d = -2;
                finishProcess(jsApiChooseVideo$ChooseResult);
                return;
            } else {
                intent.putExtra("show_header_view", false);
                ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).aa(getActivityContext(), 4, 1, 16, intent);
                return;
            }
        }
        this.f77282f = com.tencent.mm.vfs.w6.i(vj0.b.m() + "microMsg." + System.currentTimeMillis() + ".mp4", false);
        int i16 = this.f77281e.f76836e;
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        MMActivity activityContext = getActivityContext();
        String str = this.f77282f;
        ((i70.e) oVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.h(activityContext, str, 5, i16, 0, 1, false);
    }

    private boolean l() {
        return x8.w(getActivityContext()) > 200;
    }

    private static String m(String str) {
        if (j(str) != -50006) {
            return str;
        }
        int[] iArr = new int[2];
        ((gb0.t0) ((hb0.h0) bv4.n0.c(hb0.h0.class))).getClass();
        com.tencent.mm.pluginsdk.model.q2.b(str, iArr, 640, 480);
        int i16 = iArr[0];
        int i17 = iArr[1];
        String str2 = vj0.b.m() + "microMsg." + System.currentTimeMillis() + ".mp4";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "remuxIfNeed [%s] to [%s], result %d, resolution:[%d, %d]", str, str2, Integer.valueOf(((ISightJNIService) bv4.n0.c(ISightJNIService.class)).remuxingVFS(str, str2, i16, i17, com.tencent.mm.plugin.sight.base.d.f152656c, com.tencent.mm.plugin.sight.base.d.f152655b, 8, 2, 25.0f, com.tencent.mm.plugin.sight.base.d.f152657d, null, 0, false, 0, 51)), Integer.valueOf(i16), Integer.valueOf(i17));
        return str2;
    }

    private void n() {
        this.f77284h = new u4(this);
        this.f77283g = tw4.e1.P(getActivityContext(), getString(R.string.yv), getString(R.string.kd), true, true, this.f77284h);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        JsApiChooseVideo$ChooseRequest jsApiChooseVideo$ChooseRequest = (JsApiChooseVideo$ChooseRequest) appBrandProxyUIProcessTask$ProcessRequest;
        this.f77281e = jsApiChooseVideo$ChooseRequest;
        jsApiChooseVideo$ChooseRequest.f76836e = Math.min(Math.max(jsApiChooseVideo$ChooseRequest.f76836e, 60), 0);
        if (!l()) {
            tw4.u7.makeText(getActivityContext(), getString(R.string.kd), 1).show();
        }
        k();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v, com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 == 0) {
            JsApiChooseVideo$ChooseResult jsApiChooseVideo$ChooseResult = this.f77280d;
            jsApiChooseVideo$ChooseResult.f76840d = 0;
            finishProcess(jsApiChooseVideo$ChooseResult);
            return;
        }
        if (-1 != i17) {
            JsApiChooseVideo$ChooseResult jsApiChooseVideo$ChooseResult2 = this.f77280d;
            jsApiChooseVideo$ChooseResult2.f76840d = -2;
            finishProcess(jsApiChooseVideo$ChooseResult2);
            return;
        }
        if (i16 == 4) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_select_video_list");
            if (x8.L0(stringArrayListExtra)) {
                JsApiChooseVideo$ChooseResult jsApiChooseVideo$ChooseResult3 = this.f77280d;
                jsApiChooseVideo$ChooseResult3.f76840d = -2;
                finishProcess(jsApiChooseVideo$ChooseResult3);
                return;
            } else {
                String strI = com.tencent.mm.vfs.w6.i(stringArrayListExtra.get(0), false);
                n();
                Set set = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
                zc1.k0.a().postToWorker(new w4(this, strI));
                return;
            }
        }
        if (i16 != 5) {
            JsApiChooseVideo$ChooseResult jsApiChooseVideo$ChooseResult4 = this.f77280d;
            jsApiChooseVideo$ChooseResult4.f76840d = -2;
            finishProcess(jsApiChooseVideo$ChooseResult4);
        } else if (x8.K0(this.f77282f)) {
            JsApiChooseVideo$ChooseResult jsApiChooseVideo$ChooseResult5 = this.f77280d;
            jsApiChooseVideo$ChooseResult5.f76840d = -2;
            finishProcess(jsApiChooseVideo$ChooseResult5);
        } else {
            n();
            Set set2 = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
            zc1.k0.a().postToWorker(new v4(this));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void onProcessInterrupted() {
        super.onProcessInterrupted();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f77283g;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f77283g = null;
        }
    }
}

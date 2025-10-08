package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes10.dex */
final class b3 extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d */
    JsApiChooseImage$ChooseRequest f76883d;

    /* renamed from: g */
    int f76886g;

    /* renamed from: h */
    boolean f76887h;

    /* renamed from: i */
    boolean f76888i;

    /* renamed from: m */
    double f76889m;

    /* renamed from: n */
    double f76890n;

    /* renamed from: o */
    String f76891o;

    /* renamed from: r */
    private com.tencent.mm.ui.widget.dialog.r3 f76894r;

    /* renamed from: s */
    private DialogInterface.OnCancelListener f76895s;

    /* renamed from: e */
    JsApiChooseImage$ChooseResult f76884e = new JsApiChooseImage$ChooseResult();

    /* renamed from: f */
    final int f76885f = hashCode() % 10000;

    /* renamed from: p */
    private boolean f76892p = true;

    /* renamed from: q */
    private HashSet<Integer> f76893q = new HashSet<>();

    private b3() {
    }

    private void j() {
        getActivityContext().mmSetOnActivityResultCallback(this);
        Intent intent = new Intent();
        intent.putExtra("key_send_raw_image", !this.f76883d.f76799h);
        intent.putExtra("key_force_show_raw_image_button", this.f76883d.f76800i);
        JsApiChooseImage$ChooseRequest jsApiChooseImage$ChooseRequest = this.f76883d;
        intent.putExtra("key_is_raw_image_button_disable", jsApiChooseImage$ChooseRequest.f76800i && !jsApiChooseImage$ChooseRequest.f76799h);
        intent.putExtra("query_media_type", 1);
        intent.putExtra("key_force_hide_edit_image_button_after_album_take_image", true);
        intent.putExtra("album_business_tag", "album_business_bubble_media_by_jsapi_chooseimage");
        intent.putExtra("gallery_report_tag", 16);
        JsApiChooseImage$ChooseRequest jsApiChooseImage$ChooseRequest2 = this.f76883d;
        boolean z16 = jsApiChooseImage$ChooseRequest2.f76797f;
        if (z16 && jsApiChooseImage$ChooseRequest2.f76798g) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseImage", "illegal scene, ignore this request", null);
            JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult = this.f76884e;
            jsApiChooseImage$ChooseResult.f76802d = -2;
            finishProcess(jsApiChooseImage$ChooseResult);
            return;
        }
        if (jsApiChooseImage$ChooseRequest2.f76798g) {
            intent.putExtra("show_header_view", false);
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            MMActivity activityContext = getActivityContext();
            int i16 = this.f76883d.f76796e;
            int i17 = this.f76886g;
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.d(activityContext, 1, i16, i17, intent);
            return;
        }
        if (z16) {
            n();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseImage", "unknown scene, ignore this request", null);
        JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult2 = this.f76884e;
        jsApiChooseImage$ChooseResult2.f76802d = -2;
        finishProcess(jsApiChooseImage$ChooseResult2);
    }

    private boolean k() {
        return x8.w(getActivityContext()) > 200;
    }

    private void l(String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiChooseImage", "take photo, but result is null", null);
            JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult = this.f76884e;
            jsApiChooseImage$ChooseResult.f76802d = -2;
            finishProcess(jsApiChooseImage$ChooseResult);
            return;
        }
        if (getActivityContext() != null && getActivityContext().getWindow() != null) {
            getActivityContext().getWindow().getDecorView().setBackgroundColor(-16777216);
        }
        zc1.k0.a().postToWorker(new a3(this, str));
    }

    private void m(int i16) {
        this.f76895s = new w2(this);
        this.f76894r = tw4.e1.P(getActivityContext(), getString(R.string.yv), getString(i16), true, true, this.f76895s);
    }

    private void n() {
        zc1.k0.a().postToWorker(new v2(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        JsApiChooseImage$ChooseRequest jsApiChooseImage$ChooseRequest = (JsApiChooseImage$ChooseRequest) appBrandProxyUIProcessTask$ProcessRequest;
        this.f76883d = jsApiChooseImage$ChooseRequest;
        jsApiChooseImage$ChooseRequest.f76801m = true;
        jsApiChooseImage$ChooseRequest.f76796e = Math.max(1, Math.min(9, jsApiChooseImage$ChooseRequest.f76796e));
        this.f76886g = 16;
        if (!k()) {
            tw4.u7.makeText(getActivityContext(), getString(R.string.kb), 1).show();
        }
        j();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v, com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        if (this.f76893q.contains(Integer.valueOf(i16))) {
            return;
        }
        if (i17 == 0) {
            if ((i16 == 1 || i16 == 3) && !x8.K0(this.f76891o)) {
                com.tencent.mm.vfs.w6.h(this.f76891o);
                this.f76891o = null;
            }
            JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult = this.f76884e;
            jsApiChooseImage$ChooseResult.f76802d = 0;
            finishProcess(jsApiChooseImage$ChooseResult);
            return;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 3) {
                    if (i16 != 4) {
                        JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult2 = this.f76884e;
                        jsApiChooseImage$ChooseResult2.f76802d = -2;
                        finishProcess(jsApiChooseImage$ChooseResult2);
                        return;
                    }
                }
            }
            if (intent == null) {
                JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult3 = this.f76884e;
                jsApiChooseImage$ChooseResult3.f76802d = 0;
                finishProcess(jsApiChooseImage$ChooseResult3);
                return;
            }
            if (i16 == 2) {
                SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
                if (sightCaptureResult == null) {
                    JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult4 = this.f76884e;
                    jsApiChooseImage$ChooseResult4.f76802d = 0;
                    finishProcess(jsApiChooseImage$ChooseResult4);
                    return;
                }
                stringExtra = sightCaptureResult.f140012p;
            } else if (intent.getIntExtra("key_new_sight_media_opt_code", -1) != 0) {
                JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult5 = this.f76884e;
                jsApiChooseImage$ChooseResult5.f76802d = 0;
                finishProcess(jsApiChooseImage$ChooseResult5);
                return;
            } else {
                stringExtra = intent.getStringExtra("key_new_sight_image_path");
                if (x8.K0(stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseImage", "choose from new sight, but path is null", null);
                    JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult6 = this.f76884e;
                    jsApiChooseImage$ChooseResult6.f76802d = 0;
                    finishProcess(jsApiChooseImage$ChooseResult6);
                    return;
                }
            }
            this.f76891o = stringExtra;
            l(stringExtra);
            return;
        }
        if (intent == null) {
            JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult7 = this.f76884e;
            jsApiChooseImage$ChooseResult7.f76802d = 0;
            finishProcess(jsApiChooseImage$ChooseResult7);
            return;
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("CropImage_OutputPath_List");
        boolean booleanExtra = intent.getBooleanExtra("CropImage_Compress_Img", false);
        JsApiChooseImage$ChooseRequest jsApiChooseImage$ChooseRequest = this.f76883d;
        boolean z16 = jsApiChooseImage$ChooseRequest.f76799h;
        boolean z17 = jsApiChooseImage$ChooseRequest.f76800i;
        boolean z18 = ((z17 ^ true) && z16) || (booleanExtra && (z17 & z16));
        boolean z19 = intent.getBooleanExtra("isTakePhoto", false) || intent.getBooleanExtra("isPreviewPhoto", false);
        boolean z26 = this.f76883d.f76799h;
        boolean z27 = this.f76883d.f76800i;
        if (z18) {
            m(R.string.kc);
        }
        boolean z28 = !z18 && l7.f(stringArrayListExtra);
        if (z28) {
            m(R.string.n3);
        }
        zc1.k0.a().postToWorker(new y2(this, stringArrayListExtra, z19, z18, z28));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void onProcessInterrupted() {
        super.onProcessInterrupted();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f76894r;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f76894r = null;
        }
        this.f76893q.clear();
    }
}

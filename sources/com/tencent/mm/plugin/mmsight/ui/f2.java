package com.tencent.mm.plugin.mmsight.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.e74;

/* loaded from: classes13.dex */
public class f2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140533d;

    public f2(SightCaptureUI sightCaptureUI) {
        this.f140533d = sightCaptureUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ExecutionException, JSONException, InterruptedException {
        w63.m mVar;
        String str;
        int iD;
        com.tencent.mm.plugin.sight.base.b bVarC;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SightCaptureUI sightCaptureUI = this.f140533d;
        int i16 = sightCaptureUI.f140428h;
        if (i16 == 4) {
            int i17 = sightCaptureUI.W.f140022o;
            if (i17 == 1 || i17 == 2 || i17 == 7) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13820, Integer.valueOf(sightCaptureUI.Z ? sightCaptureUI.f140435p0 ? 2 : 1 : 0), Integer.valueOf(sightCaptureUI.W.f140022o), sightCaptureUI.W.f140024q, Long.valueOf(x8.i1()));
            }
            SightParams sightParams = sightCaptureUI.W;
            if (sightParams != null && sightCaptureUI.f140446u1) {
                y63.c.a(new y63.a(sightParams.f140022o));
            }
            Intent intent = new Intent();
            String filePath = sightCaptureUI.f140432n.getFilePath();
            boolean z16 = x8.f182599a;
            String strConcat = (filePath == null ? "" : filePath).concat(".thumb");
            if (sightCaptureUI.W.f140023p) {
                sightCaptureUI.N6(filePath, false);
            }
            if (v63.b.b() != null) {
                e74 e74Var = sightCaptureUI.N;
                v63.b bVarB = v63.b.b();
                if (bVarB.I == null) {
                    try {
                        bVarB.I = new JSONObject();
                        JSONObject jSONObject = new JSONObject();
                        bVarB.I.put("wxcamera", jSONObject);
                        jSONObject.put("model", bVarB.f379321a);
                        jSONObject.put("apiLevel", bVarB.f379322b);
                        jSONObject.put("screen", String.format("%dx%d", Integer.valueOf(bVarB.f379326f), Integer.valueOf(bVarB.f379327g)));
                        jSONObject.put("crop", String.format("%dx%d", Integer.valueOf(bVarB.f379332l), Integer.valueOf(bVarB.f379333m)));
                        jSONObject.put("preview", String.format("%dx%d", Integer.valueOf(bVarB.f379334n), Integer.valueOf(bVarB.f379335o)));
                        jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_ENCODER, String.format("%dx%d", Integer.valueOf(bVarB.f379336p), Integer.valueOf(bVarB.f379337q)));
                        jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, bVarB.f379338r);
                        jSONObject.put("deviceoutfps", bVarB.f379339s);
                        jSONObject.put("recordfps", bVarB.f379340t);
                        jSONObject.put("recordertype", bVarB.f379341u);
                        jSONObject.put("needRotateEachFrame", bVarB.f379343w);
                        jSONObject.put("isNeedRealtimeScale", bVarB.f379344x);
                        jSONObject.put("resolutionLimit", bVarB.f379345y);
                        jSONObject.put("videoBitrate", bVarB.f379342v);
                        str = "album_business_bubble_media_by_coordinate_longitude";
                        try {
                            jSONObject.put("wait2playtime", bVarB.G);
                            jSONObject.put("useback", bVarB.H);
                            v63.f0 f0Var = v63.w.f379439d;
                            jSONObject.put("presetIndex", f0Var != null ? f0Var.f379371c : -1);
                            jSONObject.put("recorderOption", vn.v1.f384941i.f384806h);
                        } catch (Exception e16) {
                            e = e16;
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CaptureStatistics", e, "buildJson error", new Object[0]);
                            e74Var.f397995h = bVarB.I.toString();
                            iD = sightCaptureUI.f140432n.d();
                            if (sightCaptureUI.f140446u1) {
                                iD = Math.round(bVarC.f152630a / 1000.0f);
                            }
                            intent.putExtra("key_req_result", new SightCaptureResult(sightCaptureUI.f140431m.Q, filePath, strConcat, sightCaptureUI.f140432n.a(), sightCaptureUI.f140450w1, iD, sightCaptureUI.N));
                            intent.putExtra("KSessionID", sightCaptureUI.W.f140024q);
                            intent.putExtra("latitude", sightCaptureUI.getIntent().getDoubleExtra("album_business_bubble_media_by_coordinate_latitude", 91.0d));
                            intent.putExtra("longitude", sightCaptureUI.getIntent().getDoubleExtra(str, 181.0d));
                            sightCaptureUI.setResult(-1, intent);
                            sightCaptureUI.finish();
                            ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        }
                    } catch (Exception e17) {
                        e = e17;
                        str = "album_business_bubble_media_by_coordinate_longitude";
                    }
                } else {
                    str = "album_business_bubble_media_by_coordinate_longitude";
                }
                e74Var.f397995h = bVarB.I.toString();
            } else {
                str = "album_business_bubble_media_by_coordinate_longitude";
            }
            iD = sightCaptureUI.f140432n.d();
            if (sightCaptureUI.f140446u1 && (bVarC = com.tencent.mm.plugin.sight.base.e.c(sightCaptureUI.f140432n.getFilePath(), true)) != null) {
                iD = Math.round(bVarC.f152630a / 1000.0f);
            }
            intent.putExtra("key_req_result", new SightCaptureResult(sightCaptureUI.f140431m.Q, filePath, strConcat, sightCaptureUI.f140432n.a(), sightCaptureUI.f140450w1, iD, sightCaptureUI.N));
            intent.putExtra("KSessionID", sightCaptureUI.W.f140024q);
            intent.putExtra("latitude", sightCaptureUI.getIntent().getDoubleExtra("album_business_bubble_media_by_coordinate_latitude", 91.0d));
            intent.putExtra("longitude", sightCaptureUI.getIntent().getDoubleExtra(str, 181.0d));
            sightCaptureUI.setResult(-1, intent);
            sightCaptureUI.finish();
        } else if (i16 == 3) {
            de5.c cVar = sightCaptureUI.f140440r1;
            if (cVar != null && !cVar.isDone()) {
                try {
                    sightCaptureUI.f140440r1.get();
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SightCaptureUI", e18, "wait saveCaptureImageThread error: %s", e18.getMessage());
                }
            }
            int i18 = sightCaptureUI.W.f140022o;
            if (i18 == 1 || i18 == 2 || i18 == 7) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13820, Integer.valueOf(sightCaptureUI.Z ? 1 : 0), Integer.valueOf(sightCaptureUI.W.f140022o), sightCaptureUI.W.f140024q, Long.valueOf(x8.i1()));
            }
            int i19 = sightCaptureUI.W.f140022o;
            if (i19 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13858, 1, 1, 1, 0);
            } else if (i19 == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13858, 2, 1, 1, 0);
            }
            Intent intent2 = new Intent();
            if (!((x8.K0(sightCaptureUI.C1) || (mVar = sightCaptureUI.f140432n) == null || !sightCaptureUI.C1.equals(mVar.q())) ? false : true) && sightCaptureUI.W.f140023p) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "is not Photo editted!", null);
                sightCaptureUI.N6(sightCaptureUI.f140432n.q(), true);
            }
            intent2.putExtra("key_req_result", new SightCaptureResult(sightCaptureUI.f140431m.Q, sightCaptureUI.f140432n.q()));
            intent2.putExtra("KSessionID", sightCaptureUI.W.f140024q);
            intent2.putExtra("latitude", sightCaptureUI.getIntent().getDoubleExtra("album_business_bubble_media_by_coordinate_latitude", 91.0d));
            intent2.putExtra("longitude", sightCaptureUI.getIntent().getDoubleExtra("album_business_bubble_media_by_coordinate_longitude", 181.0d));
            sightCaptureUI.setResult(-1, intent2);
            Bundle bundle = sightCaptureUI.E1;
            if (bundle == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "[reportPhotoEdit] date == null", null);
            } else if (sightCaptureUI.D1) {
                int i26 = bundle.getInt("report_info_emotion_count");
                int i27 = bundle.getInt("report_info_text_count");
                int i28 = bundle.getInt("report_info_mosaic_count");
                int i29 = bundle.getInt("report_info_doodle_count");
                boolean z17 = bundle.getBoolean("report_info_iscrop");
                int i36 = bundle.getInt("report_info_undo_count");
                boolean z18 = bundle.getBoolean("report_info_is_rotation");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "[reportPhotoEdit] emojiCount:%s,textCount:%s,mosaicCount:%s,penCount:%s,isCrop:%s,undoCount:%s,isRotation:%s", Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(i28), Integer.valueOf(i29), Integer.valueOf(z17 ? 1 : 0), Integer.valueOf(i36), Boolean.valueOf(z18));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13857, 1, 1, Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(i28), Integer.valueOf(i29), Integer.valueOf(z17 ? 1 : 0), Integer.valueOf(i36), 3, Integer.valueOf(z18 ? 1 : 0), sightCaptureUI.W.f140024q, Long.valueOf(x8.i1()));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "[reportPhotoEdit] reportPhotoEdit == false", null);
            }
            sightCaptureUI.finish();
            sightCaptureUI.P6(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

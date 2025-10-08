package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import androidx.activity.ComponentActivity;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecordStateChangeEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.autogen.mmdata.rpt.ChatHbClickStruct;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigSelectFileWithoutLoading;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.chatting.component.ch;
import com.tencent.mm.ui.chatting.component.kh;
import com.tencent.mm.ui.chatting.component.vk;
import dl.x00;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import wq4.e74;

/* loaded from: classes7.dex */
public class d4 implements com.tencent.mm.pluginsdk.ui.chat.v4 {

    /* renamed from: v */
    public static boolean f188436v = true;

    /* renamed from: a */
    public final ChatFooter f188437a;

    /* renamed from: b */
    public v55.n0 f188438b;

    /* renamed from: c */
    public final String f188439c;

    /* renamed from: d */
    public final com.tencent.mm.storage.d3 f188440d;

    /* renamed from: e */
    public String f188441e;

    /* renamed from: f */
    public final v55.n0 f188442f;

    /* renamed from: g */
    public final boolean f188443g;

    /* renamed from: h */
    public final boolean f188444h;

    /* renamed from: i */
    public boolean f188445i;

    /* renamed from: j */
    public final nx4.c f188446j;

    /* renamed from: k */
    public final String f188447k;

    /* renamed from: l */
    public String f188448l = "";

    /* renamed from: m */
    public final com.tencent.mm.modelbase.e1 f188449m = new j4(this);

    /* renamed from: n */
    public final com.tencent.mm.modelbase.f1 f188450n = new k4(this);

    /* renamed from: o */
    public volatile boolean f188451o = false;

    /* renamed from: p */
    public volatile boolean f188452p = false;

    /* renamed from: q */
    public final Object f188453q = new Object();

    /* renamed from: r */
    public final com.tencent.mm.sdk.platformtools.e4 f188454r = new com.tencent.mm.sdk.platformtools.e4(new m4(this), true);

    /* renamed from: s */
    public boolean f188455s = false;

    /* renamed from: t */
    public final com.tencent.mm.sdk.platformtools.e4 f188456t = new com.tencent.mm.sdk.platformtools.e4(new n4(this), true);

    /* renamed from: u */
    public final com.tencent.mm.pluginsdk.ui.chat.u f188457u;

    public d4(nx4.c cVar, ChatFooter chatFooter, String str) {
        this.f188447k = "";
        p4 p4Var = new p4(this);
        this.f188457u = p4Var;
        this.f188446j = cVar;
        this.f188437a = chatFooter;
        this.f188439c = str;
        this.f188440d = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
        boolean zE4 = com.tencent.mm.storage.d3.E4(cVar.v());
        this.f188443g = zE4;
        this.f188444h = zE4;
        this.f188442f = new v55.n0(new v55.m0() { // from class: com.tencent.mm.ui.chatting.d4$$a
            @Override // v55.m0
            public final Object a() {
                return (Vibrator) this.f188458a.f188446j.g().getSystemService("vibrator");
            }
        });
        this.f188438b = new v55.n0(new v55.m0() { // from class: com.tencent.mm.ui.chatting.d4$$c
            @Override // v55.m0
            public final Object a() {
                com.tencent.mm.modelbase.g1 p0Var;
                d4 d4Var = this.f188460a;
                if (com.tencent.mm.storage.d3.y4(d4Var.f188439c)) {
                    p0Var = new q24.w();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "initRecorder new VoiceRemindRecorder().", null);
                } else {
                    p0Var = new wk.p0(d4Var.f188446j.g(), false);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "initRecorder new SceneVoiceRecorder, not use Speex", null);
                }
                p0Var.h(d4Var.f188450n);
                p0Var.b(d4Var.f188449m);
                return p0Var;
            }
        });
        chatFooter.setAppPanelListener(p4Var);
        ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_jump_to_record_media, true);
        this.f188447k = (String) nt0.n8.b().q().l(2, null);
    }

    public static x4 D(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has("wording")) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("wording");
        if (!jSONObjectOptJSONObject.has(str)) {
            return null;
        }
        x4 x4Var = new x4();
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str);
        x4Var.f193288a = jSONObjectOptJSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        x4Var.f193289b = jSONObjectOptJSONObject2.optString("desc");
        return x4Var;
    }

    public static x4 F(y4 y4Var) {
        if (y4Var == null) {
            return null;
        }
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        return "zh_CN".equals(strD) ? y4Var.f193314b : "zh_TW".equals(strD) ? y4Var.f193316d : "zh_HK".equals(strD) ? y4Var.f193315c : y4Var.f193317e;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean I(java.lang.String r5) {
        /*
            java.lang.Class<qb0.g0> r0 = qb0.g0.class
            bv4.m r1 = bv4.n0.c(r0)
            qb0.g0 r1 = (qb0.g0) r1
            pb0.s3 r1 = (pb0.s3) r1
            r1.getClass()
            java.util.HashMap r1 = com.tencent.mm.plugin.luckymoney.model.z4.f137047a
            boolean r5 = nt0.b2.Q(r5)
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            if (r5 == 0) goto L2b
            nt0.e r5 = nt0.n8.b()
            com.tencent.mm.storage.r2 r5 = r5.q()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_NEWYEAR_UNION_SWITCH_INT_SYNC
            java.lang.Object r5 = r5.m(r3, r2)
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L5d
        L2b:
            bv4.m r5 = bv4.n0.c(r0)
            qb0.g0 r5 = (qb0.g0) r5
            pb0.s3 r5 = (pb0.s3) r5
            r5.getClass()
            boolean r5 = com.tencent.mm.plugin.luckymoney.model.z4.s()
            if (r5 == 0) goto L4d
            nt0.e r5 = nt0.n8.b()
            com.tencent.mm.storage.r2 r5 = r5.q()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_HK_NEWYEAR_SWITCH_INT_SYNC
            java.lang.Object r5 = r5.m(r3, r2)
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L5d
        L4d:
            nt0.e r5 = nt0.n8.b()
            com.tencent.mm.storage.r2 r5 = r5.q()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_NEWYEAR_SWITCH_INT_SYNC
            java.lang.Object r5 = r5.m(r3, r2)
            java.lang.Integer r5 = (java.lang.Integer) r5
        L5d:
            nt0.e r3 = nt0.n8.b()
            com.tencent.mm.storage.r2 r3 = r3.q()
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_NEWYEAR_LOCAL_SWITCH_INT
            java.lang.Object r2 = r3.m(r4, r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r3 = nt0.w1.n()
            r4 = 1
            if (r3 != 0) goto L76
            r3 = r4
            goto L77
        L76:
            r3 = r1
        L77:
            if (r3 != 0) goto L8d
            bv4.m r0 = bv4.n0.c(r0)
            qb0.g0 r0 = (qb0.g0) r0
            pb0.s3 r0 = (pb0.s3) r0
            r0.getClass()
            boolean r0 = com.tencent.mm.plugin.luckymoney.model.z4.s()
            if (r0 == 0) goto L8b
            goto L8d
        L8b:
            r0 = r1
            goto L8e
        L8d:
            r0 = r4
        L8e:
            int r5 = r5.intValue()
            if (r5 == r4) goto L9d
            int r5 = r2.intValue()
            if (r5 != r4) goto L9b
            goto L9d
        L9b:
            r5 = r1
            goto L9e
        L9d:
            r5 = r4
        L9e:
            if (r5 == 0) goto La2
            if (r0 != 0) goto La3
        La2:
            r1 = r4
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.d4.I(java.lang.String):boolean");
    }

    public static void K(int i16, int i17, String str) {
        ChatHbClickStruct chatHbClickStruct = new ChatHbClickStruct();
        chatHbClickStruct.f52903d = i16;
        chatHbClickStruct.f52906g = System.currentTimeMillis();
        chatHbClickStruct.f52904e = chatHbClickStruct.b("SessionId", str, true);
        chatHbClickStruct.f52905f = i17;
        chatHbClickStruct.k();
    }

    public static void q(d4 d4Var, String str, boolean z16) {
        d4Var.getClass();
        HashMap map = new HashMap();
        map.put("redenvelope_entry_has_reddot", Boolean.valueOf(z16));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("redenvelope_entry_actionsheet_hb", str, map, 34068);
    }

    public static void r(d4 d4Var, String str) {
        d4Var.getClass();
        Intent intent = new Intent();
        int iAa = ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(d4Var.E());
        intent.putExtra("key_way", 1);
        intent.putExtra("key_chatroom_num", iAa);
        intent.putExtra("key_type", 1);
        intent.putExtra("key_from", 1);
        intent.putExtra("key_username", d4Var.E());
        intent.putExtra("key_session_id", str);
        intent.putExtra("pay_channel", 14);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        nx4.c cVar = d4Var.f188446j;
        g0Var.c(25925, 2, 3, Float.valueOf(is4.a.q(cVar.g())), 0, 0);
        ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ya();
        oq4.l.j(cVar.g(), "luckymoney", ".ui.LuckyMoneyNewPrepareUI", intent, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0106 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void s(com.tencent.mm.ui.chatting.d4 r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.d4.s(com.tencent.mm.ui.chatting.d4):void");
    }

    public static void t(d4 d4Var) {
        d4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "do get config", null);
        String strE = d4Var.E();
        qb0.g0 g0Var = (qb0.g0) bv4.n0.c(qb0.g0.class);
        String strE2 = d4Var.E();
        ((pb0.s3) g0Var).getClass();
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        int i16 = 0;
        if (nt0.b2.Q(strE2)) {
            int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_HAS_SOURCE_INT_SYNC, 0)).intValue();
            ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).getClass();
            rg0.j1.d().g(new com.tencent.mm.plugin.luckymoney.model.l5("v1.0", iIntValue, strE));
            return;
        }
        ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
        if (com.tencent.mm.plugin.luckymoney.model.z4.s()) {
            ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).getClass();
            rg0.j1.d().g(new a23.f(strE));
            return;
        }
        int iIntValue2 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_HAS_SOURCE_INT_SYNC, 0)).intValue();
        boolean zE4 = com.tencent.mm.storage.d3.E4(strE);
        nx4.c cVar = d4Var.f188446j;
        if (zE4) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25925, 2, 3, Float.valueOf(is4.a.q(cVar.g())), 0, 0);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25925, 1, 1, Float.valueOf(is4.a.q(cVar.g())), 0, 0);
            i16 = 25;
        }
        ((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).getClass();
        rg0.j1.d().g(new com.tencent.mm.plugin.luckymoney.model.k5(i16, "v1.0", iIntValue2, strE));
    }

    public static void u(d4 d4Var, String str) {
        d4Var.getClass();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11701, 1, 0, 0, 1, 1);
        Intent intent = new Intent();
        intent.putExtra("key_way", 0);
        intent.putExtra("key_type", 0);
        intent.putExtra("key_from", 1);
        intent.putExtra("key_username", d4Var.E());
        intent.putExtra("key_session_id", str);
        intent.putExtra("pay_channel", 11);
        nx4.c cVar = d4Var.f188446j;
        g0Var.c(25925, 1, 1, Float.valueOf(is4.a.q(cVar.g())), 0, 0);
        ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ya();
        oq4.l.j(cVar.g(), "luckymoney", ".ui.LuckyMoneyNewPrepareUI", intent, null);
    }

    public void A(int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        nx4.c cVar = this.f188446j;
        Activity activityG = cVar.g();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(activityG, "android.permission.CAMERA", 18, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), cVar.g());
        if (zA) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 1, 1);
            VideoTransPara videoTransPara = new SightParams(1, i16).f140016f;
            RecordConfigProvider recordConfigProviderE = RecordConfigProvider.e(videoTransPara, videoTransPara.f66757h * 1000, 1);
            SnsMethodCalculate.markStartTimeMs("getC2CVideoCompositionSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            v55.c1 c1Var = v55.c1.f378898a;
            int i17 = c1Var.i(v55.y.RepairerConfig_Media_C2CRecordUseVideoComposition_Int, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditorVideoCompositionConfig", "C2CVideoCompositionSwitch repairConfig: " + i17, null);
            if (eo.q.b("xlab") && (i17 == 0 || i17 == 1)) {
                recordConfigProviderE.a(2, "com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout");
            }
            Bundle bundle = new Bundle();
            bundle.putInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 1);
            bundle.putBoolean("key_edit_video_remux_show_progress", ((d80.x1) ((e80.v0) bv4.n0.c(e80.v0.class))).aa());
            recordConfigProviderE.M = bundle;
            SnsMethodCalculate.markEndTimeMs("getC2CVideoCompositionSwitch", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            SnsMethodCalculate.markStartTimeMs("c2cUseCameraKitRecord", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            Object objD = c1Var.d(v55.y.RepairerConfig_Camera_Component_Int, 0);
            boolean z17 = kotlin.jvm.internal.o.b(objD, 0) || !kotlin.jvm.internal.o.b(objD, 1);
            SnsMethodCalculate.markEndTimeMs("c2cUseCameraKitRecord", "com.tencent.mm.plugin.sns.statistics.EditorVideoCompositionConfig");
            boolean z18 = this.f188444h;
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "useCameraKitRecord", null);
                com.tencent.mm.plugin.sns.statistics.d dVar = com.tencent.mm.plugin.sns.statistics.d.f155086a;
                int i18 = dVar.i();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "useCameraKitImproveLayout >> %d", Integer.valueOf(i18));
                if (i18 > 0) {
                    dVar.a(recordConfigProviderE, i18);
                    recordConfigProviderE.M.putInt("key_camera_instance", dVar.f());
                    recordConfigProviderE.M.putBoolean("key_record_keep_ratio", true);
                    if (z18) {
                        recordConfigProviderE.M.putInt("key_maas_template_scene", 8);
                    } else {
                        recordConfigProviderE.M.putInt("key_maas_template_scene", 6);
                    }
                    recordConfigProviderE.a(2, "com.tencent.mm.plugin.vlog.ui.video.improve.ImproveEditorVideoCompositionPluginLayout");
                    int i19 = c1Var.i(v55.y.RepairerConfig_Media_PhotoImproveEdit_Int, 0);
                    if (i19 != 0 ? i19 == 1 : ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_photo_edit_improve_enable, true)) {
                        recordConfigProviderE.a(1, "com.tencent.mm.plugin.recordvideo.plugin.improve_photo.ImproveRecordEditPhotoPluginLayout");
                    } else {
                        recordConfigProviderE.a(1, "com.tencent.mm.plugin.recordvideo.plugin.parent.RecordEditPhotoPluginLayout");
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "no useCameraKitImproveLayout", null);
                    recordConfigProviderE.a(0, CameraKitPluginLayout.class.getName());
                    int i26 = c1Var.i(v55.y.RepairerConfig_Media_PhotoImproveEdit_Int, 0);
                    if (i26 != 0 ? i26 == 1 : ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_photo_edit_improve_enable, true)) {
                        recordConfigProviderE.a(1, "com.tencent.mm.plugin.recordvideo.plugin.improve_photo.ImproveBaseEditPhotoLayout");
                    }
                }
                int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_c2c_camerakit_multiple_kbps, -1);
                int i27 = com.tencent.mm.sdk.platformtools.r4.G().getInt("key_record_without_edit", 1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CRecordStrategy", "guessEditRecord time:" + i27 + " ratio:" + iSa, null);
                if (iSa < 1) {
                    iSa = i27 < 1 ? 5 : 1;
                }
                recordConfigProviderE.M.putInt("key_record_bitrate_ratio", iSa);
                recordConfigProviderE.M.putBoolean("key_edit_enable_emoji_search", true);
            }
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_c2c_ignore_remux_without_edit, false)) {
                recordConfigProviderE.f146455d = 2;
            }
            VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
            videoCaptureReportInfo.f146476d = 3;
            if (z18) {
                videoCaptureReportInfo.f146476d = 4;
            }
            String strE = E();
            String str = strE != null ? strE : "";
            videoCaptureReportInfo.f146486q = str;
            videoCaptureReportInfo.f146487r = z18 ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str) : 0;
            recordConfigProviderE.I = videoCaptureReportInfo;
            UICustomParam uICustomParam = new UICustomParam((go.a) null);
            Map map = uICustomParam.f61692h;
            Boolean bool = Boolean.TRUE;
            HashMap map2 = (HashMap) map;
            map2.put("plugin_filter", bool);
            map2.put("plugin_poi", bool);
            map2.put("plugin_tip", bool);
            map2.put("plugin_menu", bool);
            recordConfigProviderE.f146463o = uICustomParam;
            ((d80.d2) ((e80.w0) bv4.n0.c(e80.w0.class))).aa((ComponentActivity) cVar.g(), recordConfigProviderE, new i4(this));
        }
    }

    public void B() {
        VoipEvent voipEvent = new VoipEvent();
        x00 x00Var = voipEvent.f52286g;
        x00Var.f214525b = 5;
        x00Var.f214528e = E();
        x00Var.f214527d = this.f188446j.g();
        x00Var.f214529f = 4;
        ChatFooter chatFooter = this.f188437a;
        if (chatFooter.o0()) {
            chatFooter.setBottomPanelVisibility(8);
        }
        voipEvent.e();
    }

    public void C() {
        VoipEvent voipEvent = new VoipEvent();
        x00 x00Var = voipEvent.f52286g;
        x00Var.f214525b = 5;
        x00Var.f214528e = E();
        x00Var.f214527d = this.f188446j.g();
        x00Var.f214529f = 2;
        ChatFooter chatFooter = this.f188437a;
        if (chatFooter.o0()) {
            chatFooter.setBottomPanelVisibility(8);
        }
        voipEvent.e();
    }

    public String E() {
        com.tencent.mm.storage.d3 d3Var = this.f188440d;
        if (d3Var != null && com.tencent.mm.storage.d3.E3(d3Var.h1())) {
            return this.f188439c;
        }
        if (d3Var == null) {
            return null;
        }
        return d3Var.h1();
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(nx4.c r29, int r30, android.content.Intent r31) {
        /*
            Method dump skipped, instructions count: 869
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.d4.G(nx4.c, int, android.content.Intent):void");
    }

    public void H(Object obj) {
        SightCaptureResult sightCaptureResult;
        if (obj instanceof e80.g1) {
            e80.g1 g1Var = (e80.g1) obj;
            int i16 = g1Var.f219659b;
            nx4.c cVar = this.f188446j;
            if (i16 != -1 || g1Var.f219660c != 0) {
                cVar.f315264l.onActivityResult(com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX, i16, new Intent());
                return;
            }
            e74 e74Var = new e74();
            e74Var.f397992e = true;
            e74Var.f397991d = false;
            e80.f1 f1VarA = g1Var.a();
            e80.h1 h1Var = f1VarA.f219647a;
            e80.h1 h1Var2 = e80.h1.f219669e;
            String str = f1VarA.f219648b;
            if (h1Var == h1Var2) {
                sightCaptureResult = new SightCaptureResult(true, str);
            } else {
                String strR = com.tencent.mm.vfs.w6.r(str);
                String str2 = f1VarA.f219648b;
                sightCaptureResult = new SightCaptureResult(true, str2, f1VarA.f219649c, strR, rj.k.e(str2), Math.round((f1VarA.f219650d * 1.0f) / 1000.0f), e74Var);
            }
            RecordMediaReportInfo recordMediaReportInfo = g1Var.f219663f;
            if (recordMediaReportInfo != null) {
                boolean z16 = ((Integer) recordMediaReportInfo.b("KEY_ADD_EMOJI_COUNT_INT", 0)).intValue() != 0;
                boolean z17 = ((Integer) recordMediaReportInfo.b("KEY_ADD_TEXT_COUNT_INT", 0)).intValue() != 0;
                boolean z18 = ((Integer) recordMediaReportInfo.b("KEY_SELECT_MUSIC_INT", 0)).intValue() != 0;
                boolean z19 = z16 || z17;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CRecordStrategy", "updateCurrentRecord stickerEdit:" + z19 + " musicEdit:" + z18, null);
                if (z19 || z18) {
                    com.tencent.mm.sdk.platformtools.r4.G().putInt("key_record_without_edit", 0);
                } else {
                    com.tencent.mm.sdk.platformtools.r4.G().putInt("key_record_without_edit", com.tencent.mm.sdk.platformtools.r4.G().getInt("key_record_without_edit", 1) + 1);
                }
            }
            Intent intent = new Intent();
            String strE = E();
            rj.l lVar = aw0.u2.f10015c;
            sightCaptureResult.f140008i = aw0.a3.a(strE);
            intent.putExtra("key_req_result", sightCaptureResult);
            wn4.b quoteSendExtCommonInfo = this.f188437a.getQuoteSendExtCommonInfo();
            if (quoteSendExtCommonInfo != null) {
                m45.d.b(intent, "key_quote_extcommon", quoteSendExtCommonInfo, new m45.h());
            }
            cVar.f315264l.onActivityResult(com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX, g1Var.f219659b, intent);
        }
    }

    public final void J(int i16) {
        RecordStateChangeEvent recordStateChangeEvent = new RecordStateChangeEvent();
        recordStateChangeEvent.f52014g.f213303a = i16;
        recordStateChangeEvent.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean L() {
        /*
            r10 = this;
            nx4.c r0 = r10.f188446j
            com.tencent.mm.ui.chatting.BaseChattingUIFragment r1 = r0.f315264l
            r2 = 1
            r1.enableOptionMenu(r2)
            com.tencent.mm.ui.chatting.BaseChattingUIFragment r0 = r0.f315264l
            r0.enableBackMenu(r2)
            v55.n0 r0 = r10.f188438b
            java.lang.Object r0 = r0.d()
            r1 = 0
            java.lang.String r3 = "MicroMsg.ChattingFooterEventImpl"
            r4 = 0
            if (r0 == 0) goto Le2
            v55.n0 r0 = r10.f188438b
            java.lang.Object r0 = r0.b()
            com.tencent.mm.modelbase.g1 r0 = (com.tencent.mm.modelbase.g1) r0
            boolean r0 = r0.i()
            java.lang.String r5 = "medianote"
            if (r0 == 0) goto L44
            com.tencent.mm.storage.d3 r0 = r10.f188440d
            java.lang.String r0 = r0.h1()
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L3f
            int r0 = nt0.w1.q()
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 != 0) goto L3f
            r0 = r2
            goto L40
        L3f:
            r0 = r4
        L40:
            if (r0 == 0) goto L44
            r0 = r2
            goto L45
        L44:
            r0 = r4
        L45:
            v55.n0 r6 = r10.f188438b
            java.lang.Object r6 = r6.b()
            com.tencent.mm.modelbase.g1 r6 = (com.tencent.mm.modelbase.g1) r6
            boolean r6 = r6.stop()
            com.tencent.mm.sdk.platformtools.e4 r7 = r10.f188454r
            r7.d()
            com.tencent.mm.sdk.platformtools.e4 r7 = r10.f188456t
            r7.d()
            if (r0 == 0) goto Ldb
            com.tencent.mm.storage.i8 r0 = new com.tencent.mm.storage.i8
            r0.<init>()
            r0.G1(r5)
            r7 = 34
            r0.setType(r7)
            r0.p1(r2)
            sn0.f0 r2 = sn0.g0.U0
            boolean r2 = r2.j()
            if (r2 != 0) goto L7a
            java.lang.String r2 = r10.f188441e
            r0.m1(r2)
        L7a:
            r2 = 2
            r0.C1(r2)
            java.lang.String r7 = nt0.w1.s()
            v55.n0 r8 = r10.f188438b
            java.lang.Object r8 = r8.b()
            com.tencent.mm.modelbase.g1 r8 = (com.tencent.mm.modelbase.g1) r8
            int r8 = r8.k()
            long r8 = (long) r8
            java.lang.String r4 = dw0.u0.d(r7, r8, r4)
            r0.g1(r4)
            long r4 = nt0.g9.o(r5)
            r0.h1(r4)
            v55.n0 r4 = r10.f188438b
            java.lang.Object r4 = r4.b()
            com.tencent.mm.modelbase.g1 r4 = (com.tencent.mm.modelbase.g1) r4
            int r4 = r4.e()
            if (r4 != r2) goto Lb0
            java.lang.String r2 = "SOURCE_SILK_FILE"
            r0.r3(r2)
        Lb0:
            nt0.e r2 = nt0.n8.b()
            s53.e0 r2 = r2.v()
            com.tencent.mm.storage.k8 r2 = (com.tencent.mm.storage.k8) r2
            long r4 = r2.Ka(r0)
            r7 = 0
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 > 0) goto Lca
            java.lang.String r0 = "insertLocalMsg fail"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r1)
            goto Ldb
        Lca:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "insertLocalMsg success, msgId = "
            r0.<init>(r2)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r1)
        Ldb:
            java.lang.String r0 = "keep_app_silent"
            com.tencent.mm.sdk.platformtools.f3.b(r0)
            r4 = r6
            goto Le8
        Le2:
            java.lang.String r0 = "stopRecording recorder.get() == null"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r1)
        Le8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.d4.L():boolean");
    }

    public final void M() {
        com.tencent.mm.sdk.platformtools.m2.g();
        nx4.c cVar = this.f188446j;
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingContext", "[smoothScrollBy] dis:%s duration:%s", 0, 0);
        ChattingUIFragment chattingUIFragment = (ChattingUIFragment) cVar.f315265m;
        chattingUIFragment.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "[smoothScrollBy] dis:%d duration:%d", 0, 0);
        chattingUIFragment.f186640t.smoothScrollBy(0, 0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public String a() {
        return this.f188438b.d() != null ? ((com.tencent.mm.modelbase.g1) this.f188438b.b()).a() : "";
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void b(View view) {
        this.f188446j.I(true, false, false);
        M();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public long c() {
        if (this.f188438b.d() != null) {
            return ((com.tencent.mm.modelbase.g1) this.f188438b.b()).c();
        }
        return 0L;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean d(String str) {
        com.tencent.mm.sdk.platformtools.m2.g();
        nx4.c cVar = this.f188446j;
        cVar.I(true, false, false);
        M();
        return ((ch) ((hx4.t1) cVar.f315255c.a(hx4.t1.class))).k0(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean e() {
        synchronized (this.f188453q) {
            this.f188451o = true;
        }
        if (!this.f188452p) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "jacks in voice rcd stop but not begin.", null);
            return false;
        }
        this.f188452p = false;
        this.f188446j.M(false);
        n();
        this.f188437a.E0(com.tencent.mm.pluginsdk.ui.chat.q4.Cancel);
        w0 w0VarK0 = ((vk) ((hx4.e2) this.f188446j.f315255c.a(hx4.e2.class))).k0();
        if (w0VarK0 != null) {
            w0VarK0.l();
        }
        ((kh) ((hx4.q1) this.f188446j.f315255c.a(hx4.q1.class))).j0(4);
        ((kh) ((hx4.q1) this.f188446j.f315255c.a(hx4.q1.class))).m0();
        J(1);
        ((vk) ((hx4.e2) this.f188446j.f315255c.a(hx4.e2.class))).p0(this.f188446j.f315264l, false);
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean f() {
        synchronized (this.f188453q) {
            this.f188451o = true;
        }
        if (!this.f188452p) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "ever never begin.", null);
            return false;
        }
        this.f188452p = false;
        this.f188446j.M(false);
        nx4.c cVar = this.f188446j;
        cVar.f315264l.enableOptionMenu(true);
        cVar.f315264l.enableBackMenu(true);
        if (this.f188438b.d() != null) {
            ((com.tencent.mm.modelbase.g1) this.f188438b.b()).f();
            this.f188454r.d();
            this.f188456t.d();
        }
        this.f188437a.E0(com.tencent.mm.pluginsdk.ui.chat.q4.StopRecord);
        w0 w0VarK0 = ((vk) ((hx4.e2) this.f188446j.f315255c.a(hx4.e2.class))).k0();
        if (w0VarK0 != null) {
            w0VarK0.l();
        }
        ((kh) ((hx4.q1) this.f188446j.f315255c.a(hx4.q1.class))).j0(4);
        ((kh) ((hx4.q1) this.f188446j.f315255c.a(hx4.q1.class))).m0();
        J(1);
        ((vk) ((hx4.e2) this.f188446j.f315255c.a(hx4.e2.class))).p0(this.f188446j.f315264l, false);
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean g() {
        synchronized (this.f188453q) {
            this.f188451o = true;
        }
        if (!this.f188452p) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "jacks in voice rcd stop but not begin.", null);
            return false;
        }
        this.f188452p = false;
        this.f188446j.M(false);
        if (L()) {
            if (((com.tencent.mm.modelbase.g1) this.f188438b.b()).j() != null) {
                this.f188437a.T0(false, true);
            }
            this.f188437a.setExitType(0);
            ChatFooter chatFooter = this.f188437a;
            if (!chatFooter.f179774v3) {
                if (1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_trans_txt_edu_user_switch, 1)) {
                    SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(ChatFooter.B5, 0);
                    if (sharedPreferences.getInt("trans2txt_edu_key", 0) == 0) {
                        sharedPreferences.edit().putInt("trans2txt_edu_key", 1).apply();
                        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
                        String strC = chatFooter.D2.c();
                        i8Var.h1(nt0.g9.o(strC));
                        i8Var.G1(strC);
                        i8Var.g1(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.k8z));
                        i8Var.setType(10000);
                        i8Var.C1(6);
                        i8Var.p1(0);
                        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).Ka(i8Var);
                    }
                }
            }
            this.f188437a.E0(com.tencent.mm.pluginsdk.ui.chat.q4.SendVoice);
            ((com.tencent.mm.ui.chatting.component.o2) ((hx4.p) this.f188446j.f315255c.a(hx4.p.class))).j0();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "record stop on stop request resetRcdStatus", null);
        } else {
            this.f188437a.M0();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "record stop on stop request setRcdTooShort", null);
        }
        w0 w0VarK0 = ((vk) ((hx4.e2) this.f188446j.f315255c.a(hx4.e2.class))).k0();
        if (w0VarK0 != null) {
            w0VarK0.l();
        }
        ((kh) ((hx4.q1) this.f188446j.f315255c.a(hx4.q1.class))).j0(4);
        ((kh) ((hx4.q1) this.f188446j.f315255c.a(hx4.q1.class))).m0();
        J(1);
        ((vk) ((hx4.e2) this.f188446j.f315255c.a(hx4.e2.class))).p0(this.f188446j.f315264l, false);
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void h(String str) {
        ((ch) ((hx4.t1) this.f188446j.f315255c.a(hx4.t1.class))).i0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            r7 = 1
            if (r8 == 0) goto L9
            int r8 = r8.getAction()
            if (r8 != r7) goto L67
        L9:
            nx4.c r8 = r6.f188446j
            com.tencent.mm.pluginsdk.ui.tools.m3 r0 = r8.o()
            com.tencent.mm.pluginsdk.ui.tools.l3 r0 = r0.q()
            com.tencent.mm.pluginsdk.ui.tools.m3 r1 = r8.o()
            com.tencent.mm.pluginsdk.ui.tools.l3 r1 = r1.q()
            int r1 = r1.getCount()
            int r1 = r1 - r7
            java.lang.Object r0 = r0.getItem(r1)
            com.tencent.mm.storage.i8 r0 = (com.tencent.mm.storage.i8) r0
            r1 = 0
            if (r0 == 0) goto L49
            long r2 = r0.W1()
            java.lang.Class<r53.i3> r0 = r53.i3.class
            wg0.a r0 = rg0.j1.s(r0)
            r53.i3 r0 = (r53.i3) r0
            com.tencent.mm.plugin.messenger.foundation.u1 r0 = (com.tencent.mm.plugin.messenger.foundation.u1) r0
            com.tencent.mm.storage.k8 r0 = r0.Ka()
            java.lang.String r4 = r8.v()
            long r4 = r0.A5(r4)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L49
            r0 = r7
            goto L4a
        L49:
            r0 = r1
        L4a:
            if (r0 != 0) goto L61
            hz4.z r0 = r8.h()
            r0.getClass()
            boolean r0 = r0 instanceof qy4.d
            if (r0 == 0) goto L61
            hz4.z r7 = r8.h()
            hy4.m r8 = hy4.m.ACTION_LAST_PAGE
            r7.b(r8, r1)
            goto L64
        L61:
            r8.I(r7, r1, r1)
        L64:
            r6.M()
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.d4.i(android.view.View, android.view.MotionEvent):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean j(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        dw0.x0.p(str);
        dw0.r0.fa().e();
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void k(boolean z16) {
        nx4.c cVar = this.f188446j;
        if (z16) {
            ((kh) ((hx4.q1) cVar.f315255c.a(hx4.q1.class))).k0();
        } else {
            ((kh) ((hx4.q1) cVar.f315255c.a(hx4.q1.class))).m0();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void l() {
        this.f188446j.o().postDelayed(new o4(this), 100L);
        M();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0117  */
    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.d4.m():boolean");
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void n() {
        nx4.c cVar = this.f188446j;
        cVar.f315264l.enableOptionMenu(true);
        cVar.f315264l.enableBackMenu(true);
        if (this.f188438b.d() != null) {
            ((com.tencent.mm.modelbase.g1) this.f188438b.b()).cancel();
            this.f188454r.d();
            this.f188456t.d();
        }
        this.f188437a.E0(com.tencent.mm.pluginsdk.ui.chat.q4.Cancel);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public boolean o(String str, int i16, com.tencent.mm.storage.i8 i8Var) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || i16 <= 0 || dw0.x0.j(str) == null) {
            return false;
        }
        if (dw0.x0.t(str, i16, 0, i8Var) && ((com.tencent.mm.modelbase.g1) this.f188438b.b()).j() != null) {
            this.f188437a.T0(false, true);
        }
        dw0.r0.fa().e();
        return true;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void onPause() {
        if (this.f188438b.d() != null) {
            if (!(uv4.a.f376280b && kotlin.jvm.internal.o.b(uv4.a.f376279a, ((com.tencent.mm.modelbase.g1) this.f188438b.b()).a()))) {
                if (!(uv4.a.f376282d && kotlin.jvm.internal.o.b(uv4.a.f376281c, ((com.tencent.mm.modelbase.g1) this.f188438b.b()).a()))) {
                    L();
                }
            }
        }
        this.f188454r.d();
        this.f188456t.d();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void onResume() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void p(View view) {
        this.f188446j.I(true, false, false);
        M();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.v4
    public void release() {
    }

    public boolean v() {
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        nx4.c cVar = this.f188446j;
        if (((i70.e) oVar).da(cVar.f315264l, vj0.b.L(), "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG, 201)) {
            return true;
        }
        co.a.makeText(cVar.g(), cVar.q().getString(R.string.igw), 1).show();
        return false;
    }

    public void w() {
        boolean z16;
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        nx4.c cVar = this.f188446j;
        Activity activityG = cVar.g();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(activityG, "android.permission.CAMERA", 22, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), cVar.g());
        if (zA) {
            h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
            Activity activityG2 = cVar.g();
            ((g70.f) jVar2).getClass();
            boolean zA2 = pp4.u.a(activityG2, "android.permission.RECORD_AUDIO", 22, "", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", Boolean.valueOf(zA2), new com.tencent.mm.sdk.platformtools.c4(), cVar.g());
            if (zA2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "onEnterMultiTalk", null);
                Intent intent = new Intent();
                if (((x03.x0) xv0.d.a()).f(E())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "onEnterMultiTalk, but now is in share location!", null);
                    co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.g16, 0).show();
                    return;
                }
                if (E() != null) {
                    List listMa = ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).ma(E());
                    String str = (String) nt0.n8.b().q().l(2, null);
                    boolean zYa = ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).ya(E());
                    Iterator it = listMa.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z16 = false;
                            break;
                        }
                        String str2 = (String) it.next();
                        if (str != null && str.equals(str2)) {
                            z16 = true;
                            break;
                        }
                    }
                    if (((LinkedList) listMa).size() >= r83.j.e() && !z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "onEnterMultiTalk, but > max 9 members!", null);
                        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        co.a.makeText(context, context.getString(R.string.h26, r83.j.e() + ""), 0).show();
                        return;
                    }
                    if (z16) {
                        ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).getClass();
                        if (com.tencent.mm.plugin.multitalk.model.e3.sa().x()) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "onEnterMultiTalk, but already in it!", null);
                            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                            co.a.makeText(context2, context2.getString(R.string.h1r), 0).show();
                            return;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "onEnterMultiTalk, already inlist, but in fact not multitalking now!", null);
                    }
                    if (((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).Ba()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "onEnterMultiTalk, but already in VoIP or multitalk!", null);
                        Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        co.a.makeText(context3, context3.getString(R.string.h1r), 0).show();
                        return;
                    } else {
                        if (gp.b.e(cVar.g())) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "onEnterMultiTalk, but already in appbrand voice!", null);
                            return;
                        }
                        gp.b.s(cVar.g());
                        if (gp.b.l(cVar.g(), true) || gp.b.q(cVar.g(), true)) {
                            return;
                        }
                        if (zYa) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "onEnterMultiTalk, but this group already in multitalk, alter take in or not tips!", null);
                            tw4.e1.z(cVar.g(), cVar.q().getString(R.string.h38), "", cVar.q().getString(R.string.h1_), cVar.q().getString(R.string.h16), new h4(this), null);
                            return;
                        }
                    }
                }
                intent.putExtra("chatroomName", E());
                intent.putExtra("key_need_gallery", true);
                intent.putExtra("titile", cVar.q().getString(R.string.h2w));
                oq4.l.j(cVar.g(), "multitalk", ".ui.MultiTalkSelectContactUI", intent, null);
                ChatFooter chatFooter = this.f188437a;
                if (chatFooter.o0()) {
                    chatFooter.setBottomPanelVisibility(8);
                }
            }
        }
    }

    public void x() {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        nx4.c cVar = this.f188446j;
        Activity activityG = cVar.g();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(activityG, "android.permission.RECORD_AUDIO", 83, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), cVar.g());
        if (zA) {
            ChatFooter chatFooter = this.f188437a;
            if (chatFooter.o0()) {
                chatFooter.setBottomPanelVisibility(8);
            }
            VoipEvent voipEvent = new VoipEvent();
            x00 x00Var = voipEvent.f52286g;
            x00Var.f214525b = 5;
            x00Var.f214528e = E();
            x00Var.f214527d = cVar.g();
            x00Var.f214529f = 3;
            voipEvent.e();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11033, 4, 2, 0);
        }
    }

    public void y() {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        nx4.c cVar = this.f188446j;
        Activity activityG = cVar.g();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(activityG, "android.permission.CAMERA", 21, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), cVar.g());
        if (zA) {
            h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
            Activity activityG2 = cVar.g();
            ((g70.f) jVar2).getClass();
            boolean zA2 = pp4.u.a(activityG2, "android.permission.RECORD_AUDIO", 21, "", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterEventImpl", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", Boolean.valueOf(zA2), new com.tencent.mm.sdk.platformtools.c4(), cVar.g());
            if (zA2) {
                ChatFooter chatFooter = this.f188437a;
                if (chatFooter.o0()) {
                    chatFooter.setBottomPanelVisibility(8);
                }
                VoipEvent voipEvent = new VoipEvent();
                x00 x00Var = voipEvent.f52286g;
                x00Var.f214525b = 5;
                x00Var.f214528e = E();
                x00Var.f214527d = cVar.g();
                x00Var.f214529f = 2;
                voipEvent.e();
            }
        }
    }

    public void z() {
        Intent intent = new Intent();
        nx4.c cVar = this.f188446j;
        intent.setClass(cVar.g(), FileSelectorUI.class);
        intent.putExtra("TO_USER", this.f188439c);
        if (!(((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa() && qy1.d.g().c(new RepairerConfigSelectFileWithoutLoading()) == 1)) {
            cVar.X(intent, 227, new w4(this));
        } else {
            j45.t.e(intent, true);
            ((com.tencent.mm.ui.tc) ((MMFragmentActivity) cVar.g()).startActivityForResult(intent)).f196675a = new com.tencent.mm.ui.rc() { // from class: com.tencent.mm.ui.chatting.d4$$b
                @Override // com.tencent.mm.ui.rc
                public final void a(int i16, Intent intent2) {
                    d4 d4Var = this.f188459a;
                    d4Var.G(d4Var.f188446j, i16, intent2);
                }
            };
        }
    }
}

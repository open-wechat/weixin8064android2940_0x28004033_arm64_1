package com.tencent.mm.plugin.game.media;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.sight.api.o;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.game.api.GameShareOption;
import com.tencent.mm.plugin.game.commlib.i;
import com.tencent.mm.plugin.game.commlib.util.l;
import com.tencent.mm.plugin.game.commlib.util.m;
import com.tencent.mm.plugin.sight.base.b;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;
import com.tencent.mm.plugin.webview.model.g4;
import com.tencent.mm.plugin.webview.model.j5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import cs.s0;
import ds.r0;
import gb0.z0;
import gi3.c;
import hb0.m0;
import iw1.d0;
import java.util.HashMap;
import mu0.r;
import n90.e;
import rg0.j1;
import rv2.d4;
import rv2.e4;
import sv2.d;
import tw4.a;
import tw4.u7;
import vv2.q1;

@a(19)
/* loaded from: classes10.dex */
public class GameVideoEditorProxyUI extends MMBaseActivity {

    /* renamed from: x */
    public static final String f131654x = m.b(l.ONE_MONTH) + "haowan/";

    /* renamed from: f */
    public Context f131655f;

    /* renamed from: g */
    public int f131656g;

    /* renamed from: h */
    public String f131657h;

    /* renamed from: i */
    public String f131658i;

    /* renamed from: m */
    public String f131659m;

    /* renamed from: n */
    public SparseArray f131660n;

    /* renamed from: p */
    public i1 f131662p;

    /* renamed from: q */
    public b f131663q;

    /* renamed from: o */
    public GameShareOption f131661o = null;

    /* renamed from: r */
    public String f131664r = "";

    /* renamed from: s */
    public String f131665s = "";

    /* renamed from: t */
    public boolean f131666t = true;

    /* renamed from: u */
    public boolean f131667u = false;

    /* renamed from: v */
    public int f131668v = 0;

    /* renamed from: w */
    public final c f131669w = new d4(this);

    /* JADX WARN: Removed duplicated region for block: B:57:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String F6(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r0 = com.tencent.mm.plugin.game.commlib.i.e()
            if (r0 == 0) goto Lb
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r0 = com.tencent.mm.plugin.game.commlib.i.f130976a
            vv2.t1 r0 = r0.GeneralJumpInfo
            goto Lf
        Lb:
            com.tencent.mm.plugin.game.commlib.i.s()
            r0 = 0
        Lf:
            if (r0 == 0) goto L39
            java.util.LinkedList r0 = r0.f386782d
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.L0(r0)
            if (r1 != 0) goto L39
            java.util.Iterator r0 = r0.iterator()
        L1d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L39
            java.lang.Object r1 = r0.next()
            vv2.o3 r1 = (vv2.o3) r1
            int r2 = r1.f386651d
            r3 = 2
            if (r2 != r3) goto L1d
            java.lang.String r2 = r1.f386653f
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L1d
            java.lang.String r0 = r1.f386653f
            goto L3b
        L39:
            java.lang.String r0 = "https://game.weixin.qq.com/cgi-bin/h5/static/appcenter/publish.html?ssid=5&scene=5"
        L3b:
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "?video_info="
            r1.append(r0)
            java.lang.String r0 = "MicroMsg.Haowan.GameVideoEditorProxyUI"
            if (r6 != 0) goto L6d
            lf0.g r6 = new lf0.g
            r6.<init>()
            java.lang.String r2 = "videoUrl"
            r6.h(r2, r5)     // Catch: lf0.f -> L68
            java.lang.String r5 = "thumbUrl"
            android.content.Intent r2 = r4.getIntent()     // Catch: lf0.f -> L68
            java.lang.String r3 = "thumb_url"
            java.lang.String r2 = r2.getStringExtra(r3)     // Catch: lf0.f -> L68
            r6.h(r5, r2)     // Catch: lf0.f -> L68
        L68:
            java.lang.String r5 = r6.toString()
            goto L8c
        L6d:
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: org.json.JSONException -> L7c
            r5.<init>(r6)     // Catch: org.json.JSONException -> L7c
            r6 = 0
            org.json.JSONObject r5 = r5.getJSONObject(r6)     // Catch: org.json.JSONException -> L7c
            java.lang.String r5 = r5.toString()     // Catch: org.json.JSONException -> L7c
            goto L8c
        L7c:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "json_err:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r6, r5)
            java.lang.String r5 = ""
        L8c:
            java.lang.String r5 = java.net.URLEncoder.encode(r5)
            r1.append(r5)
            java.lang.String r5 = "&from="
            r1.append(r5)
            int r5 = r4.f131656g
            r1.append(r5)
            java.lang.String r5 = "&appid="
            r1.append(r5)
            java.lang.String r5 = r4.f131658i
            r1.append(r5)
            java.lang.String r5 = "&game_info="
            r1.append(r5)
            android.content.Intent r5 = r4.getIntent()
            java.lang.String r6 = "game_info"
            java.lang.String r5 = r5.getStringExtra(r6)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "publish url:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r5)
            java.lang.String r5 = r1.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.media.GameVideoEditorProxyUI.F6(java.lang.String, java.lang.String):java.lang.String");
    }

    public final VideoTransPara G6() {
        VideoTransPara videoTransParaPa;
        q1 q1Var;
        int i16 = this.f131656g;
        if (i16 == 3 || i16 == 5) {
            ((z0) ((m0) n0.c(m0.class))).getClass();
            videoTransParaPa = r.Ka().Pa(1);
        } else {
            ((z0) ((m0) n0.c(m0.class))).getClass();
            videoTransParaPa = r.Ka().Pa(0);
        }
        q1 q1Var2 = null;
        if (i.e() != null) {
            q1Var = i.f130976a.GameSight;
        } else {
            i.s();
            q1Var = null;
        }
        if (q1Var != null) {
            if (i.e() != null) {
                q1Var2 = i.f130976a.GameSight;
            } else {
                i.s();
            }
            videoTransParaPa.f66753d = (int) q1Var2.f386694e;
            videoTransParaPa.f66754e = (int) q1Var2.f386695f;
            videoTransParaPa.f66756g = (int) q1Var2.f386693d;
            videoTransParaPa.f66760n = (int) q1Var2.f386696g;
            videoTransParaPa.f66757h = (int) q1Var2.f386697h;
        }
        return videoTransParaPa;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H6() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.media.GameVideoEditorProxyUI.H6():void");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        int i18;
        int i19 = i17;
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 121) {
            if (i19 == -1) {
                if (intent != null && (this.f131656g == 3 || this.f131667u)) {
                    x3.i(new e4(this, null, intent.getStringExtra("key_video_info")), 0L);
                    setResult(-1);
                    return;
                }
            } else if (i19 == 0 || i19 == 3000 || i19 == 3001) {
                com.tencent.mm.game.report.l.c(this, 87, 8763, 1, 2, this.f131668v, vd0.a.a(this.f131656g, null));
            } else if (i19 == 888) {
                m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "video edit in background", null);
                String strB = d.b(intent.getStringExtra("key_thumb_path"), this.f131659m);
                String stringExtra = intent.getStringExtra("key_bg_mix_task_id");
                int iW1 = x8.W1(intent.getIntExtra("key_video_duration", 0));
                b bVar = this.f131663q;
                int i26 = bVar.f152632c;
                int i27 = bVar.f152633d;
                int i28 = bVar.f152643n;
                if (i28 == 90 || i28 == 270) {
                    i18 = i27;
                    i27 = i26;
                } else {
                    i18 = i26;
                }
                String strI = j5.i("weixin://bgmixid/" + stringExtra, strB, iW1, i27, i18, 0);
                m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "videoInfo:%s", strI);
                intent.putExtra("key_video_info", strI);
                if (this.f131656g == 3 || this.f131667u) {
                    x3.i(new e4(this, null, intent.getStringExtra("key_video_info")), 0L);
                    return;
                }
                i19 = -1;
            } else {
                m2.e("MicroMsg.Haowan.GameVideoEditorProxyUI", "video check error: [%d]", Integer.valueOf(i17));
                HashMap map = new HashMap();
                map.put("failid", Integer.valueOf(i17));
                com.tencent.mm.game.report.l.c(this.f131655f, 87, 8763, 2, 56, this.f131668v, vd0.a.a(this.f131656g, map));
                u7.makeText(this.f131655f, R.string.fq3, 1).show();
                if (this.f131656g == 3) {
                    setResult(i19, intent);
                    finish();
                    ((s0) ((r0) n0.c(r0.class))).da(this.f131657h, "Invalid video format", this.f131658i, -3, "Invalid video format");
                    return;
                }
            }
        }
        setResult(i19, intent);
        finish();
        if (this.f131656g == 3) {
            ((s0) ((r0) n0.c(r0.class))).da(this.f131657h, "", this.f131658i, 0, "");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        String strI;
        super.onCreate(bundle);
        this.f131655f = this;
        this.f131656g = getIntent().getIntExtra("from", -1);
        this.f131657h = getIntent().getStringExtra("business_type");
        this.f131658i = getIntent().getStringExtra("appid");
        this.f131659m = getIntent().getStringExtra("video_path");
        Bundle bundleExtra = getIntent().getBundleExtra("ext_data");
        if (bundleExtra != null) {
            this.f131667u = bundleExtra.getBoolean("game_straight_to_publish", false);
        }
        this.f131668v = getIntent().getIntExtra("game_haowan_source_scene_id", 0);
        boolean zEquals = j1.u().d().m(y2.USERINFO_GAME_VIDEO_IS_BG_MIX_STRING, "1").equals("1");
        boolean z16 = ((ud0.i) ((ud0.l) n0.c(ud0.l.class))).aa(d0.clicfg_game_video_open_bg_mix, 1) == 1;
        m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "video bg mix, debugOpen:%b, xLabOpen:%b", Boolean.valueOf(zEquals), Boolean.valueOf(z16));
        if (zEquals && z16) {
            this.f131666t = true;
        } else {
            this.f131666t = false;
        }
        m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "video_path:%s", this.f131659m);
        o oVar = (o) n0.c(o.class);
        String str = this.f131659m;
        ((e) oVar).getClass();
        this.f131663q = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (getIntent().getBooleanExtra("need_edit", false)) {
            if (this.f131663q == null) {
                m2.e("MicroMsg.Haowan.GameVideoEditorProxyUI", "video is error", null);
                finish();
            } else {
                H6();
            }
        } else if (x8.K0(this.f131659m)) {
            x3.i(new e4(this, getIntent().getStringExtra("video_url"), null), 0L);
        } else if (this.f131663q == null) {
            m2.e("MicroMsg.Haowan.GameVideoEditorProxyUI", "video is error", null);
            finish();
        } else {
            VideoTransPara videoTransParaG6 = G6();
            if (w6.l(this.f131659m) > DownloadHelper.SAVE_LENGTH || videoTransParaG6.f66757h < this.f131663q.a()) {
                m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "videoLength(%d) > %d or videoDuration(%d) > paramDuration(%d), needEdit is invalid", Long.valueOf(w6.l(this.f131659m)), 104857600, Integer.valueOf(this.f131663q.a()), Integer.valueOf(videoTransParaG6.f66757h));
                H6();
            } else {
                String str2 = f131654x + "vsg_output_" + System.currentTimeMillis() + ".mp4";
                String str3 = this.f131659m;
                if (!str3.equals(str2)) {
                    w6.v(w6.s(str2));
                    w6.c(str3, str2);
                }
                this.f131659m = str2;
                WebViewJSSDKVideoItem webViewJSSDKVideoItemC = d.c(str2);
                if (webViewJSSDKVideoItemC == null) {
                    strI = null;
                } else {
                    String strB = d.b(null, str2);
                    WebViewJSSDKFileItem webViewJSSDKFileItemB = g4.f172862b.b(strB);
                    if (webViewJSSDKFileItemB != null) {
                        webViewJSSDKVideoItemC.f172705f = webViewJSSDKFileItemB.f172706g;
                    }
                    webViewJSSDKVideoItemC.f172718v.putInt("mark_edit_flag", 0);
                    strI = j5.i(webViewJSSDKVideoItemC.f172704e, strB, webViewJSSDKVideoItemC.f172722w, webViewJSSDKVideoItemC.f172713q, webViewJSSDKVideoItemC.f172712p, webViewJSSDKVideoItemC.f172711o);
                }
                if (strI == null) {
                    finish();
                } else {
                    x3.i(new e4(this, null, strI), 0L);
                }
            }
        }
        m2.j("MicroMsg.Haowan.GameVideoEditorProxyUI", "onCreate", null);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}

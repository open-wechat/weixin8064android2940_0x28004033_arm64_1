package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AddDownloadTaskEvent;
import com.tencent.mm.autogen.events.DownloadPageActionEvent;
import com.tencent.mm.autogen.events.GameDownloadReport4WebViewEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.tencentmap.mapsdk.maps.TencentMapInitializer;
import dl.ne;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.i53;
import wq4.j53;
import wq4.vb0;

@rg0.a2
/* loaded from: classes9.dex */
public class WebViewDownloadUI extends MMActivity {
    public static final List K = new LinkedList();
    public static final com.tencent.mm.plugin.downloader.model.g1 L = new k4();
    public TextView A;
    public Context B;
    public int C;
    public int D;
    public int E;
    public String F;
    public String G;
    public String H;
    public int I = 0;

    /* renamed from: J, reason: collision with root package name */
    public final com.tencent.mm.plugin.downloader.model.g1 f173692J = new l4(this);

    /* renamed from: e, reason: collision with root package name */
    public Button f173693e;

    /* renamed from: f, reason: collision with root package name */
    public Button f173694f;

    /* renamed from: g, reason: collision with root package name */
    public Button f173695g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f173696h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f173697i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f173698m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f173699n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f173700o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f173701p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f173702q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f173703r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f173704s;

    /* renamed from: t, reason: collision with root package name */
    public View f173705t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f173706u;

    /* renamed from: v, reason: collision with root package name */
    public ProgressBar f173707v;

    /* renamed from: w, reason: collision with root package name */
    public m4 f173708w;

    /* renamed from: x, reason: collision with root package name */
    public long f173709x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f173710y;

    /* renamed from: z, reason: collision with root package name */
    public int f173711z;

    public static void K6(WebViewDownloadUI webViewDownloadUI, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i16) {
        long jB;
        webViewDownloadUI.getClass();
        GameDownloadReport4WebViewEvent gameDownloadReport4WebViewEvent = new GameDownloadReport4WebViewEvent();
        ne neVar = gameDownloadReport4WebViewEvent.f51706g;
        neVar.f213664a = str;
        neVar.f213665b = str2;
        neVar.f213667d = str3;
        neVar.f213666c = str4;
        gameDownloadReport4WebViewEvent.e();
        webViewDownloadUI.O6(1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, str4, 2, str6, str, Integer.valueOf(webViewDownloadUI.E));
        com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
        t0Var.f91787a = str;
        t0Var.f91788b = str5;
        t0Var.f91790d = str7;
        t0Var.f91791e = str2;
        t0Var.f91793g = str4;
        t0Var.f91794h = str8;
        t0Var.f91795i = true;
        t0Var.f91792f = webViewDownloadUI.f173711z;
        t0Var.f91803q = str3;
        t0Var.f91798l = i16;
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_webview_download_use_mars, 1) == 1;
        int i17 = webViewDownloadUI.D;
        if (i17 == 1 && z16) {
            t0Var.f91808v = i17;
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jB = com.tencent.mm.plugin.downloader.model.r0.i().c(t0Var);
        } else {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewDownloadUI", "downloadOpBtn.onClick, lastDownloadId = %d, downloadId=%d, useMars=%b, downloadType=%d", Long.valueOf(webViewDownloadUI.f173709x), Long.valueOf(jB), Boolean.valueOf(z16), Integer.valueOf(webViewDownloadUI.D));
        webViewDownloadUI.f173709x = jB;
        ((LinkedList) K).add(Long.valueOf(jB));
        AddDownloadTaskEvent addDownloadTaskEvent = new AddDownloadTaskEvent();
        dl.j jVar = addDownloadTaskEvent.f51316g;
        jVar.f213205c = jB;
        jVar.f213204b = false;
        jVar.f213203a = webViewDownloadUI.C;
        jVar.f213206d = webViewDownloadUI.G;
        addDownloadTaskEvent.e();
        webViewDownloadUI.f173710y = true;
        if (jB > 0) {
            webViewDownloadUI.P6(m4.DOWNLOADING);
        } else {
            co.a.makeText(webViewDownloadUI.getContext(), webViewDownloadUI.getString(R.string.l5w), 1).show();
            webViewDownloadUI.finish();
        }
    }

    public final void L6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewDownloadUI", "finishCancel", null);
        Intent intent = new Intent();
        intent.putExtra("key_result_err_code", 2);
        intent.putExtra("key_result_err_msg", "user cancel");
        setResult(-1, intent);
        finish();
    }

    public final void M6(String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewDownloadUI", "finishFailed %s", str);
        Intent intent = new Intent();
        intent.putExtra("key_result_err_code", 3);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = "download failed";
        }
        intent.putExtra("key_result_err_msg", str);
        setResult(-1, intent);
        finish();
    }

    public final void N6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewDownloadUI", "finishWithResult %s", Boolean.valueOf(this.f173710y));
        if (this.f173710y) {
            finish();
        } else {
            L6();
        }
    }

    public final void O6(int i16) {
        String stringExtra = getIntent().getStringExtra("download_app_id");
        DownloadPageActionEvent downloadPageActionEvent = new DownloadPageActionEvent();
        dl.h4 h4Var = downloadPageActionEvent.f51441g;
        h4Var.f212992a = i16;
        h4Var.f212993b = stringExtra;
        downloadPageActionEvent.e();
    }

    public final void P6(m4 m4Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewDownloadUI", "setDownloadState old=%s new=%s", this.f173708w, m4Var);
        this.f173708w = m4Var;
        int iOrdinal = m4Var.ordinal();
        if (iOrdinal == 0) {
            this.f173693e.setVisibility(0);
            this.A.setVisibility(8);
            this.f173694f.setVisibility(8);
            this.f173695g.setVisibility(0);
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        this.f173693e.setVisibility(8);
        this.f173694f.setVisibility(0);
        this.A.setText(getString(R.string.f49395l60, 0));
        this.A.setVisibility(0);
        this.f173695g.setVisibility(4);
    }

    public final void Q6(String str) {
        tw4.e1.x(this, "", getResources().getString(R.string.f49396l61), getResources().getString(R.string.f46425vi), new d4(this, str));
    }

    public final void R6(vb0 vb0Var) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        String stringExtra6;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z16;
        boolean z17;
        int i16;
        String str7;
        String str8;
        boolean z18;
        this.f173707v.setVisibility(8);
        S6(true);
        P6(m4.TO_DOWNLOAD);
        if (vb0Var != null) {
            stringExtra = vb0Var.f412388i;
            str2 = vb0Var.f412384e;
            stringExtra2 = vb0Var.f412383d;
            stringExtra4 = vb0Var.f412385f;
            stringExtra3 = vb0Var.f412387h;
            stringExtra5 = vb0Var.f412391o;
            String str9 = vb0Var.f412386g;
            String str10 = vb0Var.f412389m;
            str3 = vb0Var.f412390n;
            stringExtra6 = str10;
            str = str9;
        } else {
            stringExtra = getIntent().getStringExtra("task_url");
            String stringExtra7 = getIntent().getStringExtra("task_name");
            String stringExtra8 = getIntent().getStringExtra("file_md5");
            stringExtra2 = getIntent().getStringExtra("thumb_url");
            stringExtra3 = getIntent().getStringExtra("app_developer");
            stringExtra4 = getIntent().getStringExtra("app_version");
            stringExtra5 = getIntent().getStringExtra("app_desc");
            String stringExtra9 = getIntent().getStringExtra("app_privacy_url");
            stringExtra6 = getIntent().getStringExtra("app_permission_url");
            str = stringExtra8;
            str2 = stringExtra7;
            str3 = stringExtra9;
        }
        String str11 = stringExtra;
        String str12 = str;
        String stringExtra10 = getIntent().getStringExtra("alternative_url");
        long longExtra = getIntent().getLongExtra("task_size", 0L);
        String stringExtra11 = getIntent().getStringExtra("extInfo");
        String stringExtra12 = getIntent().getStringExtra("fileType");
        String stringExtra13 = getIntent().getStringExtra("appid");
        this.F = getIntent().getStringExtra("package_name");
        String stringExtra14 = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String stringExtra15 = getIntent().getStringExtra("page_url");
        String str13 = stringExtra5;
        int intExtra = getIntent().getIntExtra("task_scene", 0);
        this.C = getIntent().getIntExtra("page_scene", 0);
        this.D = getIntent().getIntExtra("task_download_type", 0);
        String str14 = stringExtra14;
        String str15 = stringExtra6;
        String str16 = "MicroMsg.WebViewDownloadUI";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewDownloadUI", "onCreate: md5=%s, url=%s, extInfo=%s, fileType=%s, appId=%s, packageName=%s, taskSize=%d, thumbUrl=%s, pageScene=%s,fromScene=%s", str12, str11, stringExtra11, stringExtra12, stringExtra13, this.F, Long.valueOf(longExtra), stringExtra2, Integer.valueOf(this.C), Integer.valueOf(this.E));
        String str17 = stringExtra13;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, str17, 1, stringExtra15, str11, Integer.valueOf(this.E));
        this.f173711z = com.tencent.mm.sdk.platformtools.x8.O(stringExtra12, 1);
        String str18 = "";
        String str19 = com.tencent.mm.sdk.platformtools.x8.K0(str14) ? str2 == null ? "" : str2 : str14;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str19)) {
            oj.o0(this.f173696h.getPaint(), 0.8f);
            this.f173696h.setText(str19);
            this.f173696h.setVisibility(0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3) || com.tencent.mm.sdk.platformtools.x8.K0(stringExtra4) || com.tencent.mm.sdk.platformtools.x8.K0(this.F)) {
            try {
                Map mapC = com.tencent.mm.sdk.platformtools.da.c(com.tencent.mm.sdk.platformtools.x8.d(getAssets().open("app_info_arrays.xml")), "apps", null);
                int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".apps.$count"), 0);
                int i17 = 0;
                while (i17 < iO) {
                    StringBuilder sb6 = new StringBuilder();
                    String str20 = str18;
                    sb6.append(".apps.app");
                    sb6.append(i17 > 0 ? Integer.valueOf(i17) : str20);
                    String string = sb6.toString();
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(string);
                    int i18 = iO;
                    sb7.append(".$name");
                    String str21 = (String) mapC.get(sb7.toString());
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(string);
                    str4 = str17;
                    try {
                        sb8.append(".$package");
                        String str22 = (String) mapC.get(sb8.toString());
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(string);
                        str5 = str16;
                        try {
                            sb9.append(".$task");
                            String str23 = (String) mapC.get(sb9.toString());
                            str6 = str14;
                            try {
                                if (!str21.equalsIgnoreCase(str6) && !str21.equalsIgnoreCase(str2) && !str22.equalsIgnoreCase(this.F) && !str23.equalsIgnoreCase(str2)) {
                                    i17++;
                                    str14 = str6;
                                    str18 = str20;
                                    iO = i18;
                                    str16 = str5;
                                    str17 = str4;
                                }
                                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra4)) {
                                    stringExtra4 = (String) mapC.get(string + ".$version");
                                }
                                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
                                    stringExtra3 = (String) mapC.get(string + ".$developer");
                                }
                                if (com.tencent.mm.sdk.platformtools.x8.K0(this.F)) {
                                    this.F = str22;
                                }
                            } catch (IOException unused) {
                            }
                        } catch (IOException unused2) {
                        }
                    } catch (IOException unused3) {
                    }
                }
            } catch (IOException unused4) {
            }
            str4 = str17;
            str5 = str16;
            str6 = str14;
        } else {
            str4 = str17;
            str5 = str16;
            str6 = str14;
        }
        String str24 = str4;
        String str25 = str5;
        com.tencent.mm.sdk.platformtools.m2.j(str25, "title:%s taskName:%s, package:%s, version:%s, developer:%s, permissionUrl:%s, privacyAgreementUrl:%s", str6, str2, this.F, stringExtra4, stringExtra3, str15, str3);
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra4)) {
            this.f173697i.setVisibility(8);
            this.f173698m.setVisibility(8);
            z16 = false;
        } else {
            this.f173697i.setText(stringExtra4);
            this.f173697i.setVisibility(0);
            this.f173698m.setVisibility(0);
            z16 = true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
            this.f173699n.setVisibility(8);
            this.f173700o.setVisibility(8);
            z17 = false;
        } else {
            this.f173699n.setText(stringExtra3);
            this.f173699n.setVisibility(0);
            this.f173700o.setVisibility(0);
            z17 = z16;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str13)) {
            i16 = 0;
            this.f173701p.setVisibility(8);
            this.f173702q.setVisibility(8);
        } else {
            this.f173701p.setText(str13);
            i16 = 0;
            this.f173701p.setVisibility(0);
            this.f173702q.setVisibility(0);
        }
        View view = this.f173705t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI", "startDownload", "(Lcom/tencent/mm/protocal/protobuf/DownloadAppInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI", "startDownload", "(Lcom/tencent/mm/protocal/protobuf/DownloadAppInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.F) && (com.tencent.mm.sdk.platformtools.x8.K0(str15) || com.tencent.mm.sdk.platformtools.x8.K0(str3))) {
            z18 = false;
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str15) || com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                str7 = str15;
                str8 = String.format("<a href='https://dldir1v6.qq.com/weixin/android/wechat_webview_download_appinfo_new.html?fun=%s&package=%s'>%s</a>  |  <a href='https://dldir1v6.qq.com/weixin/android/wechat_webview_download_appinfo_new.html?fun=%s&package=%s'>%s</a>", "permission", this.F, getString(R.string.l5n), TencentMapInitializer.KEY_AGREE_PRIVACY, this.F, getString(R.string.l5o));
            } else {
                StringBuilder sb10 = new StringBuilder("<a href='");
                str7 = str15;
                sb10.append(str7);
                sb10.append("'>%s</a>  |  <a href='");
                sb10.append(str3);
                sb10.append("'>%s</a>");
                str8 = String.format(sb10.toString(), getString(R.string.l5n), getString(R.string.l5o));
            }
            this.f173706u.setText(str8);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(this.f173706u, 1);
            this.f173706u.setVisibility(0);
            if (this.f173706u != null && !com.tencent.mm.sdk.platformtools.x8.K0(str7) && !com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                CharSequence text = this.f173706u.getText();
                if (text instanceof Spanned) {
                    for (com.tencent.mm.pluginsdk.ui.span.x0 x0Var : (com.tencent.mm.pluginsdk.ui.span.x0[]) ((Spanned) text).getSpans(0, text.length(), com.tencent.mm.pluginsdk.ui.span.x0.class)) {
                        x0Var.setSpanClickCallback(new WebViewDownloadUI$$a(this, str7, str3));
                    }
                }
            }
            z18 = z17;
        }
        if (!z18) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, str24, 7, stringExtra15, str11, Integer.valueOf(this.E));
            this.G = "Missing required parameters: developer, app_version, privacy_agreement_url or permission_url.";
            com.tencent.mm.sdk.platformtools.m2.s(str25, "Finish without all elements", null);
            co.a.makeText(this, getString(R.string.f49397l62, this.G), 1).show();
            M6(this.G);
            return;
        }
        if (longExtra > 0) {
            this.f173693e.setText(getString(R.string.l5r, com.tencent.mm.sdk.platformtools.x8.g0(longExtra)));
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36520d1);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.f36487c6);
        int intExtra2 = getIntent().getIntExtra("icon_res_id", R.raw.webview_download_thumb_unknown);
        vu0.a aVarB = vu0.a.b();
        ImageView imageView = this.f173703r;
        wu0.f fVar = new wu0.f();
        fVar.f417294o = intExtra2;
        fVar.f417282c = true;
        fVar.f417301v = true;
        fVar.f417289j = dimensionPixelSize2;
        fVar.f417290k = dimensionPixelSize2;
        fVar.f417302w = true;
        fVar.f417299t = true;
        fVar.f417300u = dimensionPixelSize;
        fVar.f417281b = true;
        aVarB.h(stringExtra2, imageView, fVar.a());
        this.f173693e.setOnClickListener(new g4(this, str11, str12, stringExtra11, str24, stringExtra10, stringExtra15, str2, intExtra));
        this.f173694f.setOnClickListener(new h4(this, str24, stringExtra15, str11));
        this.f173695g.setOnClickListener(new i4(this));
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().a(this.f173692J);
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().a(L);
    }

    public final void S6(boolean z16) {
        this.f173693e.setVisibility(z16 ? 0 : 8);
        this.f173694f.setVisibility(z16 ? 0 : 8);
        this.f173695g.setVisibility(z16 ? 0 : 8);
        this.f173696h.setVisibility(z16 ? 0 : 8);
        this.f173697i.setVisibility(z16 ? 0 : 8);
        this.f173698m.setVisibility(z16 ? 0 : 8);
        this.f173699n.setVisibility(z16 ? 0 : 8);
        this.f173700o.setVisibility(z16 ? 0 : 8);
        this.f173701p.setVisibility(z16 ? 0 : 8);
        this.f173702q.setVisibility(z16 ? 0 : 8);
        this.f173703r.setVisibility(z16 ? 0 : 8);
        this.f173704s.setVisibility(z16 ? 0 : 8);
        View view = this.f173705t;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI", "updateAllInfoView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewDownloadUI", "updateAllInfoView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f173706u.setVisibility(z16 ? 4 : 8);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9t;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        N6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.B = this;
        setMMTitle("");
        setBackBtn(new c4(this));
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        overridePendingTransition(com.tencent.mm.ui.nc.f196245a, com.tencent.mm.ui.nc.f196246b);
        this.f173693e = (Button) findViewById(R.id.d3p);
        this.f173694f = (Button) findViewById(R.id.f40724d32);
        this.f173695g = (Button) findViewById(R.id.f40722d30);
        this.f173696h = (TextView) findViewById(R.id.d3o);
        this.f173697i = (TextView) findViewById(R.id.d46);
        this.f173698m = (TextView) findViewById(R.id.d47);
        this.f173699n = (TextView) findViewById(R.id.d3_);
        this.f173700o = (TextView) findViewById(R.id.d3a);
        this.f173701p = (TextView) findViewById(R.id.d38);
        this.f173702q = (TextView) findViewById(R.id.d39);
        this.f173705t = findViewById(R.id.d0v);
        this.f173703r = (ImageView) findViewById(R.id.f40731d42);
        this.f173704s = (ImageView) findViewById(R.id.f40732d43);
        this.A = (TextView) findViewById(R.id.f40733d44);
        this.f173707v = (ProgressBar) findViewById(R.id.imd);
        this.f173706u = (TextView) findViewById(R.id.a1a);
        int intExtra = getIntent().getIntExtra("from_scene", 0);
        this.E = intExtra;
        if (intExtra == 5) {
            String stringExtra = getIntent().getStringExtra("download_app_id");
            this.H = stringExtra;
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                Q6("invalid download app id");
            } else {
                String downloadAppId = this.H;
                this.f173707v.setVisibility(0);
                S6(false);
                j4 j4Var = new j4(this, downloadAppId);
                ConcurrentHashMap concurrentHashMap = yi4.h.f437097a;
                kotlin.jvm.internal.o.g(downloadAppId, "downloadAppId");
                i53 i53Var = new i53();
                i53Var.f401342d = downloadAppId;
                i53Var.f401343e = com.tencent.mm.sdk.platformtools.z.f182626k ? 2 : 1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetDownloadAppInfoManager", "getDownloadAppInfo downloadAppId: " + i53Var.f401342d + ", system_version_type: " + i53Var.f401343e, null);
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66574a = i53Var;
                lVar.f66575b = new j53();
                lVar.f66576c = "/cgi-bin/micromsg-bin/get_download_app_info";
                lVar.f66577d = 27841;
                lVar.f66578e = 0;
                lVar.f66579f = 0;
                com.tencent.mm.modelbase.n1 n1VarE = com.tencent.mm.modelbase.c3.e(lVar.a(), new yi4.g(downloadAppId), false, null);
                kotlin.jvm.internal.o.f(n1VarE, "run(...)");
                yi4.h.f437097a.put(Integer.valueOf(n1VarE.hashCode()), new yi4.f(n1VarE, j4Var));
                this.I = n1VarE.hashCode();
            }
        } else {
            R6(null);
        }
        O6(-1);
        kq1.a aVar = (kq1.a) ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.WebViewDownloadUI)).ae(this, 12, 32337);
        aVar.Rd(this, getClass().getSimpleName());
        aVar.Wd(this, "post_session_id", ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).fa());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        TextView textView = this.f173706u;
        if (textView != null) {
            CharSequence text = textView.getText();
            if (text instanceof Spanned) {
                for (com.tencent.mm.pluginsdk.ui.span.x0 x0Var : (com.tencent.mm.pluginsdk.ui.span.x0[]) ((Spanned) text).getSpans(0, text.length(), com.tencent.mm.pluginsdk.ui.span.x0.class)) {
                    x0Var.setSpanClickCallback(null);
                }
            }
        }
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewDownloadUI", "onDestroy hasCallback=%b", Boolean.valueOf(this.f173710y));
        if (!this.f173710y) {
            AddDownloadTaskEvent addDownloadTaskEvent = new AddDownloadTaskEvent();
            dl.j jVar = addDownloadTaskEvent.f51316g;
            jVar.f213204b = true;
            jVar.f213203a = this.C;
            jVar.f213206d = this.G;
            addDownloadTaskEvent.e();
            this.f173710y = true;
        }
        yi4.f fVar = (yi4.f) yi4.h.f437097a.remove(Integer.valueOf(this.I));
        if (fVar != null) {
            rg0.j1.n().f345592b.c(fVar.f437094a.hashCode());
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().s(this.f173692J);
    }
}

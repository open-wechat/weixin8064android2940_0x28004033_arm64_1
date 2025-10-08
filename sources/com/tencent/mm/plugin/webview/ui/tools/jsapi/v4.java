package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.AddDownloadTaskEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.WebViewDownloadUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import wq4.j00;

/* loaded from: classes.dex */
public class v4 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175360e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175361f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f175362g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f175363h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f175364i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f175365m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f175366n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f175367o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f175368p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f175369q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ y0 f175370r;

    public v4(y0 y0Var, gj4.y2 y2Var, String str, String str2, String str3, long j16, String str4, String str5, String str6, String str7, String str8, int i16) {
        this.f175370r = y0Var;
        this.f175359d = y2Var;
        this.f175360e = str;
        this.f175361f = str2;
        this.f175362g = str3;
        this.f175363h = j16;
        this.f175364i = str4;
        this.f175365m = str5;
        this.f175366n = str6;
        this.f175367o = str7;
        this.f175368p = str8;
        this.f175369q = i16;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        y0 y0Var = this.f175370r;
        ProgressDialog progressDialog = y0Var.f175435g;
        if (progressDialog != null && progressDialog.isShowing()) {
            y0Var.f175435g.dismiss();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddDownloadApp check result errType:%d errCode:%d msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        gj4.y2 y2Var = this.f175359d;
        if (i16 != 0 || i17 != 0) {
            y0Var.j5(y2Var, "addDownloadApp:fail_check fail", null);
            return 0;
        }
        j00 j00Var = (j00) oVar.f66621b.f66604a;
        if (j00Var == null || j00Var.f402006f != 0) {
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(j00Var != null ? j00Var.f402006f : Integer.MAX_VALUE);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddDownloadApp %d", objArr);
            y0Var.j5(y2Var, "addDownloadApp:fail_check fail", null);
            return 0;
        }
        Intent intent = new Intent();
        intent.setClass(y0Var.f175432d, WebViewDownloadUI.class);
        intent.putExtra("task_name", this.f175360e);
        intent.putExtra("task_url", this.f175361f);
        intent.putExtra("alternative_url", this.f175362g);
        intent.putExtra("task_size", this.f175363h);
        intent.putExtra("file_md5", this.f175364i);
        intent.putExtra("extInfo", this.f175365m);
        intent.putExtra("appid", this.f175366n);
        intent.putExtra("package_name", this.f175367o);
        intent.putExtra("page_url", this.f175368p);
        intent.putExtra("page_scene", 0);
        intent.putExtra("thumb_url", j00Var.f402005e);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, j00Var.f402004d);
        intent.putExtra("task_download_type", this.f175369q);
        intent.putExtra("app_developer", (String) y2Var.f247333a.get("developer"));
        intent.putExtra("app_desc", (String) y2Var.f247333a.get("app_desc"));
        intent.putExtra("app_privacy_url", (String) y2Var.f247333a.get("privacy_agreement_url"));
        intent.putExtra("app_permission_url", (String) y2Var.f247333a.get("permission_url"));
        intent.putExtra("from_scene", 4);
        intent.addFlags(268435456);
        Context context = y0Var.f175432d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler$42", "callback", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/CommReqResp;Lcom/tencent/mm/modelbase/NetSceneBase;)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler$42", "callback", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/CommReqResp;Lcom/tencent/mm/modelbase/NetSceneBase;)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        y0Var.M = new IListener<AddDownloadTaskEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.MsgHandler$42$1
            {
                this.__eventId = 1058823164;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AddDownloadTaskEvent addDownloadTaskEvent = (AddDownloadTaskEvent) iEvent;
                HashMap map = null;
                if (!(addDownloadTaskEvent instanceof AddDownloadTaskEvent)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "mismatched event", null);
                    return false;
                }
                dl.j jVar = addDownloadTaskEvent.f51316g;
                if (jVar.f213203a != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "not jsapi api callback", null);
                    return false;
                }
                boolean z16 = jVar.f213204b;
                v4 v4Var = this.f174839d;
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "addDownloadApp callback, cancel", null);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(jVar.f213206d)) {
                        map = new HashMap();
                        map.put("detail_err_msg", jVar.f213206d);
                    }
                    v4Var.f175370r.j5(v4Var.f175359d, "addDownloadApp:cancel", map);
                    return false;
                }
                if (jVar.f213205c > 0) {
                    HashMap map2 = new HashMap();
                    map2.put("download_id", Long.valueOf(jVar.f213205c));
                    map2.put("detail_err_msg", jVar.f213206d);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "addDownloadApp callback, ok", null);
                    v4Var.f175370r.j5(v4Var.f175359d, "addDownloadApp:ok", map2);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "addDownloadApp callback, failed", null);
                    v4Var.f175370r.j5(v4Var.f175359d, "addDownloadApp:fail", null);
                }
                v4Var.f175370r.M.dead();
                return false;
            }
        };
        y0Var.M.alive();
        return 0;
    }
}

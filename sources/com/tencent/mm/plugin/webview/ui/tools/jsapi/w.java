package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.MenuItem;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.autogen.events.ScanPassportResultEvent;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import dl.ws;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f175379d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f175380e;

    public w(gj4.j jVar, gj4.y2 y2Var) {
        this.f175379d = jVar;
        this.f175380e = y2Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        final gj4.y2 y2Var = this.f175380e;
        final gj4.j jVar = this.f175379d;
        if (itemId == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(32227, "3,0,0,0");
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            IListener<ScanPassportResultEvent> iListener = new IListener<ScanPassportResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.JsApiChoosePassport$doScanPassport$1
                {
                    this.__eventId = -2051503330;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) throws JSONException {
                    ScanPassportResultEvent event = (ScanPassportResultEvent) iEvent;
                    kotlin.jvm.internal.o.g(event, "event");
                    ws wsVar = event.f52079g;
                    int i17 = wsVar.f214495a;
                    gj4.y2 y2Var2 = y2Var;
                    gj4.j jVar2 = jVar;
                    if (i17 == 0) {
                        jVar2.f247399d.c(y2Var2.f247558c, "choosePassport:fail", null);
                        IListener iListener2 = y.f175423e;
                        if (iListener2 != null) {
                            iListener2.dead();
                        }
                    } else if (i17 == 1) {
                        ArrayList cardBitmapArr = wsVar.f214497c;
                        kotlin.jvm.internal.o.f(cardBitmapArr, "cardBitmapArr");
                        if (cardBitmapArr.size() == 0) {
                            jVar2.f247399d.c(y2Var2.f247558c, "choosePassport:fail", null);
                        } else {
                            try {
                                ArrayList arrayList = new ArrayList();
                                Iterator it = cardBitmapArr.iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    String str = vj0.b.e() + "tmpScanLicense/";
                                    if (com.tencent.mm.vfs.w6.k(str)) {
                                        com.tencent.mm.vfs.w6.f(str);
                                    }
                                    com.tencent.mm.vfs.w6.v(str);
                                    com.tencent.mm.vfs.w6.u(str);
                                    String str2 = str + System.currentTimeMillis() + ResourcesUtils.JPG;
                                    com.tencent.mm.sdk.platformtools.x.z0(next instanceof Bitmap ? (Bitmap) next : null, 100, Bitmap.CompressFormat.JPEG, str2, true);
                                    WebViewJSSDKFileItem webViewJSSDKFileItemD = com.tencent.mm.plugin.webview.model.h4.d(str2);
                                    com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
                                    arrayList.add(webViewJSSDKFileItemD.f172704e);
                                }
                                HashMap map = new HashMap();
                                map.put("sourceType", "scan");
                                map.put("localIdArr", new JSONArray((String[]) arrayList.toArray(new String[0])));
                                jVar2.f247399d.c(y2Var2.f247558c, "choosePassport:ok", map);
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChoosePassport", "save scan license error: %s", e16.getMessage());
                                jVar2.f247399d.c(y2Var2.f247558c, "choosePassport:fail", null);
                            }
                        }
                        IListener iListener3 = y.f175423e;
                        if (iListener3 != null) {
                            iListener3.dead();
                        }
                    } else if (i17 == 2) {
                        jVar2.f247399d.c(y2Var2.f247558c, "choosePassport:cancel", null);
                        IListener iListener4 = y.f175423e;
                        if (iListener4 != null) {
                            iListener4.dead();
                        }
                    } else if (i17 == 3) {
                        try {
                            JSONObject jSONObject = new JSONObject(wsVar.f214496b);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(32227, "5," + jSONObject.getInt("scan_detail") + ',' + jSONObject.getLong("scan_time") + ',' + jSONObject.getString("scan_session_id") + ',' + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.c0.clicfg_android_passport_scan_oblique_control_value, 0.15f) + ',' + ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.c0.clicfg_android_passport_scan_stable_control_value, 15.0f) + ",," + jSONObject.optInt("is_vertical_screen"));
                        } catch (JSONException unused) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChoosePassport", "json error", null);
                        }
                    }
                    return true;
                }
            };
            y.f175423e = iListener;
            iListener.alive();
            Intent intent = new Intent();
            intent.putExtra("BaseScanUI_select_scan_mode", 11);
            intent.putExtra("KEY_SUPPORT_ORIENTATION", true);
            Object obj = y2Var.f247333a.get("scanDetailMsgMap");
            String str = obj instanceof String ? (String) obj : null;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChoosePassport", "JSPAI scan params: " + str, null);
                intent.putExtra("key_basescanui_scan_detail_msg_map", str);
            }
            oq4.l.j(jVar.f247396a, "scanner", ".ui.ScanPassportUI", intent, null);
            return;
        }
        if (itemId != 2) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(32227, "2,0,0,0");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChoosePassport", "real scene = %d", 1);
        h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
        Context context = jVar.f247396a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        boolean zGa = ((g70.f) jVar2).ga((Activity) context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 151, "", "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChoosePassport", "checkPermission checkStorage[%b]", Boolean.valueOf(zGa));
        if (zGa) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_pick_local_pic_capture", 1);
            intent2.putExtra("key_pick_local_pic_query_source_type", 8);
            intent2.putExtra("query_media_type", 1);
            intent2.putExtra("key_pick_local_pic_count", 1);
            String str2 = (String) y2Var.f247333a.get("liteAppBusinessScene");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChoosePassport", "doChooseImageIdCard liteapp business scene:%s", str2);
            if (str2.length() > 0) {
                intent2.putExtra("key_liteapp_business_scene", str2);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChoosePassport", "doChooseImageIdCard: realScene: %d, querySourceType: %d", 1, 8);
            Context context2 = jVar.f247396a;
            if (context2 instanceof MMActivity) {
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) context2).mmSetOnActivityResultCallback(new s(jVar, y2Var));
                oq4.l.o(jVar.f247396a, "webview", ".ui.tools.OpenFileChooserUI", intent2, 43, false);
            }
            Object obj2 = jVar.f247396a;
            if (obj2 instanceof i40.z) {
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.feature.lite.api.ILiteAppFeatureService.ISetOnActivityResult");
                ((i40.z) obj2).U2(new t(jVar, y2Var));
                oq4.l.o(jVar.f247396a, "webview", ".ui.tools.OpenFileChooserUI", intent2, 43, false);
            }
        }
    }
}

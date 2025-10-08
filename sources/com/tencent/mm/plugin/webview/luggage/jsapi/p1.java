package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.plugin.websearch.api.circlesearch.CircleSearchInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.xweb.WebView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class p1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc.b f172397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f172398e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r1 f172399f;

    public p1(r1 r1Var, zc.b bVar, JSONObject jSONObject) {
        this.f172399f = r1Var;
        this.f172397d = bVar;
        this.f172398e = jSONObject;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        JSONObject jSONObjectOptJSONObject;
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("nowUrl");
        String[] stringArray = bundle.getStringArray("urlList");
        zc.b bVar = this.f172397d;
        if (stringArray == null || stringArray.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiImagePreview", "fail, urls is null", null);
            bVar.c("invalid_url", null);
            return;
        }
        Intent intent = new Intent();
        String strA = com.tencent.xweb.d.g().a(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).u());
        if (!x8.K0(strA)) {
            intent.putExtra("cookie", strA);
        }
        JSONObject jSONObject = this.f172398e;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("currentInfo");
        this.f172399f.getClass();
        float f16 = js4.e.f();
        if (((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f172146p.isXWalkKernel()) {
            eg5.k kVar = XWalkEnvironment.f321767a;
            if (WebView.getCurrentModuleWebCoreType() == com.tencent.xweb.f1.WV_KIND_PINUS && XWalkEnvironment.o() && XWalkEnvironment.f(TXLiveConstants.PUSH_EVT_ROOM_USERLIST) ? XWalkEnvironment.f321774h : false) {
                f16 = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f172146p.getResources().getDisplayMetrics().density;
            }
        }
        if (f16 <= 0.0f) {
            f16 = is4.a.g(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d);
        }
        String strD = com.tencent.mm.plugin.webview.modeltools.x0.d(jSONObject.optString("thumbUrl"));
        if (com.tencent.mm.plugin.webview.modeltools.x0.a(strD)) {
            intent.putExtra("nowUrlPath", strD);
        }
        boolean z16 = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443453n.getBoolean("show_full_screen", false);
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("pos")) != null) {
            int height = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f172155t.getHeight();
            double d16 = f16;
            int iOptDouble = (int) (jSONObjectOptJSONObject.optDouble("width") * d16);
            int iOptDouble2 = (int) (jSONObjectOptJSONObject.optDouble("height") * d16);
            int i16 = height;
            int iOptDouble3 = (int) (jSONObjectOptJSONObject.optDouble("x") * d16);
            double dOptDouble = jSONObjectOptJSONObject.optDouble("y") * d16;
            if (z16) {
                i16 = 0;
            }
            intent.putExtra("img_gallery_width", iOptDouble).putExtra("img_gallery_height", iOptDouble2).putExtra("img_gallery_left", iOptDouble3).putExtra("img_gallery_top", (int) (i16 + dOptDouble));
            bVar = bVar;
            int iK = is4.a.k(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d);
            if (iOptDouble > 0 && iOptDouble2 > 0 && iOptDouble2 < iK) {
                intent.putExtra("shouldRunDragAnimation", true);
            }
        }
        intent.putExtra("forBidForward", bVar.f443392b.f380908c.optInt("forbidForward", 0) == 1);
        if (jSONObject.has("searchInfos")) {
            try {
                JSONArray jSONArray = new JSONArray(jSONObject.optString("searchInfos"));
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i17);
                    arrayList.add(jSONObjectOptJSONObject3 != null ? CircleSearchInfo.f171451s.a(jSONObjectOptJSONObject3) : null);
                }
                intent.putParcelableArrayListExtra("searchInfos", arrayList);
            } catch (JSONException unused) {
            }
        }
        intent.putExtra("nowUrl", string);
        intent.putExtra("urlList", stringArray);
        intent.putExtra("type", -255);
        intent.putExtra("isFromWebView", true);
        intent.putExtra("currentPos", jSONObject.optInt("currentPos", -1));
        oq4.l.j(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d, "subapp", ".ui.gallery.GestureGalleryUI", intent, null);
        bVar.a();
    }
}

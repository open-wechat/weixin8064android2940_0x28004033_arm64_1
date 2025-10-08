package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vl2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/t6;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenFinderSearchView$OpenFinderSearchViewTaskData;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class t6 implements com.tencent.mm.ipcinvoker.j {
    public final List a(JSONArray jSONArray, int i16) throws JSONException {
        ArrayList arrayList = new ArrayList();
        try {
            int length = jSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                vl2 vl2Var = new vl2();
                JSONObject jSONObject = jSONArray.getJSONObject(i17);
                vl2Var.set(0, jSONObject.optString("hotword_text", ""));
                vl2Var.set(1, Integer.valueOf(jSONObject.optInt("action_type", 0)));
                vl2Var.set(2, jSONObject.optString("link", ""));
                vl2Var.set(3, jSONObject.optString("appid", ""));
                vl2Var.set(4, com.tencent.mm.protobuf.g.b(Base64.decode(jSONObject.optString("session_buffer", ""), 0)));
                vl2Var.set(5, jSONObject.optString("reason_wording", ""));
                if (i17 == i16) {
                    vl2Var.getString(0);
                }
                arrayList.add(vl2Var);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderSearchView", e16, "optHotWords", new Object[0]);
        }
        return arrayList;
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiOpenFinderSearchView$OpenFinderSearchViewTaskData jsApiOpenFinderSearchView$OpenFinderSearchViewTaskData = (JsApiOpenFinderSearchView$OpenFinderSearchViewTaskData) obj;
        boolean z16 = false;
        try {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            WeakReference weakReference = com.tencent.mm.plugin.finder.assist.w1.f97149d;
            Context context = weakReference != null ? (Activity) weakReference.get() : null;
            if (context == null) {
                Set set = ((wa0.f0) ((h94.z) bv4.n0.c(h94.z.class))).f390051d;
                kotlin.jvm.internal.o.d(set);
                context = (Activity) ph5.n0.h0(set);
                if (context == null) {
                    context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                }
            }
            Context context2 = context;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderSearchView", "OpenFinderSearchViewTask context:" + context2, null);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(jsApiOpenFinderSearchView$OpenFinderSearchViewTaskData != null ? jsApiOpenFinderSearchView$OpenFinderSearchViewTaskData.f175833d : null)) {
                JSONObject jSONObject = new JSONObject(jsApiOpenFinderSearchView$OpenFinderSearchViewTaskData != null ? jsApiOpenFinderSearchView$OpenFinderSearchViewTaskData.f175833d : null);
                int iOptInt = jSONObject.optInt("selectIndex");
                int iOptInt2 = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                String strOptString = jSONObject.optString("reportInfo");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("allSearchWord");
                if (jSONArrayOptJSONArray != null) {
                    List listA = a(jSONArrayOptJSONArray, iOptInt);
                    vl2 vl2Var = (vl2) (((((ArrayList) listA).isEmpty() ^ true) && ((ArrayList) listA).size() > iOptInt ? listA : null) != null ? ((ArrayList) listA).get(iOptInt) : null);
                    if (vl2Var != null) {
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        b32.a1 a1Var = b32.a1.f11528a;
                        kotlin.jvm.internal.o.d(context2);
                        kotlin.jvm.internal.o.d(strOptString);
                        a1Var.m(context2, vl2Var, iOptInt, listA, iOptInt2, strOptString);
                        z16 = true;
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderSearchView", e16, "OpenFinderPostViewTask exception", new Object[0]);
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(z16));
        }
    }
}

package fp2;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.oa;
import wq4.vl2;

@cv4.b
/* loaded from: classes2.dex */
public final class i extends w implements oa {
    public boolean aa(Context context, JSONObject json) throws JSONException {
        int i16;
        String string;
        String string2;
        o.g(context, "context");
        o.g(json, "json");
        try {
            i16 = json.has("selectIndex") ? json.getInt("selectIndex") : -1;
        } catch (Exception e16) {
            m2.m("safeGetInt", "", e16);
            i16 = -1;
        }
        try {
            string = json.has(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) ? json.getString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : null;
        } catch (Exception e17) {
            m2.m("safeGetString", "", e17);
            string = null;
        }
        try {
            string2 = json.has("reportInfo") ? json.getString("reportInfo") : null;
        } catch (Exception e18) {
            m2.m("safeGetString", "", e18);
            string2 = null;
        }
        if (i16 == -1) {
            m2.e("Finder.WebSearchService", "[enterFinderSearch] selectIndex is error!", null);
            return false;
        }
        h0 h0Var = new h0();
        LinkedList linkedList = new LinkedList();
        try {
        } catch (Exception e19) {
            m2.m("safeGetInt", "", e19);
        }
        JSONArray jSONArray = json.has("allSearchWord") ? json.getJSONArray("allSearchWord") : null;
        if (jSONArray != null) {
            je.e.b(jSONArray, new e(linkedList, new f0(), i16, h0Var));
        }
        StringBuilder sb6 = new StringBuilder("[enterFinderSearch] selectIndex=");
        sb6.append(i16);
        sb6.append(" searchWord=");
        vl2 vl2Var = (vl2) h0Var.f292782d;
        sb6.append(vl2Var != null ? vl2Var.getString(0) : null);
        sb6.append(" hotWordList=");
        sb6.append(linkedList.size());
        sb6.append(" scene=");
        sb6.append(string);
        sb6.append(" reportInfo=");
        sb6.append(string2);
        m2.j("Finder.WebSearchService", sb6.toString(), null);
        vl2 vl2Var2 = (vl2) h0Var.f292782d;
        if (vl2Var2 == null) {
            return false;
        }
        Intent intent = new Intent();
        fz.e(jz.f126821y1, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        String string3 = vl2Var2.getString(0);
        intent.putExtra("key_search_query", string3 != null ? string3 : "");
        intent.putExtra("key_search_is_from_wx_global_search", true);
        ((j0) n0.c(j0.class)).Jb(context, null, intent);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean da(android.content.Context r21, org.json.JSONObject r22) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fp2.i.da(android.content.Context, org.json.JSONObject):boolean");
    }
}

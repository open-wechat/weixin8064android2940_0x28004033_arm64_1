package nj4;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.luggage.jsapi.q5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import ds2.a0;
import ds2.b0;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import qo4.w1;

/* loaded from: classes.dex */
public abstract class u {
    public static final void a(Context context, i1 bottomSheet, o forwardClick) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(forwardClick, "forwardClick");
        ((com.tencent.mm.pluginsdk.forward.m) ((w1) n0.c(w1.class))).getClass();
        new com.tencent.mm.pluginsdk.forward.m().ga(context, bottomSheet, 4, null, new q(forwardClick));
    }

    public static final boolean b(Context context, String sourceUserName, String clickUrl, JSONObject data, q5 callback, p pVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(sourceUserName, "sourceUserName");
        kotlin.jvm.internal.o.g(clickUrl, "clickUrl");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (x8.K0(sourceUserName)) {
            callback.a("fail", null);
            return false;
        }
        String strOptString = data.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString2 = data.optString("img_url");
        String strOptString3 = data.optString("appid");
        String string = context.getResources().getString(R.string.za);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        StringBuffer stringBuffer = new StringBuffer(string);
        stringBuffer.append(strOptString);
        kotlin.jvm.internal.o.f(stringBuffer.toString(), "toString(...)");
        t tVar = new t(strOptString2, context, strOptString3, sourceUserName, data, pVar, callback);
        r rVar = new r(clickUrl, context);
        ((b0) n0.c(b0.class)).getClass();
        HashMap map = new HashMap();
        String strOptString4 = data.optString("img_url");
        kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
        map.put("img_url", strOptString4);
        String strOptString5 = data.optString("desc");
        kotlin.jvm.internal.o.f(strOptString5, "optString(...)");
        map.put("desc", strOptString5);
        String strOptString6 = data.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        kotlin.jvm.internal.o.f(strOptString6, "optString(...)");
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, strOptString6);
        String strOptString7 = data.optString("shareUrl");
        kotlin.jvm.internal.o.f(strOptString7, "optString(...)");
        map.put("url", strOptString7);
        String strOptString8 = data.optString("src_username");
        kotlin.jvm.internal.o.f(strOptString8, "optString(...)");
        map.put("srcUserName", strOptString8);
        String strOptString9 = data.optString("src_displayname");
        kotlin.jvm.internal.o.f(strOptString9, "optString(...)");
        map.put("srcDisplayname", strOptString9);
        String strOptString10 = data.optString("appid");
        kotlin.jvm.internal.o.f(strOptString10, "optString(...)");
        map.put("appId", strOptString10);
        oz4.a aVar = new oz4.a();
        aVar.o(ds2.v.f215831a.d(map));
        ArrayList arrayList = new ArrayList();
        arrayList.add(sourceUserName);
        ds2.t tVar2 = new ds2.t();
        tVar2.f215825a = tVar;
        tVar2.f215827c = rVar;
        tVar2.f215829e.f215830a = 3;
        ((b45.b0) ((a0) n0.c(a0.class))).da(context, aVar, arrayList, tVar2);
        return true;
    }
}

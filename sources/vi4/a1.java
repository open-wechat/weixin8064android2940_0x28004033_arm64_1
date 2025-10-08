package vi4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.WebViewTransHelper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class a1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewTransHelper f382817d;

    /* renamed from: e */
    public final /* synthetic */ String f382818e;

    public a1(WebViewTransHelper webViewTransHelper, String str) {
        this.f382817d = webViewTransHelper;
        this.f382818e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebViewTransHelper webViewTransHelper = this.f382817d;
        if (webViewTransHelper.f171712e != null) {
            m0 m0VarC = webViewTransHelper.c();
            String str = m0VarC.f382862e;
            String content = this.f382818e;
            kotlin.jvm.internal.o.g(content, "content");
            ArrayList arrayList = new ArrayList();
            try {
                lf0.g gVar = new lf0.g(content);
                String strOptString = gVar.optString("randomID");
                o oVar = m0VarC.f382868n;
                if (!kotlin.jvm.internal.o.b(oVar != null ? ((f1) oVar).f382841a.f171719o : null, strOptString)) {
                    m2.e(str, "localRandomID != randomID", null);
                    return;
                }
                lf0.e eVar = new lf0.e(gVar.optString("data"));
                if (eVar.length() == 0) {
                    m2.s(str, "get nothing from webpage!", null);
                    return;
                }
                int length = eVar.length();
                for (int i16 = 0; i16 < length; i16++) {
                    String strOptString2 = eVar.getJSONObject(i16).optString(MimeTypes.BASE_TYPE_TEXT);
                    String str2 = "";
                    if (strOptString2 == null) {
                        strOptString2 = "";
                    }
                    String strOptString3 = eVar.getJSONObject(i16).optString("hashID");
                    if (strOptString3 == null) {
                        strOptString3 = "";
                    }
                    String strOptString4 = eVar.getJSONObject(i16).optString("isFirstScreen");
                    if (strOptString4 == null) {
                        strOptString4 = "";
                    }
                    String strOptString5 = eVar.getJSONObject(i16).optString("isTitle");
                    if (strOptString5 != null) {
                        str2 = strOptString5;
                    }
                    arrayList.add(ph5.c1.j(new oh5.l(MimeTypes.BASE_TYPE_TEXT, strOptString2), new oh5.l("hashID", strOptString3), new oh5.l("isFirstScreen", strOptString4), new oh5.l(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str2)));
                }
                ArrayList arrayList2 = new ArrayList();
                o oVar2 = m0VarC.f382868n;
                Map map = oVar2 != null ? ((f1) oVar2).f382841a.f171714g : null;
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Map map2 = (Map) it.next();
                    z zVar = new z();
                    zVar.f382929a = String.valueOf(map2.get("hashID"));
                    String strValueOf = String.valueOf(map2.get(MimeTypes.BASE_TYPE_TEXT));
                    zVar.f382930b = strValueOf;
                    if (map == null || !map.containsKey(strValueOf)) {
                        arrayList2.add(zVar);
                    } else {
                        String str3 = zVar.f382930b;
                        kotlin.jvm.internal.o.d(str3);
                        arrayList3.add(ph5.c1.j(new oh5.l("transText", map.get(str3)), new oh5.l("hashCode", zVar.f382929a)));
                    }
                }
                if (arrayList3.size() > 0) {
                    String string = new lf0.e(arrayList3).toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    m0VarC.e(string);
                }
                if (arrayList2.size() == 0) {
                    m2.j(str, "all nodes are in cache", null);
                    return;
                }
                m0VarC.f382869o.setValue(q0.f382893e);
                x xVar = m0VarC.f382864g;
                xVar.getClass();
                LinkedList linkedList = new LinkedList();
                if (arrayList2.size() == 0) {
                    m2.s("MicroMsg.WebTransCgiLogic", "slicePack parameters are wrong!", null);
                } else {
                    int size = arrayList2.size() / 20;
                    if (arrayList2.size() % 20 > 0) {
                        size++;
                    }
                    for (int i17 = 0; i17 < size; i17++) {
                        int i18 = i17 * 20;
                        int iMin = Math.min(20, arrayList2.size() - i18);
                        a0 a0Var = new a0();
                        List listSubList = arrayList2.subList(i18, iMin + i18);
                        kotlin.jvm.internal.o.f(listSubList, "subList(...)");
                        Iterator it5 = listSubList.iterator();
                        while (it5.hasNext()) {
                            a0Var.f382816a.add((z) it5.next());
                        }
                        linkedList.add(a0Var);
                    }
                }
                xVar.f382916g.addAll(linkedList);
                xVar.a();
            } catch (Exception e16) {
                m2.e(str, r65.d.a(e16), null);
            }
        }
    }
}

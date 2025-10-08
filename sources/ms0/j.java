package ms0;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.autogen.mmdata.rpt.MaasRecommendReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pf.p;
import pf.s;
import pf.w;
import ph5.c0;
import ph5.d0;
import ph5.n0;
import ph5.p0;
import wk5.i0;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: c */
    public static boolean f306495c;

    /* renamed from: l */
    public static h f306504l;

    /* renamed from: a */
    public static final j f306493a = new j();

    /* renamed from: b */
    public static MaasRecommendReportStruct f306494b = new MaasRecommendReportStruct();

    /* renamed from: d */
    public static final List f306496d = new ArrayList();

    /* renamed from: e */
    public static final TreeMap f306497e = new TreeMap();

    /* renamed from: f */
    public static List f306498f = p0.f327427d;

    /* renamed from: g */
    public static final List f306499g = new ArrayList();

    /* renamed from: h */
    public static final List f306500h = new ArrayList();

    /* renamed from: i */
    public static final List f306501i = new ArrayList();

    /* renamed from: j */
    public static final List f306502j = new ArrayList();

    /* renamed from: k */
    public static final Map f306503k = new LinkedHashMap();

    /* renamed from: m */
    public static final List f306505m = new ArrayList();

    public static final void e(JSONObject jSONObject, String str, Collection collection) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        jSONObject.put(str, jSONArray);
    }

    public final void a(String templateId, String musicId) {
        o.g(templateId, "templateId");
        o.g(musicId, "musicId");
        List list = f306501i;
        i iVar = (i) n0.i0(list);
        if (iVar != null) {
            if (!o.b(iVar.f306491a, templateId)) {
                iVar = null;
            }
            if (iVar != null) {
                List list2 = iVar.f306492b;
                if (list2.contains(musicId)) {
                    return;
                }
                list2.add(musicId);
                return;
            }
        }
        ((ArrayList) list).add(new i(templateId, c0.k(musicId)));
    }

    public final void b(String templateId, String str) {
        g gVar;
        o.g(templateId, "templateId");
        if (str == null) {
            return;
        }
        List list = f306502j;
        List list2 = (List) n0.i0(list);
        if (list2 != null && (gVar = (g) n0.i0(list2)) != null) {
            if (!o.b(gVar.f306482a, templateId)) {
                gVar = null;
            }
            if (gVar != null) {
                List list3 = (List) n0.i0(list);
                if ((list3 != null ? Boolean.valueOf(list3.add(new g(templateId, str, null, null, null, 28, null))) : null) != null) {
                    return;
                }
            }
        }
        ((ArrayList) list).add(c0.k(new g(templateId, str, null, null, null, 28, null)));
    }

    public final void c(int i16) {
        if (!f306495c) {
            m2.j("MicroMsg.Maas.MaasReport25621", "has not started", null);
            return;
        }
        m2.j("MicroMsg.Maas.MaasReport25621", "report", null);
        f306495c = false;
        MaasRecommendReportStruct maasRecommendReportStruct = f306494b;
        maasRecommendReportStruct.f56127n = maasRecommendReportStruct.b("editres", i16 != 1 ? i16 != 2 ? i16 != 3 ? Platform.UNKNOWN : "exit" : "editmore" : "save", true);
        ArrayList arrayList = (ArrayList) f306499g;
        boolean z16 = !arrayList.isEmpty();
        List list = f306500h;
        if (z16) {
            ArrayList arrayList2 = new ArrayList(d0.q(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tid", str);
                jSONObject.put("src", 4);
                arrayList2.add(jSONObject);
            }
            arrayList.addAll(arrayList2);
            JSONArray jSONArray = new JSONArray();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                jSONArray.put((JSONObject) it5.next());
            }
            String string = jSONArray.toString();
            o.f(string, "toString(...)");
            maasRecommendReportStruct.f56122i = maasRecommendReportStruct.b("recids", i0.r(string, ",", ";", false), true);
        }
        j jVar = f306493a;
        List list2 = f306496d;
        maasRecommendReportStruct.f56123j = maasRecommendReportStruct.b("exposeids", jVar.f(list2), true);
        TreeMap treeMap = f306497e;
        Collection collectionValues = treeMap.values();
        o.f(collectionValues, "<get-values>(...)");
        maasRecommendReportStruct.B = maasRecommendReportStruct.b("double_exposeids", jVar.f(collectionValues), true);
        maasRecommendReportStruct.A = maasRecommendReportStruct.b("maasSessionKey", a.f306465a, true);
        maasRecommendReportStruct.k();
        f306498f = p0.f327427d;
        ((ArrayList) list2).clear();
        treeMap.clear();
        ((ArrayList) f306501i).clear();
        arrayList.clear();
        ((ArrayList) list).clear();
        ((ArrayList) f306505m).clear();
        ((ArrayList) f306502j).clear();
        ((LinkedHashMap) f306503k).clear();
    }

    public final String d(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            w wVar = (w) obj;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", wVar.getPreviewTemplateId());
            Object obj2 = (String) ((LinkedHashMap) f306503k).get(wVar.getPreviewTemplateId());
            if (obj2 == null) {
                obj2 = "";
            }
            jSONObject.put("mrid", obj2);
            i iVar = (i) n0.Y(f306501i, i16);
            if (iVar != null) {
                i iVar2 = o.b(iVar.f306491a, wVar.getPreviewTemplateId()) ? iVar : null;
                if (iVar2 != null) {
                    e(jSONObject, "esids", iVar2.f306492b);
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            List list2 = (List) n0.Y(f306502j, i16);
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    g gVar = (g) obj3;
                    if (o.b(gVar.f306482a, wVar.getPreviewTemplateId()) && !x8.K0(gVar.f306483b)) {
                        arrayList.add(obj3);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    g gVar2 = (g) it.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("query", gVar2.f306483b);
                    List list3 = gVar2.f306486e;
                    String str = (String) n0.i0(list3);
                    if (str == null) {
                        str = "";
                    }
                    jSONObject2.put("chsid", str);
                    e(jSONObject2, "sesids", gVar2.f306484c);
                    e(jSONObject2, "sesnames", gVar2.f306485d);
                    e(jSONObject2, "clksids", list3);
                    jSONArray2.put(jSONObject2);
                }
            }
            jSONObject.put("sacts", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            List<s> musicActionsList = wVar.getMusicActionsList();
            o.f(musicActionsList, "getMusicActionsList(...)");
            for (s sVar : musicActionsList) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(TPReportKeys.LiveExKeys.LIVE_EX_STREAM_ID, sVar.getPreviewMusicId());
                jSONObject3.put("videolen", sVar.getTimelineDurationMs());
                jSONObject3.put("staytime", sVar.getPreviewDurationMs());
                p previewMusicSourceType = sVar.getPreviewMusicSourceType();
                o.f(previewMusicSourceType, "getPreviewMusicSourceType(...)");
                int iOrdinal = previewMusicSourceType.ordinal();
                jSONObject3.put("song_source", iOrdinal != 0 ? (iOrdinal == 1 || iOrdinal != 3) ? 2 : 1 : 0);
                jSONObject3.put("song_name", sVar.getPreviewMusicSongName());
                jSONArray3.put(jSONObject3);
            }
            jSONObject.put("musicseq", jSONArray3);
            jSONArray.put(jSONObject);
            i16 = i17;
        }
        String string = jSONArray.toString();
        o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final String f(Collection collection) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        String string = jSONArray.toString();
        o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }
}

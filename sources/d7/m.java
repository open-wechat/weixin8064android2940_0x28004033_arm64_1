package d7;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* loaded from: classes15.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static int f208482a;

    /* renamed from: b, reason: collision with root package name */
    public static int f208483b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f208484c;

    public static String a(String str) {
        f7.a aVarE;
        ArrayList arrayList;
        try {
            aVarE = e(str);
        } catch (Exception unused) {
            aVarE = null;
        }
        if (aVarE == null || (arrayList = aVarE.f226163b) == null || arrayList.size() == 0) {
            return "";
        }
        g7.a aVar = new g7.a();
        aVar.f236435a = new g7.b();
        ArrayList arrayList2 = new ArrayList();
        aVar.f236436b = arrayList2;
        g7.c cVar = new g7.c();
        cVar.f236438b = aVarE.f226163b;
        cVar.f236437a = 0;
        arrayList2.add(cVar);
        return b(aVar);
    }

    public static String b(g7.a aVar) throws JSONException {
        try {
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object();
            JSONStringer jSONStringerKey = jSONStringer.key("Metadata").object().key("Created");
            aVar.f236435a.getClass();
            JSONStringer jSONStringerKey2 = jSONStringerKey.value("2021-01-01").key("Description");
            aVar.f236435a.getClass();
            JSONStringer jSONStringerKey3 = jSONStringerKey2.value("game haptic").key("Version");
            aVar.f236435a.getClass();
            jSONStringerKey3.value(2).endObject();
            jSONStringer.key("PatternList").array();
            Iterator it = aVar.f236436b.iterator();
            while (it.hasNext()) {
                g7.c cVar = (g7.c) it.next();
                jSONStringer.object().key("AbsoluteTime").value(cVar.f236437a).key("Pattern").array();
                Iterator it5 = cVar.f236438b.iterator();
                while (it5.hasNext()) {
                    e7.e eVar = (e7.e) it5.next();
                    jSONStringer.object();
                    jSONStringer.key("Event").object().key("Index").value(eVar.f219476a.f219471d).key("RelativeTime").value(eVar.f219476a.f219469b).key("Type").value(eVar.f219476a.f219468a);
                    if ("continuous".equals(eVar.f219476a.f219468a)) {
                        jSONStringer.key("Duration").value(eVar.f219476a.f219470c);
                    }
                    jSONStringer.key("Parameters").object().key("Frequency").value(eVar.f219476a.f219472e.f219474b).key("Intensity").value(eVar.f219476a.f219472e.f219473a);
                    if ("continuous".equals(eVar.f219476a.f219468a)) {
                        jSONStringer.key("Curve").array();
                        Iterator it6 = eVar.f219476a.f219472e.f219475c.iterator();
                        while (it6.hasNext()) {
                            jSONStringer.object().key("Frequency").value(r6.f219467c).key("Intensity").value(((e7.a) it6.next()).f219466b).key("Time").value(r6.f219465a).endObject();
                        }
                        jSONStringer.endArray();
                    }
                    jSONStringer.endObject().endObject().endObject();
                }
                jSONStringer.endArray().endObject();
            }
            jSONStringer.endArray().endObject();
            return jSONStringer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String c(String str, int i16) {
        f7.a aVarE;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i17;
        int i18 = i(str);
        int iIndexOf = -1;
        g7.a aVarF = null;
        String string = null;
        if (i18 != 1) {
            if (i18 != 2) {
                return "";
            }
            try {
                aVarF = f(str);
            } catch (Exception unused) {
            }
            if (aVarF == null || (arrayList2 = aVarF.f236436b) == null || arrayList2.size() == 0) {
                return "";
            }
            Iterator it = aVarF.f236436b.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                }
                g7.c cVar = (g7.c) it.next();
                ArrayList arrayList3 = cVar.f236438b;
                if (arrayList3 != null) {
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        e7.e eVar = (e7.e) it5.next();
                        e7.b bVar = eVar.f219476a;
                        if (bVar != null && bVar.f219469b + cVar.f236437a >= i16) {
                            int iIndexOf2 = cVar.f236438b.indexOf(eVar);
                            iIndexOf = aVarF.f236436b.indexOf(cVar);
                            i17 = iIndexOf2;
                            break loop0;
                        }
                    }
                }
            }
            if (iIndexOf < 0 || i17 < 0) {
                return "";
            }
            aVarF.f236436b.subList(0, iIndexOf).clear();
            ((g7.c) aVarF.f236436b.get(0)).f236438b.subList(0, i17).clear();
            Iterator it6 = aVarF.f236436b.iterator();
            while (it6.hasNext()) {
                g7.c cVar2 = (g7.c) it6.next();
                ArrayList arrayList4 = cVar2.f236438b;
                if (arrayList4 != null) {
                    int i19 = cVar2.f236437a;
                    if (i19 < i16) {
                        Iterator it7 = arrayList4.iterator();
                        while (it7.hasNext()) {
                            e7.b bVar2 = ((e7.e) it7.next()).f219476a;
                            if (bVar2 != null) {
                                bVar2.f219469b = (bVar2.f219469b + cVar2.f236437a) - i16;
                            }
                        }
                        cVar2.f236437a = 0;
                    } else {
                        cVar2.f236437a = i19 - i16;
                    }
                }
            }
            return b(aVarF);
        }
        try {
            aVarE = e(str);
        } catch (Exception unused2) {
            aVarE = null;
        }
        if (aVarE == null || (arrayList = aVarE.f226163b) == null || arrayList.size() == 0) {
            return "";
        }
        Iterator it8 = aVarE.f226163b.iterator();
        while (true) {
            if (!it8.hasNext()) {
                break;
            }
            e7.e eVar2 = (e7.e) it8.next();
            e7.b bVar3 = eVar2.f219476a;
            if (bVar3 != null && bVar3.f219469b >= i16) {
                iIndexOf = aVarE.f226163b.indexOf(eVar2);
                break;
            }
        }
        if (iIndexOf < 0) {
            return "";
        }
        aVarE.f226163b.subList(0, iIndexOf).clear();
        Iterator it9 = aVarE.f226163b.iterator();
        while (it9.hasNext()) {
            e7.b bVar4 = ((e7.e) it9.next()).f219476a;
            if (bVar4 != null) {
                bVar4.f219469b -= i16;
            }
        }
        try {
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object();
            JSONStringer jSONStringerKey = jSONStringer.key("Metadata").object().key("Created");
            aVarE.f226162a.getClass();
            JSONStringer jSONStringerKey2 = jSONStringerKey.value("2021-01-01").key("Description");
            aVarE.f226162a.getClass();
            JSONStringer jSONStringerKey3 = jSONStringerKey2.value("game haptic").key("Version");
            aVarE.f226162a.getClass();
            jSONStringerKey3.value(1).endObject();
            jSONStringer.key("Pattern").array();
            Iterator it10 = aVarE.f226163b.iterator();
            while (it10.hasNext()) {
                e7.e eVar3 = (e7.e) it10.next();
                jSONStringer.object();
                jSONStringer.key("Event").object().key("Type").value(eVar3.f219476a.f219468a).key("RelativeTime").value(eVar3.f219476a.f219469b);
                if ("continuous".equals(eVar3.f219476a.f219468a)) {
                    jSONStringer.key("Duration").value(eVar3.f219476a.f219470c);
                }
                jSONStringer.key("Parameters").object().key("Frequency").value(eVar3.f219476a.f219472e.f219474b).key("Intensity").value(eVar3.f219476a.f219472e.f219473a);
                if ("continuous".equals(eVar3.f219476a.f219468a)) {
                    jSONStringer.key("Curve").array();
                    Iterator it11 = eVar3.f219476a.f219472e.f219475c.iterator();
                    while (it11.hasNext()) {
                        jSONStringer.object().key("Frequency").value(r5.f219467c).key("Intensity").value(((e7.a) it11.next()).f219466b).key("Time").value(r5.f219465a).endObject();
                    }
                    jSONStringer.endArray();
                }
                jSONStringer.endObject().endObject().endObject();
            }
            jSONStringer.endArray().endObject();
            string = jSONStringer.toString();
        } catch (Exception unused3) {
        }
        return string;
    }

    public static int d(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        e7.c cVarG = g(str);
        if (h7.a.a(cVarG)) {
            return cVarG.getDuration();
        }
        return 0;
    }

    public static f7.a e(String str) throws JSONException {
        if (1 != i(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            f7.a aVar = new f7.a();
            aVar.f226162a = new f7.b();
            aVar.f226163b = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray("Pattern");
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject2 = (JSONObject) jSONArray.get(i16);
                e7.e eVar = new e7.e();
                eVar.f219476a = new e7.b();
                JSONObject jSONObject3 = jSONObject2.getJSONObject("Event");
                eVar.f219476a.f219468a = jSONObject3.getString("Type");
                if ("continuous".equals(eVar.f219476a.f219468a)) {
                    eVar.f219476a.f219470c = jSONObject3.getInt("Duration");
                }
                eVar.f219476a.f219469b = jSONObject3.getInt("RelativeTime");
                JSONObject jSONObject4 = jSONObject3.getJSONObject("Parameters");
                e7.b bVar = eVar.f219476a;
                e7.d dVar = new e7.d();
                bVar.f219472e = dVar;
                dVar.f219474b = jSONObject4.getInt("Frequency");
                eVar.f219476a.f219472e.f219473a = jSONObject4.getInt("Intensity");
                eVar.f219476a.f219472e.f219475c = new ArrayList();
                if ("continuous".equals(eVar.f219476a.f219468a)) {
                    JSONArray jSONArray2 = jSONObject4.getJSONArray("Curve");
                    for (int i17 = 0; i17 < jSONArray2.length(); i17++) {
                        JSONObject jSONObject5 = (JSONObject) jSONArray2.get(i17);
                        e7.a aVar2 = new e7.a();
                        aVar2.f219467c = jSONObject5.getInt("Frequency");
                        aVar2.f219466b = jSONObject5.getDouble("Intensity");
                        aVar2.f219465a = jSONObject5.getInt("Time");
                        eVar.f219476a.f219472e.f219475c.add(aVar2);
                    }
                }
                aVar.f226163b.add(eVar);
            }
            return aVar;
        } catch (Exception unused) {
            return null;
        }
    }

    public static g7.a f(String str) {
        g7.a aVar = null;
        if (2 != i(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            g7.a aVar2 = new g7.a();
            aVar2.f236435a = new g7.b();
            aVar2.f236436b = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray("PatternList");
            int i16 = 0;
            while (i16 < jSONArray.length()) {
                JSONObject jSONObject2 = (JSONObject) jSONArray.get(i16);
                g7.c cVar = new g7.c();
                cVar.f236437a = jSONObject2.getInt("AbsoluteTime");
                cVar.f236438b = new ArrayList();
                JSONArray jSONArray2 = jSONObject2.getJSONArray("Pattern");
                for (int i17 = 0; i17 < jSONArray2.length(); i17++) {
                    JSONObject jSONObject3 = (JSONObject) jSONArray2.get(i17);
                    e7.e eVar = new e7.e();
                    eVar.f219476a = new e7.b();
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("Event");
                    eVar.f219476a.f219468a = jSONObject4.getString("Type");
                    if ("continuous".equals(eVar.f219476a.f219468a)) {
                        eVar.f219476a.f219470c = jSONObject4.getInt("Duration");
                    }
                    eVar.f219476a.f219469b = jSONObject4.getInt("RelativeTime");
                    eVar.f219476a.f219471d = jSONObject4.getInt("Index");
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("Parameters");
                    e7.b bVar = eVar.f219476a;
                    e7.d dVar = new e7.d();
                    bVar.f219472e = dVar;
                    dVar.f219474b = jSONObject5.getInt("Frequency");
                    eVar.f219476a.f219472e.f219473a = jSONObject5.getInt("Intensity");
                    eVar.f219476a.f219472e.f219475c = new ArrayList();
                    if ("continuous".equals(eVar.f219476a.f219468a)) {
                        JSONArray jSONArray3 = jSONObject5.getJSONArray("Curve");
                        for (int i18 = 0; i18 < jSONArray3.length(); i18++) {
                            JSONObject jSONObject6 = (JSONObject) jSONArray3.get(i18);
                            e7.a aVar3 = new e7.a();
                            aVar3.f219467c = jSONObject6.getInt("Frequency");
                            try {
                                aVar3.f219466b = jSONObject6.getDouble("Intensity");
                                aVar3.f219465a = jSONObject6.getInt("Time");
                                eVar.f219476a.f219472e.f219475c.add(aVar3);
                            } catch (Exception unused) {
                                return null;
                            }
                        }
                    }
                    cVar.f236438b.add(eVar);
                }
                aVar2.f236436b.add(cVar);
                i16++;
                aVar = null;
            }
            return aVar2;
        } catch (Exception unused2) {
            return aVar;
        }
    }

    public static e7.c g(String str) {
        int i16 = i(str);
        if (i16 == 1) {
            try {
                return e(str);
            } catch (Exception unused) {
                return null;
            }
        }
        if (i16 != 2) {
            return null;
        }
        try {
            return f(str);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static String h(File file) throws Throwable {
        if (file == null || !file.exists()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        sb6.append(line);
                    } catch (Exception unused) {
                        bufferedReader = bufferedReader2;
                        bufferedReader.close();
                        return sb6.toString();
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader = bufferedReader2;
                        try {
                            bufferedReader.close();
                        } catch (Exception unused2) {
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
            } catch (Exception unused3) {
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception unused4) {
        }
        return sb6.toString();
    }

    public static int i(String str) {
        try {
            return new JSONObject(str).getJSONObject("Metadata").getInt("Version");
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String j(String str) {
        g7.a aVarF;
        g7.a aVar;
        try {
            aVarF = f(str);
        } catch (Exception unused) {
            aVarF = null;
        }
        if (!h7.a.a(aVarF)) {
            return "";
        }
        Iterator it = aVarF.f236436b.iterator();
        while (it.hasNext()) {
            Iterator it5 = ((g7.c) it.next()).f236438b.iterator();
            while (it5.hasNext()) {
                e7.e eVar = (e7.e) it5.next();
                e7.d dVar = eVar.f219476a.f219472e;
                ArrayList arrayList = dVar.f219475c;
                if (arrayList == null || arrayList.size() == 0) {
                    aVar = aVarF;
                    arrayList = null;
                } else {
                    int size = arrayList.size();
                    if (size <= 0 || size > 4) {
                        e7.a aVar2 = new e7.a();
                        int i16 = size - 2;
                        int i17 = i16 / 2;
                        int i18 = 1;
                        while (i18 <= i17) {
                            aVar2.f219465a += ((e7.a) arrayList.get(i18)).f219465a;
                            aVar2.f219466b += ((e7.a) arrayList.get(i18)).f219466b;
                            aVar2.f219467c += ((e7.a) arrayList.get(i18)).f219467c;
                            i18++;
                            aVarF = aVarF;
                        }
                        aVar = aVarF;
                        aVar2.f219465a /= i17;
                        aVar2.f219466b = aVar2.f219466b / i17;
                        aVar2.f219466b = Math.round(r0 * 10.0d) / 10.0d;
                        aVar2.f219467c /= i17;
                        e7.a aVar3 = new e7.a();
                        for (int i19 = i17 + 1; i19 <= i16; i19++) {
                            aVar3.f219465a += ((e7.a) arrayList.get(i19)).f219465a;
                            aVar3.f219466b += ((e7.a) arrayList.get(i19)).f219466b;
                            aVar3.f219467c += ((e7.a) arrayList.get(i19)).f219467c;
                        }
                        int i26 = i16 - i17;
                        aVar3.f219465a /= i26;
                        aVar3.f219466b = aVar3.f219466b / i26;
                        aVar3.f219466b = Math.round(r10 * 10.0d) / 10.0d;
                        aVar3.f219467c /= i26;
                        arrayList.subList(1, size - 1).clear();
                        arrayList.add(1, aVar2);
                        arrayList.add(2, aVar3);
                    } else {
                        aVar = aVarF;
                    }
                }
                dVar.f219475c = arrayList;
                if (eVar.f219476a.f219468a.equals("transient")) {
                    e7.d dVar2 = eVar.f219476a.f219472e;
                    int i27 = dVar2.f219474b;
                    if (i27 < 0) {
                        dVar2.f219474b = 0;
                    } else if (i27 > 100) {
                        dVar2.f219474b = 100;
                    }
                }
                aVarF = aVar;
            }
        }
        return b(aVarF);
    }

    public static String k(String str) {
        int i16;
        if (2 != i(str)) {
            return null;
        }
        g7.a aVarF = f(str);
        if (!h7.a.a(aVarF)) {
            return null;
        }
        for (int i17 = 0; i17 <= 2; i17++) {
            Iterator it = aVarF.f236436b.iterator();
            while (it.hasNext()) {
                g7.c cVar = (g7.c) it.next();
                if (cVar.f236438b.size() > 1) {
                    int i18 = 0;
                    for (int i19 = 0; i19 < cVar.f236438b.size(); i19++) {
                        e7.b bVar = ((e7.e) cVar.f236438b.get(i19)).f219476a;
                        if (bVar != null && bVar.f219471d == i17) {
                            int i26 = bVar.f219469b;
                            int i27 = bVar.f219468a.equals("continuous") ? bVar.f219470c + i26 : i26 + 22;
                            if (i26 < i18) {
                                ((e7.e) cVar.f236438b.get(i19)).f219476a.f219469b = -1;
                            } else {
                                i18 = i27;
                            }
                        }
                    }
                    Iterator it5 = cVar.f236438b.iterator();
                    while (it5.hasNext()) {
                        if (((e7.e) it5.next()).f219476a.f219469b < 0) {
                            it5.remove();
                        }
                    }
                }
            }
        }
        for (int i28 = 1; i28 <= 2; i28++) {
            Iterator it6 = aVarF.f236436b.iterator();
            while (it6.hasNext()) {
                g7.c cVar2 = (g7.c) it6.next();
                if (cVar2.f236438b.size() > 1) {
                    int i29 = 0;
                    for (int i36 = 0; i36 < cVar2.f236438b.size(); i36++) {
                        e7.b bVar2 = ((e7.e) cVar2.f236438b.get(i36)).f219476a;
                        if (bVar2 != null && ((i16 = bVar2.f219471d) == i28 || i16 == 0)) {
                            int i37 = bVar2.f219469b;
                            int i38 = bVar2.f219468a.equals("continuous") ? bVar2.f219470c + i37 : i37 + 22;
                            if (i37 < i29) {
                                ((e7.e) cVar2.f236438b.get(i36)).f219476a.f219469b = -1;
                            } else {
                                i29 = i38;
                            }
                        }
                    }
                    Iterator it7 = cVar2.f236438b.iterator();
                    while (it7.hasNext()) {
                        if (((e7.e) it7.next()).f219476a.f219469b < 0) {
                            it7.remove();
                        }
                    }
                }
            }
        }
        return b(aVarF);
    }
}

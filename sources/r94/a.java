package r94;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import v94.t;
import wk5.i0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final List f343645a;

    public a(List list, int i16, i iVar) {
        list = (i16 & 1) != 0 ? new ArrayList() : list;
        o.g(list, "list");
        this.f343645a = list;
    }

    public final String a() throws JSONException {
        t tVar;
        String string;
        String string2;
        String string3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = this.f343645a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            tVar = t.f380477a;
            if (!zHasNext) {
                break;
            }
            b bVar = (b) it.next();
            Map mapB = bVar.b();
            String str = "";
            if (mapB != null) {
                String str2 = bVar.f343646a + "-num_red_dot";
                Object objA = tVar.a(mapB);
                if (objA == null || (string3 = objA.toString()) == null) {
                    string3 = "";
                }
                linkedHashMap.put(str2, string3);
            }
            Map mapA = bVar.a();
            if (mapA != null) {
                String str3 = bVar.f343646a + "-content_red_dot";
                Object objA2 = tVar.a(mapA);
                if (objA2 != null && (string2 = objA2.toString()) != null) {
                    str = string2;
                }
                linkedHashMap.put(str3, str);
            }
        }
        Object objA3 = tVar.a(linkedHashMap);
        if (objA3 == null || (string = objA3.toString()) == null) {
            return null;
        }
        return i0.r(string, ",", ";", false);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && o.b(this.f343645a, ((a) obj).f343645a);
    }

    public int hashCode() {
        return this.f343645a.hashCode();
    }

    public String toString() {
        return "AllTabRedDotInfo(list=" + this.f343645a + ')';
    }
}

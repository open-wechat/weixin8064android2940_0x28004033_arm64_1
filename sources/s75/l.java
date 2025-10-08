package s75;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.n0;

/* loaded from: classes11.dex */
public final class l {

    /* renamed from: a */
    public final String f353719a;

    /* renamed from: b */
    public long f353720b;

    /* renamed from: c */
    public final List f353721c;

    /* renamed from: d */
    public final oh5.g f353722d;

    public l(String actName) {
        o.g(actName, "actName");
        this.f353719a = actName;
        this.f353721c = new ArrayList();
        this.f353722d = oh5.h.a(new i(this));
    }

    public final f a() {
        Iterator it = new ArrayList(this.f353721c).iterator();
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (gVar != null) {
                i16++;
                long j19 = gVar.f353714b;
                j16 += j19;
                if (gVar.f353715c) {
                    i18++;
                    j18 += j19;
                } else {
                    i17++;
                    j17 += j19;
                }
            }
        }
        return new f(j16, j17, j18, i16, i17, i18, j17 / j16, i17 / i16);
    }

    public final String b() {
        return "act:" + this.f353719a + " startTime:" + this.f353720b + "ms \n" + a() + "\n sortInfo:" + c();
    }

    public final String c() {
        try {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (g gVar : new ArrayList(this.f353721c)) {
                if (gVar != null) {
                    HashMap map3 = gVar.f353715c ? map : map2;
                    Integer numValueOf = Integer.valueOf(gVar.f353713a);
                    Object hVar = map3.get(numValueOf);
                    if (hVar == null) {
                        hVar = new h(0L, 0, 3, null);
                        map3.put(numValueOf, hVar);
                    }
                    h hVar2 = (h) hVar;
                    hVar2.f353716a += gVar.f353714b;
                    hVar2.f353717b++;
                }
            }
            Set setEntrySet = map.entrySet();
            o.f(setEntrySet, "<get-entries>(...)");
            List<Map.Entry> listD0 = n0.D0(setEntrySet, new j());
            Set setEntrySet2 = map2.entrySet();
            o.f(setEntrySet2, "<get-entries>(...)");
            List<Map.Entry> listD02 = n0.D0(setEntrySet2, new k());
            StringBuilder sb6 = new StringBuilder("---- mainThread uniqueCnt:" + listD0.size() + '\n');
            for (Map.Entry entry : listD0) {
                Resources resources = a3.f181960a.getResources();
                Object key = entry.getKey();
                o.f(key, "<get-key>(...)");
                sb6.append(resources.getResourceEntryName(((Number) key).intValue()) + ' ' + entry.getValue() + '\n');
            }
            sb6.append("---- asyncThread uniqueCnt:" + listD02.size() + '\n');
            for (Map.Entry entry2 : listD02) {
                Resources resources2 = a3.f181960a.getResources();
                Object key2 = entry2.getKey();
                o.f(key2, "<get-key>(...)");
                sb6.append(resources2.getResourceEntryName(((Number) key2).intValue()) + ' ' + entry2.getValue() + '\n');
            }
            String string = sb6.toString();
            o.f(string, "toString(...)");
            return string;
        } catch (Throwable th6) {
            m2.n("InflateXMLInfo", th6, "getSortResult err", new Object[0]);
            return "";
        }
    }

    public String toString() {
        return "act:" + this.f353719a + " startTime:" + this.f353720b + "ms \n" + ((f) ((n) this.f353722d).getValue());
    }
}

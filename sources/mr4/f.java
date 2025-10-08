package mr4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ph5.n0;

/* loaded from: classes9.dex */
public final class f {

    /* renamed from: a */
    public static final f f306422a = new f();

    /* renamed from: b */
    public static final Map f306423b = new LinkedHashMap();

    /* renamed from: c */
    public static boolean f306424c;

    public final List a() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) f306423b).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            kr4.e eVar = (kr4.e) entry.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("tab_index", Integer.valueOf(iIntValue));
            linkedHashMap.put("bottom_red_dot_info", eVar.a());
            arrayList.add(linkedHashMap);
        }
        return arrayList;
    }

    public final void b(int i16, long j16, boolean z16) {
        if (f306424c) {
            f306424c = false;
            m2.j("MicroMsg.BottomRedDotLogic", "bottom redDot unExposure", null);
            for (Map.Entry entry : ((LinkedHashMap) f306423b).entrySet()) {
                ((Number) entry.getKey()).intValue();
                ((kr4.e) entry.getValue()).f(j16, null);
            }
        }
    }

    public final void c(boolean z16, int i16, int i17, String redDotText, int i18) {
        kotlin.jvm.internal.o.g(redDotText, "redDotText");
        long jCurrentTimeMillis = System.currentTimeMillis();
        e eVar = new e(jCurrentTimeMillis);
        eVar.f306419e = redDotText;
        eVar.f306420f = i18;
        eVar.f306421g = z16;
        Map map = f306423b;
        kr4.e eVar2 = (kr4.e) ((LinkedHashMap) map).get(Integer.valueOf(i16));
        if (!z16) {
            if (eVar2 != null) {
                eVar2.f(jCurrentTimeMillis, null);
                eVar2.f293777h = System.currentTimeMillis();
                m2.j("MicroMsg.BottomRedDotLogic", "report " + eVar2, null);
            }
            map.remove(Integer.valueOf(i16));
            return;
        }
        if (eVar2 == null) {
            ir4.e eVar3 = ir4.e.f272221a;
            StringBuilder sb6 = new StringBuilder();
            Set set = ir4.e.f272222b;
            sb6.append(i16 < set.size() ? (String) n0.R(set, i16) : null);
            sb6.append('_');
            sb6.append(i17);
            eVar2 = new kr4.e(sb6.toString());
            map.put(Integer.valueOf(i16), eVar2);
            if (f306424c) {
                eVar2.e(jCurrentTimeMillis, null);
            }
        }
        kr4.i iVar = (kr4.i) n0.i0(eVar2.b());
        if (iVar != null ? true ^ kotlin.jvm.internal.o.b(eVar, iVar) : true) {
            if (iVar != null) {
                iVar.f293807b = jCurrentTimeMillis;
                iVar.f293808c += jCurrentTimeMillis - iVar.f293809d;
                iVar.f293809d = 0L;
            }
            eVar2.b().add(eVar);
            m2.j("MicroMsg.BottomRedDotLogic", "new redDot info index = " + i16 + ' ' + eVar, null);
        }
    }
}

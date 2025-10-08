package nd4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import rg.k1;
import yg.c1;
import yg.o2;
import yg.x2;

/* loaded from: classes11.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Map.Entry f310487d;

    /* renamed from: e */
    public final /* synthetic */ c1 f310488e;

    /* renamed from: f */
    public final /* synthetic */ int f310489f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Map.Entry entry, c1 c1Var, int i16) {
        super(1);
        this.f310487d = entry;
        this.f310488e = c1Var;
        this.f310489f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        yg.f fVar;
        x2 x2Var;
        JSONObject subJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(subJson, "$this$subJson");
        Map.Entry entry = this.f310487d;
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        kotlin.jvm.internal.o.f(value, "<get-value>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) value) {
            if (kotlin.jvm.internal.o.b(((f4.d) obj2).f225778a, k1.class)) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        Object value2 = entry.getValue();
        kotlin.jvm.internal.o.f(value2, "<get-value>(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : (Iterable) value2) {
            if (kotlin.jvm.internal.o.b(((f4.d) obj3).f225778a, k1.class)) {
                arrayList2.add(obj3);
            }
        }
        Iterator it = arrayList2.iterator();
        long jLongValue = 0;
        while (true) {
            Long l16 = null;
            if (!it.hasNext()) {
                break;
            }
            o2 o2Var = (o2) ((f4.d) it.next()).f225779b;
            if (o2Var != null && (fVar = (yg.f) o2Var.f436476c) != null && (x2Var = fVar.f436367g) != null) {
                l16 = (Long) x2Var.f436542a;
            }
            jLongValue += l16 == null ? 0L : l16.longValue();
        }
        xg.b bVar = this.f310488e.f436320l;
        float fB = x.b(jLongValue, bVar != null ? bVar.f423250n : 0L);
        m2.j("MicroMsg.VoIPProfileReport", "runnable " + this.f310489f + ": " + str + '(' + size + ") = " + fB, null);
        subJson.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
        subJson.put("count", size);
        subJson.put("cpuLoad", Float.valueOf(fB));
        return oh5.f0.f319900a;
    }
}

package ml2;

import ac5.m;
import ac5.p;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final nl2.b f305790a = new nl2.b();

    /* renamed from: b, reason: collision with root package name */
    public final Map f305791b = new LinkedHashMap();

    public void a(m calculator, p uniqueTag, boolean z16) {
        List arrayList;
        o.g(calculator, "calculator");
        o.g(uniqueTag, "uniqueTag");
        ac5.a aVar = uniqueTag.f2450a;
        List list = (List) this.f305791b.remove(uniqueTag);
        if (!z16) {
            if (list == null || list.isEmpty()) {
                m2.e("TraceWorker", "#calculateAndReport data stream not exist. uniqueTag=" + uniqueTag, null);
                return;
            }
        }
        if (list == null) {
            try {
                arrayList = new ArrayList();
            } catch (Exception e16) {
                m2.e("TraceWorker", e16.toString(), null);
                return;
            }
        } else {
            arrayList = list;
        }
        JSONObject jSONObjectA = calculator.a(m0.b(arrayList), uniqueTag);
        int iOrdinal = aVar.ordinal();
        nl2.b bVar = this.f305790a;
        if (iOrdinal == 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("sample_size", Integer.valueOf(list != null ? list.size() : 0));
            bVar.a(uniqueTag, new nl2.a(2002, 0, jSONObjectA, linkedHashMap));
        } else if (iOrdinal == 2) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("sample_size", Integer.valueOf(list != null ? list.size() : 0));
            bVar.a(uniqueTag, new nl2.a(2003, 0, jSONObjectA, linkedHashMap2));
        } else {
            int iOrdinal2 = aVar.ordinal();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("sample_size", Integer.valueOf(list != null ? list.size() : 0));
            bVar.a(uniqueTag, new nl2.a(iOrdinal2, 0, jSONObjectA, linkedHashMap3));
        }
    }
}

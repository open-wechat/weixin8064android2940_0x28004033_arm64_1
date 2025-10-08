package l41;

import com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan.ScanResultCompat;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class b implements v {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f295641d;

    /* renamed from: a, reason: collision with root package name */
    public final String f295642a;

    /* renamed from: b, reason: collision with root package name */
    public Map f295643b;

    /* renamed from: c, reason: collision with root package name */
    public int f295644c;

    static {
        f295641d = m2.g() <= 1;
    }

    public b(String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f295642a = tag;
    }

    @Override // l41.v
    public void a(int i16, ScanResultCompat resultCompat) {
        kotlin.jvm.internal.o.g(resultCompat, "resultCompat");
        if (f295641d) {
            resultCompat.toString();
            return;
        }
        Map map = this.f295643b;
        if (map == null) {
            map = new HashMap();
            this.f295643b = map;
        }
        a aVar = new a(resultCompat);
        Integer num = (Integer) map.get(aVar);
        String str = this.f295642a;
        if (num != null) {
            m2.j(str, "onScanResult, id: " + num + ", result: " + aVar, null);
            return;
        }
        int i17 = this.f295644c;
        this.f295644c = i17 + 1;
        Integer numValueOf = Integer.valueOf(i17);
        map.put(aVar, numValueOf);
        StringBuilder sb6 = new StringBuilder("onScanResult, id: ");
        sb6.append(numValueOf);
        sb6.append(", result: ");
        String string = aVar.f295640a.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        m2.j(str, sb6.toString(), null);
    }
}

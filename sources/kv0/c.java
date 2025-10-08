package kv0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class c {

    /* renamed from: j, reason: collision with root package name */
    public static String f294186j = "";

    /* renamed from: k, reason: collision with root package name */
    public static String f294187k = "";

    /* renamed from: a, reason: collision with root package name */
    public final Map f294188a;

    /* renamed from: b, reason: collision with root package name */
    public final i8 f294189b;

    /* renamed from: d, reason: collision with root package name */
    public String f294191d;

    /* renamed from: e, reason: collision with root package name */
    public String f294192e;

    /* renamed from: f, reason: collision with root package name */
    public String f294193f;

    /* renamed from: c, reason: collision with root package name */
    public String f294190c = "";

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f294194g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f294195h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f294196i = new LinkedList();

    public c(Map map) {
        this.f294188a = map;
    }

    public boolean a() {
        Map map = this.f294188a;
        if (map == null || map.size() <= 0) {
            m2.e("MicroMsg.BaseNewXmlMsg", "values == null || values.size() == 0 ", null);
            return false;
        }
        if (map.containsKey(".sysmsg.$type")) {
            this.f294191d = (String) map.get(".sysmsg.$type");
        }
        String str = ".sysmsg." + this.f294191d + ".text";
        f294186j = str;
        if (map.containsKey(str)) {
            this.f294192e = (String) map.get(f294186j);
        }
        String str2 = ".sysmsg." + this.f294191d + ".link.scene";
        f294187k = str2;
        if (map.containsKey(str2)) {
            this.f294193f = (String) map.get(f294187k);
        }
        return b();
    }

    public abstract boolean b();

    public c(Map map, i8 i8Var) {
        this.f294188a = map;
        this.f294189b = i8Var;
    }
}

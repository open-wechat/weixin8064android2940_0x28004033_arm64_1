package l41;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class z {

    /* renamed from: a */
    public final int f295677a;

    /* renamed from: b */
    public final List f295678b;

    /* renamed from: c */
    public final LinkedHashMap f295679c;

    /* renamed from: d */
    public final Map f295680d;

    /* renamed from: e */
    public final int f295681e;

    /* renamed from: f */
    public final String f295682f;

    /* renamed from: g */
    public final byte[] f295683g;

    /* renamed from: h */
    public final LinkedHashMap f295684h;

    public z(List list, Map map, int i16, int i17, String str, byte[] bArr, LinkedHashMap linkedHashMap) {
        this.f295678b = list;
        this.f295679c = linkedHashMap;
        this.f295680d = map;
        this.f295682f = str;
        this.f295677a = i16;
        this.f295681e = i17;
        this.f295683g = bArr;
        this.f295684h = linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static l41.z a(byte[] r16) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l41.z.a(byte[]):l41.z");
    }

    public static int b(byte[] bArr, int i16, int i17, int i18, List list) {
        while (i17 > 0) {
            byte[] bArr2 = new byte[i18];
            System.arraycopy(bArr, i16, bArr2, 0, i18);
            list.add(n.a(bArr2));
            i17 -= i18;
            i16 += i18;
        }
        return i16;
    }

    public static String c(Map map) {
        if (map == null) {
            return "null";
        }
        if (map.isEmpty()) {
            return "{}";
        }
        StringBuilder sb6 = new StringBuilder("{");
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Object key = ((Map.Entry) it.next()).getKey();
            sb6.append(key);
            sb6.append("=");
            sb6.append(Arrays.toString((byte[]) map.get(key)));
            if (it.hasNext()) {
                sb6.append(", ");
            }
        }
        sb6.append('}');
        return sb6.toString();
    }

    public String toString() {
        return "ScanRecord [mAdvertiseFlags=" + this.f295677a + ", mServiceUuids=" + this.f295678b + ", mServiceData=" + c(this.f295680d) + ", mTxPowerLevel=" + this.f295681e + ", mDeviceName=" + this.f295682f + ", mManufacturerSpecificDataFixed=" + c(this.f295684h) + "]";
    }
}

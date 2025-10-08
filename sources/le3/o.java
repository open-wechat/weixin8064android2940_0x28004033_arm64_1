package le3;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.tencent.mm.app.z2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import rg0.j1;

/* loaded from: classes6.dex */
public final class o implements ke3.c {

    /* renamed from: d */
    public static final String f297999d = ke3.b.a("\u0098\u00bf\u00b4\u00a2\u00be\u009f\u00a0\u00ab\u00e3\u0088\u00aa\u00bc\u00aa\u00a2\u008f\u00a5\u00b1\u00a7\u008b\u00af\u00a6\u00ab\u00a0");

    /* renamed from: e */
    public static final String f298000e;

    /* renamed from: f */
    public static final String f298001f;

    /* renamed from: g */
    public static final String f298002g;

    /* renamed from: h */
    public static final String f298003h;

    /* renamed from: i */
    public static final String f298004i;

    /* renamed from: m */
    public static final String f298005m;

    /* renamed from: n */
    public static final String f298006n;

    /* renamed from: o */
    public static final String f298007o;

    /* renamed from: p */
    public static final Map f298008p;

    /* renamed from: q */
    public static final Map f298009q;

    /* renamed from: r */
    public static final q3 f298010r;

    /* renamed from: s */
    public static final String f298011s;

    static {
        String strA = ke3.b.a("\u00f9\u00b3\u00bc\u00b6\u00fd\u00a8\u00a4\u00af\u00a8\u00a6\u00a6\u00b9\u00bf\u00ad\u00a6\u00e8\u00a1\u00a5\u00b5\u00a1\u00ab");
        f298000e = strA;
        f298001f = strA + ke3.b.a("\u00ea\u00e1\u00b2\u00a6\u00b2\u00a6\u00a7\u00b7");
        f298002g = strA + ke3.b.a("\u00e5\u00e0\u00ab\u00a3\u00b3\u00b7\u00ae\u00b0\u00a8");
        f298003h = strA + ke3.b.a("\u00e6\u00ed\u00a4\u00aa\u00a9\u00a0\u0099\u00b5\u00a5\u00a6\u00a7\u00bb");
        f298004i = strA + ke3.b.a("\u00e5\u00e0\u00b5\u00b4\u00a8\u00a3\u00a4\u00b1\u00b0");
        f298005m = strA + ke3.b.a("\u00e7\u00ee\u00ad\u00ad\u00a9\u00a3\u0098\u00b0\u00a0\u00b6\u00ab");
        String strA2 = ke3.b.a("\u00b7\u00a8\u00a4\u00aa");
        f298006n = strA2;
        String strA3 = ke3.b.a("\u00a0\u00ac\u00ba");
        f298007o = strA3;
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        TreeMap treeMap = new TreeMap(comparator);
        f298008p = treeMap;
        TreeMap treeMap2 = new TreeMap(comparator);
        f298009q = treeMap2;
        f298010r = new q3(ke3.b.a("\u00a9\u00a7\u00a8\u00a6\u00a6\u00b9\u00bf\u00ad\u00a6\u00eb\u00a1\u00a5\u00b5\u00a1\u00ab"));
        f298011s = a3.f181960a.getPackageName();
        treeMap.put(strA2, new d());
        treeMap.put(strA3, new e());
        treeMap2.put(ke3.b.a("\u00a6\u00a4\u00b5\u00a2\u00ed\u00a0\u00b2\u00a8"), new f());
        treeMap2.put(ke3.b.a("\u00a9\u00a5\u00b6\u00a3\u00ea\u00af\u00a5\u00a7\u00bb"), new g());
        treeMap2.put(ke3.b.a("\u00a9\u00a5\u00b6\u00a3\u00ea\u00b6\u00a5\u00a7\u00bb"), new h());
        treeMap2.put(ke3.b.a("\u00a7\u00a7\u00b4\u00a5\u00ec\u00b1\u00ac"), new j());
        treeMap2.put(ke3.b.a("\u00ad\u00a0\u00b2\u00b0"), new k());
        treeMap2.put(ke3.b.a("\u00b4\u00ad\u00a0\u00b2\u00b0"), new l());
        treeMap2.put(ke3.b.a("\u00b5\u00be\u00b3\u00ec\u00b1\u00ac"), new m());
    }

    public o() {
        Context context = a3.f181960a;
        String str = n.f297994a;
        synchronized (n.class) {
            if (n.f297998e != null) {
                return;
            }
            n.f297998e = new n();
            IntentFilter intentFilter = new IntentFilter(n.f297995b);
            try {
                if (eo.h.a(33)) {
                    context.registerReceiver(n.f297998e, intentFilter, n.f297994a, null);
                } else {
                    context.registerReceiver(n.f297998e, intentFilter, n.f297994a, null, 4);
                }
            } catch (Throwable th6) {
                m2.n(f297999d, th6, "[-] Fail to register receiver.", new Object[0]);
                m2.b();
            }
        }
    }

    public static void a(r6 r6Var) {
        int iH;
        try {
            iH = j1.b().h();
        } catch (Throwable unused) {
            iH = 0;
        }
        z2.c(r6Var.o(), 12347, iH, null, null, null);
        m2.j(f297999d, "[+] Explained by src 1: %s", r6Var.o());
    }

    public static String e(String str, char c16, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int i16 = str.charAt(0) == c16 ? 1 : 0;
        while (z16 && i16 < str.length() && str.charAt(i16) == c16) {
            i16++;
        }
        return str.substring(i16);
    }

    @Override // ke3.c
    public String b() {
        return f298000e;
    }

    @Override // ke3.c
    public void c(Map map) {
        String str = (String) map.get(f298001f);
        boolean zK0 = x8.K0(str);
        String str2 = f297999d;
        if (zK0) {
            m2.e(str2, "[-] Target is null or empty!", null);
            return;
        }
        if (!((TreeMap) f298009q).containsKey(str)) {
            m2.e(str2, "[-] Target is absent.", null);
            return;
        }
        String str3 = (String) map.get(f298002g);
        String str4 = f298006n;
        if (str3 == null) {
            str3 = str4;
        }
        TreeMap treeMap = (TreeMap) f298008p;
        if (!treeMap.containsKey(str3)) {
            m2.e(str2, "[-] Explained by src 9: %s", str3);
            return;
        }
        boolean zBooleanValue = ((Boolean) ((p) treeMap.get(str3)).a(map)).booleanValue();
        String str5 = f298007o;
        if (!zBooleanValue) {
            if (!w4.y(a3.f181960a)) {
                str4 = str5;
            }
            m2.s(str2, "[!] Explained by src 10: %s, %s", str4, str3);
        } else {
            if (!w4.y(a3.f181960a)) {
                str4 = str5;
            }
            m2.j(str2, "[+] Explained by src 11: %s, %s, %s", str, str3, str4);
            f298010r.post(new c(this, str, map));
        }
    }

    @Override // ke3.c
    public void d() {
    }
}

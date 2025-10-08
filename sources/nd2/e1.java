package nd2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class e1 {

    /* renamed from: a */
    public static final e1 f310141a = new e1();

    /* renamed from: b */
    public static final h3[] f310142b;

    /* renamed from: c */
    public static final HashMap f310143c;

    /* renamed from: d */
    public static final HashMap f310144d;

    static {
        h3 h3Var = h3.f310166e;
        h3 h3Var2 = h3.f310170i;
        h3 h3Var3 = h3.f310171m;
        h3 h3Var4 = h3.f310172n;
        h3 h3Var5 = h3.f310173o;
        h3 h3Var6 = h3.f310169h;
        h3 h3Var7 = h3.f310174p;
        h3 h3Var8 = h3.f310175q;
        f310142b = new h3[]{h3Var, h3Var2, h3Var3, h3Var4, h3Var5, h3Var6, h3Var7, h3Var8};
        HashMap map = new HashMap();
        map.put(h3.f310165d, new z0("MMFinderLiveGift100001", "test123456789testestest_\u7231\u5fc3"));
        map.put(h3Var, new z0("findercoin_5_14508936543944575067", "test123456789testestest_\u638c\u58f0\u54cd\u8d77"));
        map.put(h3.f310167f, new z0("MMFinderLiveGift100002", "test123456789testestest_\u5e72\u676f"));
        map.put(h3.f310168g, new z0("MMFinderLiveGift100003", "test_\u64b8\u4e32"));
        map.put(h3Var6, new z0("MMFinderLiveGift100004", "test123456789testestest_\u5976\u8336"));
        map.put(h3Var2, new z0("findercoin_5_14292800838796838928", "test_\u4e07\u67ff\u5174\u9f99"));
        map.put(h3Var3, new z0("findercoin_5_14171197588311115892", "test_\u706b\u7bad"));
        map.put(h3Var4, new z0("MMFinderLiveGift100014_special", "test123456789testestest_\u6458\u661f\u661f"));
        map.put(h3Var5, new z0("findercoin_5_13747901361130440763", "test123456789testestest_\u6843\u82b1\u5c9b"));
        map.put(h3Var7, new z0("MMFinderLiveGift100015", "test_\u62b1\u62b1"));
        map.put(h3Var8, new z0("MMFinderLiveGift100016", "test123456789testestest_\u544a\u767d\u6c14\u7403"));
        map.put(h3.f310176r, new z0("findercoin_5_14239178507806247143", "test_\u73ab\u7470"));
        f310143c = map;
        f310144d = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            f310144d.put(entry.getKey(), new y0(entry));
        }
    }

    public final void a(List commandList, boolean z16) {
        kotlin.jvm.internal.o.g(commandList, "commandList");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftMockUtil", "executeBatchMockCommand: " + commandList, null);
        int i16 = 0;
        if (z16) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(commandList, 10));
            Iterator it = commandList.iterator();
            while (it.hasNext()) {
                arrayList.add(((b1) it.next()).a());
            }
            List listT0 = ph5.n0.T0(arrayList);
            b1 b1Var = (b1) commandList.get(0);
            b1Var.getClass();
            ah0.v.P("FinderLiveGiftMockUtil" + (hi5.e.f262034d.c() % 4), false, new c1(listT0), b1Var.f310119d, 2, null);
            return;
        }
        for (Object obj : commandList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            b1 b1Var2 = (b1) obj;
            b1Var2.getClass();
            ah0.v.P("FinderLiveGiftMockUtil" + (i16 % 4), false, new d1(b1Var2), b1Var2.f310119d, 2, null);
            i16 = i17;
        }
    }
}

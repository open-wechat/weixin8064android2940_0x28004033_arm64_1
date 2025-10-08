package qb2;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a */
    public static final d f334249a = new d();

    /* renamed from: b */
    public static final oh5.g f334250b;

    static {
        vi0.d0 d0Var = vi0.d0.f381965a;
        f334250b = oh5.h.a(c.f334211d);
    }

    public final String a(int i16, String str) {
        return "MMKV_BEAUTY_VALUE_" + rg0.j1.b().h() + '_' + i16 + '_' + str;
    }

    public final int b(int i16, String beautyId, int i17) {
        kotlin.jvm.internal.o.g(beautyId, "beautyId");
        return e().getInt(a(i16, beautyId), d(i16, beautyId, false));
    }

    public final int c() {
        com.tencent.mm.sdk.platformtools.r4 r4VarE = e();
        String str = "MMKV_KEY_SUIT_ID_" + rg0.j1.b().h();
        int i16 = xb5.a.f422265a;
        return r4VarE.getInt(str, -1000);
    }

    public final int d(int i16, String beautyId, boolean z16) {
        vi0.h hVarA;
        List list;
        Object next;
        kotlin.jvm.internal.o.g(beautyId, "beautyId");
        vi0.d0 d0Var = vi0.d0.f381965a;
        vi0.k kVar = vi0.d0.f381967c;
        if (kVar != null && (hVarA = kVar.a(i16)) != null && (list = hVarA.f381996g) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((vi0.i) next).f382003a, beautyId)) {
                    break;
                }
            }
            vi0.i iVar = (vi0.i) next;
            if (iVar != null) {
                return iVar.f382014l;
            }
        }
        return 0;
    }

    public final com.tencent.mm.sdk.platformtools.r4 e() {
        return (com.tencent.mm.sdk.platformtools.r4) ((oh5.n) f334250b).getValue();
    }

    public final void f(int i16, String beautyId, int i17) {
        kotlin.jvm.internal.o.g(beautyId, "beautyId");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BeautySuitDataManager", "#setBeauty suitId=" + i16 + " beautyId=" + beautyId + " beautyValue" + i17, null);
        int i18 = xb5.f.f422275a;
        if (i16 != -1) {
            int i19 = xb5.a.f422265a;
            if (i16 == -1000) {
                return;
            }
            e().putInt(a(i16, beautyId), i17);
        }
    }

    public final void g(int i16) {
        e().putInt("MMKV_KEY_SUIT_ID_" + rg0.j1.b().h(), i16);
    }
}

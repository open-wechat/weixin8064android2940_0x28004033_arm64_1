package qb2;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class ae {

    /* renamed from: a, reason: collision with root package name */
    public static final ae f334170a = new ae();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f334171b;

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f334172c;

    static {
        String strAa = ((wm4.v2) ((lc0.s) bv4.n0.c(lc0.s.class))).aa(lc0.u.f297412g, "FaceMakeUpLevel");
        f334171b = !(strAa == null || strAa.length() == 0) && com.tencent.mm.sdk.platformtools.x8.B1(strAa) == 1.0f;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MakeupSuitDataManager", "#init cfgValue=" + strAa, null);
        f334172c = oh5.h.a(zd.f335197d);
    }

    public final String a(String str, int i16) {
        return rg0.j1.b().h() + "_sub_value_" + str + '_' + i16;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String b(String str, int i16) {
        int iHashCode = str.hashCode();
        Object obj = str;
        switch (iHashCode) {
            case -1920761884:
                boolean zEquals = str.equals("zhongxing");
                obj = str;
                if (zEquals) {
                    obj = 6;
                    break;
                }
                break;
            case -1396486312:
                boolean zEquals2 = str.equals("baitao");
                obj = str;
                if (zEquals2) {
                    obj = 1;
                    break;
                }
                break;
            case -1033213898:
                boolean zEquals3 = str.equals("nvtuan");
                obj = str;
                if (zEquals3) {
                    obj = 4;
                    break;
                }
                break;
            case -925150414:
                boolean zEquals4 = str.equals("roubai");
                obj = str;
                if (zEquals4) {
                    obj = 5;
                    break;
                }
                break;
            case 99045446:
                boolean zEquals5 = str.equals("hanxi");
                obj = str;
                if (zEquals5) {
                    obj = 3;
                    break;
                }
                break;
            case 209369462:
                boolean zEquals6 = str.equals("qinglengzhuang");
                obj = str;
                if (zEquals6) {
                    obj = 8;
                    break;
                }
                break;
            case 333581327:
                boolean zEquals7 = str.equals("taizhuang");
                obj = str;
                if (zEquals7) {
                    obj = 9;
                    break;
                }
                break;
            case 757356314:
                boolean zEquals8 = str.equals("chulian");
                obj = str;
                if (zEquals8) {
                    obj = 2;
                    break;
                }
                break;
            case 1379043793:
                boolean zEquals9 = str.equals("original");
                obj = str;
                if (zEquals9) {
                    obj = 0;
                    break;
                }
                break;
            case 1655094857:
                boolean zEquals10 = str.equals("dianzhi");
                obj = str;
                if (zEquals10) {
                    obj = 7;
                    break;
                }
                break;
        }
        return rg0.j1.b().h() + '_' + obj.toString() + '_' + i16;
    }

    public final String c() {
        List list;
        String strD = d();
        StringBuilder sb6 = new StringBuilder();
        vi0.w0 w0VarB = vi0.i1.f382029a.b(strD);
        if (w0VarB != null && (list = w0VarB.f382110j) != null) {
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                vi0.x0 x0Var = (vi0.x0) obj;
                if (i16 != 0) {
                    sb6.append("#");
                }
                sb6.append(x0Var.f382112a);
                sb6.append(":");
                sb6.append(f334170a.h(strD, x0Var.f382117f));
                i16 = i17;
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String d() {
        if (!f334171b) {
            return "original";
        }
        String string = g().getString("MMKV_KEY_SUIT_ID_v2_" + rg0.j1.b().h(), "original");
        return string == null ? "original" : string;
    }

    public final int e(String suitId, int i16) {
        List list;
        Object next;
        kotlin.jvm.internal.o.g(suitId, "suitId");
        vi0.w0 w0VarB = vi0.i1.f382029a.b(suitId);
        if (w0VarB != null && (list = w0VarB.f382110j) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((vi0.x0) next).f382117f == i16) {
                    break;
                }
            }
            vi0.x0 x0Var = (vi0.x0) next;
            if (x0Var != null) {
                return x0Var.f382118g;
            }
        }
        return 70;
    }

    public final int f(String suitId, int i16) {
        kotlin.jvm.internal.o.g(suitId, "suitId");
        if (i16 == 1) {
            vi0.w0 w0VarB = vi0.i1.f382029a.b(suitId);
            if (w0VarB != null) {
                return w0VarB.f382108h;
            }
            return 70;
        }
        vi0.w0 w0VarB2 = vi0.i1.f382029a.b(suitId);
        if (w0VarB2 != null) {
            return w0VarB2.f382109i;
        }
        return 60;
    }

    public final com.tencent.mm.sdk.platformtools.r4 g() {
        return (com.tencent.mm.sdk.platformtools.r4) ((oh5.n) f334172c).getValue();
    }

    public final int h(String suitId, int i16) {
        kotlin.jvm.internal.o.g(suitId, "suitId");
        String strB = b(suitId, 1);
        vi0.w0 w0VarB = vi0.i1.f382029a.b(suitId);
        if (g().f(strB) && w0VarB != null) {
            int i17 = g().getInt(strB, f(suitId, 1));
            com.tencent.mm.sdk.platformtools.m2.j("MakeupSuitDataManager", "#upgradeFromOldMakeupToNewSubMakeup key=" + strB + " oldValue=" + i17, null);
            for (vi0.x0 x0Var : w0VarB.f382110j) {
                int i18 = (x0Var.f382118g * i17) / 100;
                int i19 = x0Var.f382117f;
                k(suitId, i19, i18);
                com.tencent.mm.sdk.platformtools.m2.j("MakeupSuitDataManager", "#upgradeFromOldMakeupToNewSubMakeup objectType=" + i19 + " oldValue:" + i17 + " * sub.defaultValue:" + x0Var.f382118g + " / 100 = " + i18, null);
            }
            g().remove(strB);
            com.tencent.mm.sdk.platformtools.m2.j("MakeupSuitDataManager", "#upgradeFromOldMakeupToNewSubMakeup done", null);
        }
        return g().getInt(a(suitId, i16), e(suitId, i16));
    }

    public final int i(String suitId, int i16) {
        kotlin.jvm.internal.o.g(suitId, "suitId");
        return g().getInt(b(suitId, i16), f(suitId, i16));
    }

    public final void j(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        g().putString("MMKV_KEY_SUIT_ID_v2_" + rg0.j1.b().h(), value);
    }

    public final void k(String suitId, int i16, int i17) {
        kotlin.jvm.internal.o.g(suitId, "suitId");
        com.tencent.mm.sdk.platformtools.m2.j("MakeupSuitDataManager", "#setSubValue suitId=" + suitId + " subType=" + i16 + " value" + i17, null);
        g().putInt(a(suitId, i16), i17);
    }

    public final void l(String suitId, int i16, int i17) {
        kotlin.jvm.internal.o.g(suitId, "suitId");
        com.tencent.mm.sdk.platformtools.m2.j("MakeupSuitDataManager", "#setValue suitId=" + suitId + " valueType=" + i16 + " value" + i17, null);
        g().putInt(b(suitId, i16), i17);
    }
}

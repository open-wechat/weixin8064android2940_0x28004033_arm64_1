package nw1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.List;
import kw1.i;
import wq4.ce0;
import wq4.de0;
import ym5.l;

/* loaded from: classes8.dex */
public class a implements f {

    /* renamed from: a */
    public final int f314861a;

    public a(int i16) {
        this.f314861a = i16;
    }

    @Override // nw1.f
    public void a(vw1.a aVar) {
        r4 r4VarF;
        List<vw1.a> arrayList;
        de0 de0Var;
        if (aVar == null || (r4VarF = f(this.f314861a)) == null) {
            return;
        }
        String strG = g(aVar.f387019r);
        if (l.e(strG)) {
            return;
        }
        i.a("EdgeComputingCacheStrategyMMKV", "[EdgeComputingCacheStrategyMMKV] save key : " + strG);
        byte[] bArrJ = r4VarF.j(strG);
        if (bArrJ == null || bArrJ.length <= 0) {
            arrayList = null;
        } else {
            de0 de0Var2 = new de0();
            try {
                de0Var2.parseFrom(bArrJ);
                arrayList = vw1.c.a(de0Var2);
            } catch (Exception e16) {
                m2.e("EdgeComputingCacheStrategyMMKV", "[EdgeComputingCacheStrategyMMKV] save parseFrom : " + strG + ", throw Exception : " + e16.getMessage(), null);
            }
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(aVar);
        if (arrayList.size() <= 0) {
            de0Var = null;
        } else {
            de0Var = new de0();
            for (vw1.a aVar2 : arrayList) {
                ce0 ce0Var = new ce0();
                ce0Var.f396348e = aVar2.f387020s;
                ce0Var.f396349f = aVar2.f387021t;
                ce0Var.f396347d = aVar2.f387019r;
                de0Var.f397300d.add(ce0Var);
            }
        }
        if (de0Var != null) {
            try {
                i.a("EdgeComputingCacheStrategyMMKV", "[EdgeComputingCacheStrategyMMKV] save encode : " + strG + ", mmkvEncode : " + r4VarF.D(strG, de0Var.toByteArray()));
            } catch (Exception e17) {
                m2.e("EdgeComputingCacheStrategyMMKV", "[EdgeComputingCacheStrategyMMKV] save encode throw Exception : " + e17.getMessage(), null);
            }
        }
    }

    @Override // nw1.f
    public void b(long j16) {
    }

    @Override // nw1.f
    public void c() {
    }

    @Override // nw1.f
    public void close() {
    }

    @Override // nw1.f
    public List d(String str) {
        r4 r4VarF;
        byte[] bArrJ;
        List listA;
        if (l.e(str) || (r4VarF = f(this.f314861a)) == null) {
            return null;
        }
        String strG = g(str);
        if (!l.e(strG) && (bArrJ = r4VarF.j(strG)) != null && bArrJ.length > 0) {
            de0 de0Var = new de0();
            try {
                de0Var.parseFrom(bArrJ);
                listA = vw1.c.a(de0Var);
            } catch (Exception e16) {
                m2.e("EdgeComputingCacheStrategyMMKV", "[EdgeComputingCacheStrategyMMKV] query parseFrom : " + strG + ", throw Exception : " + e16.getMessage(), null);
                listA = null;
            }
            if (listA != null) {
                return listA;
            }
        }
        return null;
    }

    @Override // nw1.f
    public long e() {
        List listA;
        r4 r4VarF = f(this.f314861a);
        long size = 0;
        if (r4VarF == null) {
            return 0L;
        }
        String[] strArrB = r4VarF.b();
        if (strArrB != null && strArrB.length > 0) {
            for (String str : strArrB) {
                byte[] bArrJ = r4VarF.j(str);
                if (bArrJ != null && bArrJ.length > 0) {
                    de0 de0Var = new de0();
                    try {
                        de0Var.parseFrom(bArrJ);
                        listA = vw1.c.a(de0Var);
                    } catch (Exception e16) {
                        m2.e("EdgeComputingCacheStrategyMMKV", "[EdgeComputingCacheStrategyMMKV] size parseFrom : " + str + ", throw Exception : " + e16.getMessage(), null);
                        listA = null;
                    }
                    if (listA != null) {
                        size += listA.size();
                    }
                }
            }
        }
        return size;
    }

    public final r4 f(int i16) {
        if (i16 == 2) {
            return r4.H("mmkv_name_edge_computing_instant_cache_" + qy1.d.g().m());
        }
        if (i16 != 1) {
            return null;
        }
        return r4.H("mmkv_name_edge_computing_cache_" + qy1.d.g().m());
    }

    public final String g(String str) {
        if (l.e(str)) {
            return null;
        }
        return "mmkv_key_data_cache_" + str;
    }

    @Override // nw1.f
    public void remove(String str) {
        r4 r4VarF;
        if (l.e(str) || (r4VarF = f(this.f314861a)) == null) {
            return;
        }
        String strG = g(str);
        if (l.e(strG)) {
            return;
        }
        r4VarF.R(strG);
        if (r4VarF.T() >= 3145728) {
            r4VarF.V();
        }
    }

    @Override // nw1.f
    public void reset() {
    }
}

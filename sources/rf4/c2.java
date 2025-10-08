package rf4;

import android.database.Cursor;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.BankcardScene;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import pb0.a3;

/* loaded from: classes4.dex */
public final class c2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c2 f344987d = new c2();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f344988e = new HashMap();

    public final z1 a(int i16, jf4.e0 e0Var, a2 a2Var, boolean z16) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (i16 == 8 || i16 == 12 || i16 == 26) {
            uf4.c cVarMa = ((a3) bv4.n0.c(a3.class)).ma();
            cVarMa.getClass();
            Cursor cursorA = cVarMa.f372637d.a("select * from WalletBankcardScene where scene=" + i16, null, 2);
            if (cursorA == null) {
                arrayList = null;
            } else {
                if (cursorA.moveToFirst()) {
                    arrayList = new ArrayList();
                    do {
                        BankcardScene bankcardScene = new BankcardScene();
                        bankcardScene.convertFrom(cursorA);
                        arrayList.add(bankcardScene);
                    } while (cursorA.moveToNext());
                } else {
                    arrayList = null;
                }
                cursorA.close();
            }
            if (arrayList == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(com.tencent.mm.plugin.wallet_core.utils.v0.a((BankcardScene) it.next()));
                }
            }
            kotlin.jvm.internal.o.d(arrayList2);
        } else {
            arrayList2 = ((a3) bv4.n0.c(a3.class)).Ma().a(true);
        }
        ArrayList arrayList3 = arrayList2;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        ah0.v.a0(arrayList3, new b2(h0Var, h0Var2));
        v1 v1VarR = ((a3) bv4.n0.c(a3.class)).Ma().r();
        Bankcard bankcard = (Bankcard) h0Var.f292782d;
        Bankcard bankcard2 = (Bankcard) h0Var2.f292782d;
        kotlin.jvm.internal.o.d(v1VarR);
        return new z1(arrayList3, bankcard, bankcard2, v1VarR, e0Var, a2Var, z16);
    }

    public final void b(y1 y1Var) {
        m2.j("MicroMsg.WcPayBindQueryDataFetcher", "do bind query: " + y1Var.f345187a, null);
        jf4.e0 e0Var = new jf4.e0(null, y1Var.f345187a);
        f344988e.put(e0Var, y1Var);
        rg0.j1.d().a(385, this);
        rg0.j1.d().g(e0Var);
    }

    public final void c(jf4.e0 e0Var, z1 z1Var) {
        di5.l lVar;
        int i16 = e0Var.f279675r;
        HashMap map = f344988e;
        Objects.toString(map.get(e0Var));
        y1 y1Var = (y1) map.get(e0Var);
        if (y1Var != null && (lVar = y1Var.f345190d) != null) {
            lVar.invoke(z1Var);
        }
        map.remove(e0Var);
    }

    public final void d(y1 request) {
        kotlin.jvm.internal.o.g(request, "request");
        HashMap map = f344988e;
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (kotlin.jvm.internal.o.b(entry.getValue(), request)) {
                map.remove(entry.getKey());
                m2.j("MicroMsg.WcPayBindQueryDataFetcher", "remove request " + request, null);
                break;
            }
        }
        if (map.isEmpty()) {
            rg0.j1.d().s(385, this);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof jf4.e0) {
            m2.j("MicroMsg.WcPayBindQueryDataFetcher", "on scene end: " + i16 + ", " + i17, null);
            if (i16 == 0 && i17 == 0) {
                jf4.e0 e0Var = (jf4.e0) n1Var;
                c(e0Var, a(e0Var.f279675r, e0Var, a2.f344978e, true));
            } else {
                jf4.e0 e0Var2 = (jf4.e0) n1Var;
                c(e0Var2, a(e0Var2.f279675r, e0Var2, a2.f344978e, false));
            }
        }
    }
}

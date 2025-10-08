package d43;

import android.database.Cursor;
import android.os.Looper;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import pb0.a3;
import rf4.d1;
import rg0.j1;

@cv4.b
/* loaded from: classes4.dex */
public class r extends w {

    /* renamed from: d */
    public final ConcurrentHashMap f208129d = new ConcurrentHashMap();

    /* renamed from: e */
    public final q3 f208130e = new q3(Looper.getMainLooper());

    /* renamed from: f */
    public boolean f208131f = false;

    public static r aa() {
        return (r) n0.c(r.class);
    }

    public ArrayList da(int i16) {
        return fa(i16).f344994x;
    }

    public final d1 fa(int i16) {
        ConcurrentHashMap concurrentHashMap = this.f208129d;
        if (!concurrentHashMap.contains(Integer.valueOf(i16))) {
            a3 a3Var = (a3) n0.c(a3.class);
            a3Var.getClass();
            if (!j1.a()) {
                throw new nt0.c();
            }
            uf4.f fVar = (uf4.f) a3Var.f326232p.a();
            fVar.getClass();
            String str = "select * from WalletFunciontList where wallet_region = " + i16;
            d1 d1Var = null;
            Cursor cursorA = fVar.f372645d.a(str, null, 2);
            m2.j("MicroMsg.WalletFunctionListStg", "getWalletFunciontListInfo " + str, null);
            if (cursorA != null) {
                if (cursorA.moveToNext()) {
                    d1Var = new d1();
                    d1Var.convertFrom(cursorA);
                }
                cursorA.close();
            }
            if (d1Var != null) {
                concurrentHashMap.put(Integer.valueOf(i16), d1Var);
            }
        }
        d1 d1Var2 = (d1) concurrentHashMap.get(Integer.valueOf(i16));
        return d1Var2 == null ? new d1() : d1Var2;
    }
}

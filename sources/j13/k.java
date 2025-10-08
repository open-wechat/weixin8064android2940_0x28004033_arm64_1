package j13;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import nt0.kc;
import pb0.a3;
import rf4.k1;
import rg0.j1;
import uf4.w;

/* loaded from: classes10.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f276045d;

    public k(m mVar) {
        this.f276045d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f276045d;
        mVar.getClass();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_WALLET_HB_RED_FLAG_CHECK_LONG_SYNC;
        if (kc.c() - ((Long) r2VarD.m(y2Var, 0L)).longValue() <= 43200000) {
            m2.j("MicroMsg.SubCoreLuckyMoney", "not time", null);
            return;
        }
        j1.u().d().x(y2Var, Long.valueOf(kc.c()));
        w wVarBa = ((a3) n0.c(a3.class)).Ba();
        wVarBa.getClass();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorK = wVarBa.f372708d.k("WalletLuckyMoney", new String[]{"*", "rowid"}, "hbType=? AND hbStatus!=? AND hbStatus!=?", new String[]{"3", "5", "4"}, null, null, null, 2);
            try {
                if (cursorK.moveToFirst()) {
                    do {
                        k1 k1Var = new k1();
                        k1Var.convertFrom(cursorK);
                        arrayList.add(k1Var);
                    } while (cursorK.moveToNext());
                    cursorK.close();
                } else {
                    cursorK.close();
                }
                cursorK.close();
            } finally {
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletLuckyMoneyStg", e16, "getActiveLuckyMoneyItem error: %s", e16.getMessage());
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k1 k1Var2 = (k1) it.next();
            int i16 = k1Var2.field_hbStatus;
            if (!hashSet.contains(k1Var2.field_sender)) {
                mVar.Ia(k1Var2.field_sender);
                hashSet.add(k1Var2.field_sender);
            }
        }
        Cursor all = ((a3) n0.c(a3.class)).Ba().getAll();
        if (all != null) {
            g0.INSTANCE.c(22303, Integer.valueOf(all.getCount()));
            m2.j("MicroMsg.SubCoreLuckyMoney", "get record count: %s", all);
        }
    }
}

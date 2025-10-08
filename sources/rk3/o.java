package rk3;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import nt0.kc;
import rg0.j1;

/* loaded from: classes10.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f346779d;

    public o(p pVar) {
        this.f346779d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVar = this.f346779d;
        pVar.getClass();
        if (kc.c() - ((Long) j1.u().d().m(y2.USERINFO_WALLET_REMITTANCE_RED_FLAG_CHECK_LONG_SYNC, 0L)).longValue() <= 43200000) {
            m2.j("MicroMsg.SubCoreRemittance", "not time", null);
            return;
        }
        yk3.d dVarMa = pVar.ma();
        dVarMa.getClass();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorK = dVarMa.f437495d.k("RemittanceRecord", yk3.d.f437493f, "receiveStatus=? or receiveStatus=?", new String[]{"1", "7"}, null, null, null, 2);
            try {
                if (cursorK.moveToFirst()) {
                    do {
                        yk3.c cVar = new yk3.c();
                        cVar.convertFrom(cursorK);
                        arrayList.add(cVar);
                    } while (cursorK.moveToNext());
                    cursorK.close();
                } else {
                    cursorK.close();
                }
                cursorK.close();
            } finally {
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.RemittanceSendRecordStorage", e16, "getRecordByTransferId error: %s", e16.getMessage());
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            yk3.c cVar2 = (yk3.c) it.next();
            int i16 = cVar2.field_receiveStatus;
            if (!hashSet.contains(cVar2.field_talker)) {
                pVar.Ba(cVar2.field_talker, null, cVar2);
                hashSet.add(cVar2.field_talker);
            }
        }
        j1.u().d().x(y2.USERINFO_WALLET_REMITTANCE_RED_FLAG_CHECK_LONG_SYNC, Long.valueOf(kc.c()));
    }
}

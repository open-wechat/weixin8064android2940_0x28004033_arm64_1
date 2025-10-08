package ng1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import nt0.n8;

/* loaded from: classes14.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f311053d;

    public b0(c0 c0Var) {
        this.f311053d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.RecoverPCServer", "readFromSdcard end", null);
        m2.b();
        a.h().k().f311129r = 7;
        c0 c0Var = this.f311053d;
        d0 d0Var = c0Var.f311059e;
        d0Var.f311071p = 0;
        s sVar = d0Var.f311070o;
        if (sVar != null) {
            sVar.H();
        } else {
            m2.j("MicroMsg.RecoverPCServer", "operatorCallback is null", null);
        }
        u.f();
        new og1.b(8).P();
        m2.j("MicroMsg.RecoverPCServer", "recover ok", null);
        n8.b().q().x(y2.USERINFO_BACKUP_OLD_RECORDS_BOOLEAN, Boolean.TRUE);
        a.h().j().f311096f++;
        a.h().k().f311128q = 7;
        c0Var.f311059e.c();
        pg1.d dVarF = pg1.k.g().f();
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = dVarF.f326985a.iterator();
        while (it.hasNext()) {
            pg1.c cVar = (pg1.c) it.next();
            int i16 = cVar.f326983a;
            Object obj = cVar.f326984b;
            if (i16 == 2 && obj != null && (obj instanceof String)) {
                stringBuffer.append(i16 + " : " + ((String) obj) + " ,");
            } else if (i16 == 1 && obj != null && (obj instanceof String)) {
                stringBuffer.append(i16 + " : " + ((String) obj) + " ,");
            }
        }
    }
}

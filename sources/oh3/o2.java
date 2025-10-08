package oh3;

import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.ba;
import dl.ca;
import java.util.Iterator;
import wq4.zk0;

/* loaded from: classes7.dex */
public class o2 implements Runnable {

    /* renamed from: d */
    public final mh3.b0 f319788d;

    /* renamed from: e */
    public final /* synthetic */ t2 f319789e;

    public o2(t2 t2Var, mh3.b0 b0Var) {
        this.f319789e = t2Var;
        this.f319788d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        t2 t2Var;
        mh3.b0 b0Var = this.f319788d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "dojob FavDataCopyRunnable, info id:%s", Long.valueOf(b0Var.field_msgId));
        Iterator it = b0Var.field_dataProto.f410838f.iterator();
        boolean z16 = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            t2Var = this.f319789e;
            if (!zHasNext) {
                break;
            }
            zk0 zk0Var = (zk0) it.next();
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 2;
            baVar.f212395f = zk0Var;
            favoriteOperationEvent.e();
            String str = zk0Var.T;
            ca caVar = favoriteOperationEvent.f51592h;
            if (!x8.K0(caVar.f212474c)) {
                String strT = g2.t(zk0Var, b0Var.field_toUser, b0Var.field_msgId, 1);
                if (!caVar.f212474c.equals(strT)) {
                    w6.d(caVar.f212474c, strT, true);
                    t2.a(t2Var, strT);
                }
            }
            if (!x8.K0(caVar.f212475d)) {
                String strH = g2.H(zk0Var, b0Var.field_toUser, b0Var.field_msgId, 1);
                if (!caVar.f212475d.equals(strH)) {
                    w6.d(caVar.f212475d, strH, true);
                    t2.a(t2Var, strH);
                }
            }
            if (zk0Var.I == 3) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgSendService", "match voice type, clear cdn info", null);
                zk0Var.d0("");
                zk0Var.e0("");
                zk0Var.f0("");
                zk0Var.g0("");
            }
            if (!x8.K0(zk0Var.f416107s) || !x8.K0(zk0Var.f416085h)) {
                z16 = true;
            }
        }
        if (z16) {
            rg0.j1.n().f345592b.g(new r0(b0Var));
            return;
        }
        this.f319789e.c(b0Var.field_toUser, b0Var.field_msgId, b0Var.field_localId, g2.g(b0Var.field_title, b0Var.field_desc, b0Var.field_dataProto));
        t2Var.f319835d = false;
        t2Var.f(null, false);
    }
}

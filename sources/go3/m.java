package go3;

import com.tencent.mm.autogen.events.AppMsgInsertEvent;
import com.tencent.mm.storage.i8;
import java.util.List;
import nt0.g9;

/* loaded from: classes7.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f254944d;

    public m(Object obj) {
        this.f254944d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f254944d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        List<String> listB0 = wk5.n0.b0((String) obj, new String[]{","}, false, 0, 6, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "notifyMessage localStr: %d, context size: %d", Integer.valueOf(((String) obj).length()), Integer.valueOf(listB0.size()));
        for (String str : listB0) {
            if (str.length() > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "insertOfflineScanMessage", null);
                i8 i8Var = new i8();
                i8Var.G1("notifymessage");
                i8Var.p1(0);
                i8Var.C1(3);
                i8Var.setType(721420337);
                i8Var.h1(g9.p());
                i8Var.g1(str);
                g9.x(i8Var);
                AppMsgInsertEvent appMsgInsertEvent = new AppMsgInsertEvent();
                appMsgInsertEvent.f51334g.f212356a = i8Var;
                appMsgInsertEvent.e();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "notifyOfflineScanMessage context is empty, ignore", null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineScanManager", "clearOfflineScanMessage", null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_OFFLINE_SCAN_LOCAL_STORAGE_STRING_SYNC, null);
    }
}

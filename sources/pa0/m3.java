package pa0;

import android.util.Base64;
import java.util.Iterator;
import vj.x8;
import wq4.a64;
import wq4.y54;

/* loaded from: classes9.dex */
public final class m3 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ n3 f326024a;

    /* renamed from: b */
    public final /* synthetic */ x8 f326025b;

    public m3(n3 n3Var, x8 x8Var) {
        this.f326024a = n3Var;
        this.f326025b = x8Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingListenSyncFeatureService", "doListenSync callback errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b, null);
        n3 n3Var = this.f326024a;
        n3Var.f326037i = false;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            kotlin.jvm.internal.o.f(resp, "resp");
            a64 a64Var = (a64) resp;
            StringBuilder sb6 = new StringBuilder("onSyncSuccess synGap: ");
            sb6.append(a64Var.f394491e);
            sb6.append(", syncId: ");
            y54 y54Var = a64Var.f394490d;
            sb6.append(y54Var != null ? y54Var.f414939d : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingListenSyncFeatureService", sb6.toString(), null);
            com.tencent.mm.protobuf.g gVar = a64Var.f394492f;
            if (gVar != null) {
                String strEncodeToString = Base64.encodeToString(gVar.g(), 2);
                n3Var.f326034f = strEncodeToString;
                y84.a.f432916a.j("ting_listen_sync_session_buffer", strEncodeToString);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingListenSyncFeatureService", "onSyncSuccess sessionBuffer: " + strEncodeToString, null);
            } else {
                n3Var.f326034f = "";
                y84.a.f432916a.j("ting_listen_sync_session_buffer", "");
            }
            y54 y54Var2 = a64Var.f394490d;
            if (y54Var2 != null) {
                n3Var.f326033e = y54Var2;
                y84.a.f432916a.h("ting_listen_sync_item", y54Var2.toByteArray());
            }
            y84.a aVar = y84.a.f432916a;
            y54 y54Var3 = a64Var.f394490d;
            String str = y54Var3 != null ? y54Var3.f414939d : null;
            aVar.j("key_ting_listen_sync_id", str != null ? str : "");
            int i16 = a64Var.f394491e;
            if (i16 >= 7200) {
                n3Var.f326036h = i16;
                aVar.i("key_ting_listen_sync_gap", i16);
            }
            x8 x8Var = this.f326025b;
            if (x8Var != null) {
                ((di1.j0) x8Var).a((a64) fVar.f66523d);
            }
        } else {
            x8 x8Var2 = this.f326025b;
            if (x8Var2 != null) {
                ((di1.j0) x8Var2).a(null);
            }
        }
        n3 n3Var2 = this.f326024a;
        a64 a64Var2 = (a64) fVar.f66523d;
        synchronized (n3Var2.f326032d) {
            Iterator it = n3Var2.f326032d.iterator();
            while (it.hasNext()) {
                ((di1.j0) ((x8) it.next())).a(a64Var2);
            }
        }
        return oh5.f0.f319900a;
    }
}

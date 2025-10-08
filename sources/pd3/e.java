package pd3;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f326649a;

    /* renamed from: b, reason: collision with root package name */
    public static c f326650b;

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f326651c;

    static {
        e eVar = new e();
        f326649a = eVar;
        f326651c = new ArrayList();
        eVar.b();
    }

    public final Bankcard a(boolean z16) {
        c cVar = f326650b;
        if (cVar == null) {
            o.o("sImpl");
            throw null;
        }
        Bankcard bankcardC = cVar.c(z16);
        StringBuilder sb6 = new StringBuilder("getPriorBankcard: ");
        sb6.append(bankcardC != null ? bankcardC.field_bankcardType : null);
        m2.j("MicroMsg.OfflinePriorBankcardLogic", sb6.toString(), null);
        return bankcardC;
    }

    public final void b() {
        c aVar;
        boolean z16 = l.f() == 2;
        m2.j("MicroMsg.OfflinePriorBankcardLogic", "isOnlineToken: " + z16, null);
        if (z16) {
            m2.j("MicroMsg.OfflinePriorBankcardLogic", "create online store", null);
            aVar = new b();
        } else {
            m2.j("MicroMsg.OfflinePriorBankcardLogic", "create legacy store", null);
            aVar = new a();
        }
        f326650b = aVar;
        c();
    }

    public final void c() {
        c cVar = f326650b;
        if (cVar != null) {
            cVar.reload();
        } else {
            o.o("sImpl");
            throw null;
        }
    }
}

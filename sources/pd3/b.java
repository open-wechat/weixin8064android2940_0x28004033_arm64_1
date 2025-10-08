package pd3;

import com.tencent.mm.plugin.offline.c0;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kotlin.jvm.internal.o;
import me4.f1;
import rf4.l1;
import rf4.x1;
import rg0.j1;

/* loaded from: classes10.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public String f326648a = "";

    @Override // pd3.c
    public void a() {
        Bankcard bankcardF = f1.aa().da().f(this.f326648a);
        if (bankcardF == null || l1.b(bankcardF)) {
            return;
        }
        reload();
    }

    @Override // pd3.c
    public String b() {
        return this.f326648a;
    }

    @Override // pd3.c
    public Bankcard c(boolean z16) {
        return f1.aa().da().f(this.f326648a);
    }

    @Override // pd3.c
    public void d(String bindSerial) {
        o.g(bindSerial, "bindSerial");
        this.f326648a = bindSerial;
        c0.da().aa().f143674b = bindSerial;
        Bankcard bankcardF = f1.aa().da().f(bindSerial);
        if (bankcardF != null) {
            if (l1.b(bankcardF)) {
                x1 x1VarDa = f1.aa().da();
                String str = bankcardF.field_bindSerial;
                x1VarDa.getClass();
                j1.u().d().x(y2.USERINFO_WALLET_OFFLINE_ONLINE_BIND_SERIAL_STRING_SYNC, str);
                return;
            }
            m2.s("MicroMsg.OfflinePriorBankcardLogic", "can't set as default card: " + bankcardF.field_bindSerial + ", " + bankcardF.field_bankcardType, null);
        }
    }

    @Override // pd3.c
    public void reload() {
        this.f326648a = (String) j1.u().d().m(y2.USERINFO_WALLET_OFFLINE_ONLINE_BIND_SERIAL_STRING_SYNC, null);
        c0.da().aa().f143674b = this.f326648a;
    }
}

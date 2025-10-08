package pd3;

import com.tencent.mm.plugin.offline.c0;
import com.tencent.mm.plugin.offline.n;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import kotlin.jvm.internal.o;
import rf4.l1;

/* loaded from: classes10.dex */
public final class a implements c {
    @Override // pd3.c
    public void a() {
        Bankcard bankcardC = l1.c(true);
        if (bankcardC != null) {
            l.s(bankcardC.field_bindSerial);
            c0.da().aa().f143674b = bankcardC.field_bindSerial;
        }
    }

    @Override // pd3.c
    public String b() {
        Bankcard bankcardC = l1.c(false);
        if (bankcardC == null) {
            return "";
        }
        n nVarAa = c0.da().aa();
        String str = bankcardC.field_bindSerial;
        nVarAa.f143674b = str;
        return str;
    }

    @Override // pd3.c
    public Bankcard c(boolean z16) {
        Bankcard bankcardC = l1.c(false);
        if (bankcardC != null) {
            c0.da().aa().f143674b = bankcardC.field_bindSerial;
        }
        return bankcardC;
    }

    @Override // pd3.c
    public void d(String bindSerial) {
        o.g(bindSerial, "bindSerial");
        l.s(bindSerial);
        c0.da().aa().f143674b = bindSerial;
    }

    @Override // pd3.c
    public void reload() {
    }
}

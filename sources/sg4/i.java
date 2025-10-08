package sg4;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cq2.d2;
import gd5.s;
import iw1.d0;
import iw1.e0;
import java.util.HashSet;
import java.util.LinkedList;
import rg0.j1;
import wg4.n;

@cv4.b
/* loaded from: classes10.dex */
public class i extends w implements tg4.k {

    /* renamed from: e */
    public wg4.h f356068e;

    /* renamed from: f */
    public n f356069f;

    /* renamed from: g */
    public h f356070g;

    /* renamed from: h */
    public tg4.j f356071h;

    /* renamed from: d */
    public final LinkedList f356067d = new LinkedList();

    /* renamed from: i */
    public boolean f356072i = false;

    /* renamed from: m */
    public tg4.g f356073m = new com.tencent.mm.plugin.walletlock.model.j();

    /* renamed from: n */
    public boolean f356074n = false;

    public tg4.g aa() {
        if (this.f356073m == null) {
            synchronized (this) {
                if (this.f356073m == null) {
                    this.f356073m = new com.tencent.mm.plugin.walletlock.model.j();
                }
            }
        }
        return this.f356073m;
    }

    public boolean da() {
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_android_wallet_lock_kinda_config, true);
        m2.j("MicroMsg.PluginWalletLock", "isWalletKindaEnable %s", Boolean.valueOf(zNa));
        return zNa;
    }

    public void fa(int i16, String str) {
        this.f356071h.onAuthResult(2, str, "", "", "");
    }

    public void ga() {
        m2.j("MicroMsg.PluginWalletLock", "onAuthenSuccess, isfaceId : %s", Boolean.valueOf(this.f356074n));
        s sVar = this.f356074n ? d2.IML.f205295g : com.tencent.mm.plugin.walletlock.model.l.instance.f171338e;
        if (sVar != null) {
            String str = sVar.f237632b;
            this.f356071h.onAuthResult((x8.K0(str) || wg4.a.d(str)) ? 0 : 1, "", str, sVar.f237640j, sVar.f237641k);
        } else {
            m2.j("MicroMsg.PluginWalletLock", "SoterSignatureResult is null, show as fail", null);
            String string = a3.f181960a.getString(R.string.knq);
            if (this.f356074n) {
                string = a3.f181960a.getString(R.string.n2u);
            }
            fa(2, string);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        m2.j("MicroMsg.PluginWalletLock", "PluginWalletLock onAccountRelease", null);
        HashSet hashSet = com.tencent.mm.plugin.walletlock.model.n.INSTANCE.f171346g;
        if (hashSet != null) {
            hashSet.clear();
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        yg4.i.f436637a = -1L;
        wg4.a.f391910a = -1L;
        ((vg0.c) j1.p().a()).f381490c.registerActivityLifecycleCallbacks(new f(this));
    }
}

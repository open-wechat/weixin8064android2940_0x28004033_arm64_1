package rf4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;

/* loaded from: classes10.dex */
public class u1 {

    /* renamed from: a */
    public int f345152a;

    /* renamed from: b */
    public final int f345153b;

    public u1(int i16, int i17) {
        this.f345152a = 0;
        this.f345153b = 0;
        rg0.j1.i();
        rg0.j1.u().d().w(196660, Integer.valueOf(i16));
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_WALLET_BALANCE_SHOW_INT, Integer.valueOf(i17));
        this.f345152a = i16;
        this.f345153b = i17;
        m2.j("MicroMsg.WalletSwitchConfig", "WalletSwitchConfig1 " + i16 + "balanceShow:" + i17, null);
    }

    public boolean a() {
        boolean z16 = (this.f345152a & 16384) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isHideBalanceNum, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(this.f345152a));
        return z16;
    }

    public boolean b() {
        boolean z16 = (this.f345152a & 2) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isMicroPayOn, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(this.f345152a));
        return z16;
    }

    public boolean c() {
        boolean z16 = x8.f182599a;
        boolean z17 = this.f345153b == 1;
        m2.j("MicroMsg.WalletSwitchConfig", "isShowBalance, ret = %s switchBit %s", Boolean.valueOf(z17), Integer.valueOf(this.f345152a));
        return z17;
    }

    public boolean d() {
        boolean z16 = (this.f345152a & 4194304) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isShowBalanceAmount, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(this.f345152a));
        return z16;
    }

    public boolean e() {
        boolean z16 = (this.f345152a & 2048) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isSupporSwitchWalletCurrency, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(this.f345152a));
        return z16;
    }

    public boolean f() {
        boolean z16 = (this.f345152a & 67108864) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isSupportNewPayManage, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(this.f345152a));
        return z16;
    }

    public boolean g() {
        boolean z16 = (this.f345152a & 128) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isSupportScanBankCard, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(this.f345152a));
        return z16;
    }

    public boolean h() {
        boolean z16 = (this.f345152a & 256) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isSupportTouchPay, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(this.f345152a));
        return z16;
    }

    public u1() {
        this.f345152a = 0;
        this.f345153b = 0;
        rg0.j1.i();
        this.f345152a = ((Integer) rg0.j1.u().d().l(196660, 0)).intValue();
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(y2.USERINFO_WALLET_BALANCE_SHOW_INT, 0)).intValue();
        this.f345153b = iIntValue;
        m2.j("MicroMsg.WalletSwitchConfig", "WalletSwitchConfig2 " + this.f345152a + "balanceShow:" + iIntValue, null);
    }
}

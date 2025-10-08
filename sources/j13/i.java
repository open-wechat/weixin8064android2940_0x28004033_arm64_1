package j13;

import android.os.SystemClock;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f276041d;

    /* renamed from: e */
    public final /* synthetic */ boolean f276042e;

    public i(m mVar, String str, boolean z16) {
        this.f276041d = str;
        this.f276042e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        String str = this.f276041d;
        p3 p3VarP = q3VarGa.p(str);
        if (p3VarP != null && d3.E4(str)) {
            boolean z17 = p3VarP.R0() == 1;
            boolean z18 = this.f276042e;
            if (z17 != z18) {
                m2.j("MicroMsg.SubCoreLuckyMoney", "update red flag: %s, %s", str, Boolean.valueOf(z18));
                p3VarP.M1(z18 ? 1 : 0);
                m2.j("MicroMsg.SubCoreLuckyMoney", "update ret: %s", Integer.valueOf(((u1) ((i3) j1.s(i3.class))).ga().a0(p3VarP, str, true, true)));
            }
        }
        m2.j("MicroMsg.SubCoreLuckyMoney", "finish update red flag: %s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }
}

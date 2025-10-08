package eh3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import fh3.d0;
import lv0.b0;
import nt0.w1;
import r53.i3;
import rg0.j1;
import s53.h0;
import wq4.rw4;

/* loaded from: classes7.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f221334d;

    public f(boolean z16) {
        this.f221334d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f221334d;
        m2.j("MicroMsg.PluginReaderApp", "set pluginReaderApp install %b", Boolean.valueOf(z16));
        int iO = w1.o();
        j1.u().d().w(34, Integer.valueOf(z16 ? iO & (-524289) : iO | 524288));
        rw4 rw4Var = new rw4();
        rw4Var.f409365d = 524288;
        rw4Var.f409366e = !z16 ? 1 : 0;
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(39, rw4Var));
        if (z16) {
            h.da(true);
        } else {
            d0.aa(null);
            h.da(false);
        }
    }
}

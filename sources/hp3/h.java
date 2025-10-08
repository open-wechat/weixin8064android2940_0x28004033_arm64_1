package hp3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import nt0.g9;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f264299d;

    public h(i iVar, String str) {
        this.f264299d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        String str = this.f264299d;
        d3 d3VarN = o3VarFa.n(str, true);
        if (d3VarN == null || d3VarN.u2()) {
            return;
        }
        if (!((d3VarN.getType() & 2) != 0) || d3VarN.t2()) {
            return;
        }
        i8 i8Var = new i8();
        i8Var.p1(0);
        i8Var.G1(str);
        i8Var.C1(6);
        i8Var.g1(a3.f181960a.getString(R.string.irm));
        i8Var.h1(g9.m(str, System.currentTimeMillis() / 1000));
        i8Var.setType(10000);
        ((u1) ((i3) j1.s(i3.class))).Ka().Ka(i8Var);
        m2.j("MicroMsg.SubCoreSetting", "insert chatcontact verify sysmsg. %s", str);
    }
}

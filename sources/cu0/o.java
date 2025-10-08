package cu0;

import bu0.x2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;
import ht4.t0;
import nt0.n9;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f206072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f206073e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n9 f206074f;

    public o(String str, boolean z16, n9 n9Var) {
        this.f206072d = str;
        this.f206073e = z16;
        this.f206074f = n9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVarFa = x2.Fa();
        String str = this.f206072d;
        gVarFa.G0(str);
        ((u1) ((i3) j1.s(i3.class))).ga().k(str);
        m mVarYa = x2.ya();
        mVarYa.getClass();
        String str2 = "delete from BizChatInfo where brandUserName = '" + str + "' ";
        boolean zI = mVarYa.f206063d.i("BizChatInfo", str2);
        m2.j("MicroMsg.BizChatInfoStorage", "deleteByBrandUserName sql %s,%s", str2, Boolean.valueOf(zI));
        if (zI) {
            h hVar = new h();
            k kVar = new k();
            kVar.f206053b = -1L;
            kVar.f206052a = j.DELETE;
            kVar.f206054c = hVar;
            t0 t0Var = mVarYa.f206064e;
            t0Var.d(kVar);
            t0Var.c();
        }
        w6.f(vj.b.a(str));
        if (this.f206073e) {
            d0 d0VarBa = x2.Ba();
            d0VarBa.getClass();
            String str3 = "delete from BizChatUserInfo where brandUserName = '" + str + "' ";
            boolean zI2 = d0VarBa.f206022e.i("BizChatUserInfo", str3);
            m2.j("MicroMsg.BizChatUserInfoStorage", "deleteByBrandUserName sql %s,%s", str3, Boolean.valueOf(zI2));
            if (zI2) {
                new a0();
                c0 c0Var = new c0();
                t0 t0Var2 = d0VarBa.f206023f;
                t0Var2.d(c0Var);
                t0Var2.c();
            }
            x2.ga().x0(str);
            w6.f(r.k(str));
        }
        x3.h(new n(this));
    }

    public String toString() {
        return super.toString() + "|deleteMsgByTalkers";
    }
}

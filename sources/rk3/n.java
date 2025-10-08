package rk3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.p3;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f346777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f346778e;

    public n(p pVar, String str) {
        this.f346778e = pVar;
        this.f346777d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVar = this.f346778e;
        String str = this.f346777d;
        boolean zSa = pVar.sa(str);
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(str);
        if (p3VarP != null) {
            m2.j("MicroMsg.SubCoreRemittance", "update red flag: %s, %s", str, Boolean.valueOf(zSa));
            p3VarP.X1(zSa ? 1 : 0);
            m2.j("MicroMsg.SubCoreRemittance", "update ret: %s", Integer.valueOf(((u1) ((i3) j1.s(i3.class))).ga().a0(p3VarP, str, true, true)));
        }
    }
}

package ng1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes14.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ qg1.u f311111d;

    /* renamed from: e */
    public final /* synthetic */ n f311112e;

    public l(n nVar, qg1.u uVar) {
        this.f311112e = nVar;
        this.f311111d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f311112e.f311114d;
        qg1.u uVar2 = this.f311111d;
        synchronized (uVar) {
            d0 d0Var = uVar.f311123i;
            if (d0Var != null) {
                d0Var.c();
            }
            d0 d0Var2 = new d0();
            uVar.f311123i = d0Var2;
            LinkedList linkedList = uVar2.f336861n;
            LinkedList linkedList2 = uVar2.f336862o;
            long j16 = uVar2.f336858h;
            d0Var2.f311062d = linkedList;
            d0Var2.f311063e = linkedList2;
            d0Var2.f311065g = false;
            d0Var2.f311066h = false;
            d0Var2.f311067i.clear();
            d0Var2.f311068m = false;
            d0Var2.f311072q = false;
            d0Var2.f311073r = false;
            d0Var2.f311071p = 0;
            d0Var2.f311075t = 0L;
            d0Var2.f311074s = j16;
            int i16 = og1.d.D;
            m2.j("MicroMsg.BakSceneRestoreData", "setProgress %d", 0);
            og1.d.D = 0;
            uVar.f311123i.f311070o = uVar.f311120f;
            m2.j("MicroMsg.BakPcProcessMgr", "reve textList:%d,  mediaList:%d, convDataSize:%d", Integer.valueOf(uVar2.f336861n.size()), Integer.valueOf(uVar2.f336862o.size()), Long.valueOf(uVar2.f336858h));
            uVar.f311123i.g(uVar2);
        }
    }
}

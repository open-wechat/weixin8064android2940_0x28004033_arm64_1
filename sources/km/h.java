package km;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f291375d;

    public h(l lVar) {
        this.f291375d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.CheckFinderManagerSwithFun", "check short link timeout", null);
        l lVar = this.f291375d;
        lVar.f291391m.set(true);
        lVar.b();
        lVar.a(false, null, -1);
    }
}

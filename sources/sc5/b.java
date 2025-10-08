package sc5;

import com.tencent.stubs.logger.Log;

/* loaded from: classes8.dex */
public class b implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ c f354787d;

    public b(c cVar) {
        this.f354787d = cVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "msa-init-fetcher";
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.i("MicroMsg.MsaIdManager", "[+] do initialize in sep thread now.");
        c cVar = this.f354787d;
        f fVarA = cVar.f354788d.f354790a.a(cVar.f354789e);
        f[] fVarArr = e.f354793b;
        synchronized (fVarArr) {
            fVarArr[0] = fVarA;
        }
        e.d();
        Log.i("MicroMsg.MsaIdManager", "[+] initialize done.");
    }
}

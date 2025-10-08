package uy2;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.voip.model.e f376878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f376879e;

    public b(c cVar, com.tencent.mm.plugin.voip.model.e eVar) {
        this.f376879e = cVar;
        this.f376878d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalStateException {
        com.tencent.mm.plugin.voip.model.e eVar = this.f376878d;
        c cVar = this.f376879e;
        if (eVar != null) {
            eVar.e();
            this.f376878d.f();
            this.f376878d = null;
            cVar.f376883d = false;
        }
        cVar.f376884e.u();
    }
}

package vd5;

/* loaded from: classes11.dex */
public class a implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ d f381156d;

    public a(d dVar) {
        this.f381156d = dVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "Experience#persistCache";
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f381156d;
        dVar.k(dVar.i());
    }
}

package vw4;

/* loaded from: classes12.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f387034d;

    public d(e eVar) {
        this.f387034d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f387034d.notifyDataSetChanged();
    }
}

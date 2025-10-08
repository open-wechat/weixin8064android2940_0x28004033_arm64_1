package dv0;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f216262d;

    public b(c cVar, String str) {
        this.f216262d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        new com.tencent.mm.modelavatar.l0().a(this.f216262d, new a(this));
    }
}

package s35;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f351690d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f351691e;

    public d(h hVar, boolean z16) {
        this.f351691e = hVar;
        this.f351690d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f351691e.setLayoutFrozen(this.f351690d);
    }
}

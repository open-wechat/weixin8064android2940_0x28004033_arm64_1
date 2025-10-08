package bu0;

/* loaded from: classes3.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f17875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17876e;

    public k0(di5.l lVar, int i16) {
        this.f17875d = lVar;
        this.f17876e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17875d.invoke(Integer.valueOf(this.f17876e));
    }
}

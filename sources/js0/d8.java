package js0;

/* loaded from: classes3.dex */
public final class d8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f283459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f283460e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283461f;

    public d8(String str, int i16, int i17) {
        this.f283459d = str;
        this.f283460e = i16;
        this.f283461f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bv4.m mVarC = bv4.n0.c(gs4.a.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        gs4.a.mh((gs4.a) mVarC, 34, 7, this.f283459d, this.f283460e, this.f283461f, 0, 0L, 0L, 0L, 0L, 0, null, null, null, null, 32736, null);
    }
}

package ah0;

import wk5.i0;

/* loaded from: classes6.dex */
public final class t implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f3293e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f3294f;

    public t(String str, di5.a aVar, boolean z16) {
        this.f3292d = str;
        this.f3293e = aVar;
        this.f3294f = z16;
    }

    @Override // de5.f
    public boolean a() {
        return this.f3294f;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f3292d + '#' + i0.u(this.f3293e.getClass().getName(), "com.tencent.mm", "", true);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3293e.invoke();
    }
}

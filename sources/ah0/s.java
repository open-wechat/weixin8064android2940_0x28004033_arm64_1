package ah0;

import wk5.i0;

/* loaded from: classes6.dex */
public final class s implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f3290e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f3291f;

    public s(String str, di5.a aVar, boolean z16) {
        this.f3289d = str;
        this.f3290e = aVar;
        this.f3291f = z16;
    }

    @Override // de5.f
    public boolean a() {
        return this.f3291f;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f3289d + '#' + i0.u(this.f3290e.getClass().getName(), "com.tencent.mm", "", true);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3290e.invoke();
    }
}

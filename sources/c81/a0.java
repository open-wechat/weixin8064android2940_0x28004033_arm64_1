package c81;

import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class a0 implements w {

    /* renamed from: a, reason: collision with root package name */
    public boolean f20654a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f20655b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f20656c;

    public a0(v0 v0Var) {
        this.f20656c = v0Var;
    }

    @Override // c81.w
    public void a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        ah0.v.V(new z(this.f20656c, url, this));
    }

    @Override // c81.w
    public boolean b(int i16, boolean z16, String reqUrl, String fullUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        if (this.f20654a || i16 != 0) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new x(this));
        return false;
    }

    @Override // c81.w
    public boolean c(String url, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        return false;
    }
}

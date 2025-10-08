package ar1;

import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f8790a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8791b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8792c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8793d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8794e;

    public b(int i16, int i17, String pageName, int i18, int i19) {
        o.g(pageName, "pageName");
        this.f8790a = i16;
        this.f8791b = i17;
        this.f8792c = pageName;
        this.f8793d = i18;
        this.f8794e = i19;
    }

    public String toString() {
        return new String() + "pageId : " + this.f8790a + ", bizGroupId : " + this.f8791b + ", pageName : " + this.f8792c + ", reportPolicy : " + this.f8793d + ", routeRule : " + this.f8794e;
    }
}

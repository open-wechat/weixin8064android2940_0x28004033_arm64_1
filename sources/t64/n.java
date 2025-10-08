package t64;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class n implements sj0.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f361809d;

    /* renamed from: e, reason: collision with root package name */
    public final String f361810e;

    /* renamed from: f, reason: collision with root package name */
    public final String f361811f;

    /* renamed from: g, reason: collision with root package name */
    public final String f361812g;

    /* renamed from: h, reason: collision with root package name */
    public final long f361813h;

    public n(String url, String filePath, String str, String str2) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        this.f361809d = url;
        this.f361810e = filePath;
        this.f361811f = str;
        this.f361812g = str2;
        this.f361813h = d.f361763a.f();
    }

    @Override // sj0.c
    public String m() {
        String str = this.f361809d;
        if (x8.K0(str)) {
            str = this.f361810e;
        }
        return str + '_' + this.f361813h + '_' + hashCode();
    }
}

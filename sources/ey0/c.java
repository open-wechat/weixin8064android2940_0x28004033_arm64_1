package ey0;

import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f224506a;

    /* renamed from: b, reason: collision with root package name */
    public final String f224507b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f224508c;

    public c(String url, String path, boolean z16) {
        o.g(url, "url");
        o.g(path, "path");
        this.f224506a = url;
        this.f224507b = path;
        this.f224508c = z16;
    }

    public String toString() {
        return "url:" + this.f224506a + ", path:" + this.f224507b + ", delOnLoadFail:" + this.f224508c;
    }
}

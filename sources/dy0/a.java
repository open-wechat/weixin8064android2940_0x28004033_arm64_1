package dy0;

import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    public final String f216991a;

    /* renamed from: b, reason: collision with root package name */
    public final int f216992b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String path, int i16) {
        super(null);
        o.g(path, "path");
        this.f216991a = path;
        this.f216992b = i16;
    }

    public String toString() {
        return "[Failed] path:" + this.f216991a + ", errcode:" + this.f216992b;
    }
}

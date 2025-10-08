package l22;

import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f295300d;

    /* renamed from: e, reason: collision with root package name */
    public final String f295301e;

    public c(String imgUrl, String name) {
        o.g(imgUrl, "imgUrl");
        o.g(name, "name");
        this.f295300d = imgUrl;
        this.f295301e = name;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f295301e.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}

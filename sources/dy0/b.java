package dy0;

import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public final String f216993a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String path) {
        super(null);
        o.g(path, "path");
        this.f216993a = path;
    }

    public String toString() {
        return "[success] path:" + this.f216993a;
    }
}

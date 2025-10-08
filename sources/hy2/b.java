package hy2;

import java.io.File;

/* loaded from: classes5.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b f265622d = new b();

    public b() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        File it = (File) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.isFile());
    }
}

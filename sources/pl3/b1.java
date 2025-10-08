package pl3;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class b1 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final b1 f328162d = new b1();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return kotlin.jvm.internal.o.j(((com.tencent.mm.vfs.x1) obj2).f199921e, ((com.tencent.mm.vfs.x1) obj).f199921e);
    }
}

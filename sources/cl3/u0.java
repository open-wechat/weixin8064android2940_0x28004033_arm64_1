package cl3;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class u0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final u0 f24974d = new u0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        String str = ((com.tencent.mm.vfs.x1) obj2).f199918b;
        String name = ((com.tencent.mm.vfs.x1) obj).f199918b;
        kotlin.jvm.internal.o.f(name, "name");
        return str.compareTo(name);
    }
}

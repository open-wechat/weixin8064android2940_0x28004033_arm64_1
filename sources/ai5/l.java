package ai5;

import java.io.File;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class l implements vk5.l {

    /* renamed from: a */
    public final File f3719a;

    /* renamed from: b */
    public final m f3720b;

    /* renamed from: c */
    public final int f3721c;

    public l(File start, m direction) {
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(direction, "direction");
        this.f3719a = start;
        this.f3720b = direction;
        this.f3721c = Integer.MAX_VALUE;
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new j(this);
    }
}

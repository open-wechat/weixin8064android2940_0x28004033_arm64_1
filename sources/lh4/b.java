package lh4;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public final class b extends r6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String path) {
        super(z7.a(path));
        kotlin.jvm.internal.o.g(path, "path");
    }

    public final boolean M(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        return w6.k(t() + '/' + id6);
    }

    public final r6 O(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        return new r6(t() + '/' + id6);
    }
}

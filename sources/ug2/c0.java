package ug2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;
import wq4.p22;
import wq4.rv1;
import wq4.y22;

/* loaded from: classes2.dex */
public final class c0 implements j5 {

    /* renamed from: d */
    public final y22 f372835d;

    /* renamed from: e */
    public final p22 f372836e;

    public c0(y22 notice, p22 container) {
        kotlin.jvm.internal.o.g(notice, "notice");
        kotlin.jvm.internal.o.g(container, "container");
        this.f372835d = notice;
        this.f372836e = container;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof c0) {
            rv1 rv1Var = (rv1) ((c0) obj).f372835d.getCustom(0);
            String string = rv1Var != null ? rv1Var.getString(4) : null;
            rv1 rv1Var2 = (rv1) this.f372835d.getCustom(0);
            if (kotlin.jvm.internal.o.b(string, rv1Var2 != null ? rv1Var2.getString(4) : null)) {
                return 0;
            }
        }
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 5;
    }
}

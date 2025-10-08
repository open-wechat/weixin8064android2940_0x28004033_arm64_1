package sf2;

import java.util.List;

/* loaded from: classes.dex */
public final class l0 implements j5 {
    public l0(List designerIPSetList) {
        kotlin.jvm.internal.o.g(designerIPSetList, "designerIPSetList");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return l0.class.getName().hashCode();
    }
}

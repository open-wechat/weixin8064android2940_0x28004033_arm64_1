package sf2;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.k52;

/* loaded from: classes3.dex */
public final class r2 implements j5 {

    /* renamed from: d */
    public final k52 f355564d;

    public r2(k52 tagInfo) {
        kotlin.jvm.internal.o.g(tagInfo, "tagInfo");
        this.f355564d = tagInfo;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        r2 r2Var = obj instanceof r2 ? (r2) obj : null;
        if (r2Var != null) {
            int integer = r2Var.f355564d.getInteger(0);
            int integer2 = this.f355564d.getInteger(0);
            boolean z16 = x8.f182599a;
            if (integer == integer2) {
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
        return r2.class.hashCode();
    }
}

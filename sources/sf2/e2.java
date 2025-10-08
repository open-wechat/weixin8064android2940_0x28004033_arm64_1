package sf2;

import wq4.iw0;

/* loaded from: classes2.dex */
public final class e2 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final iw0 f355327d;

    /* renamed from: e, reason: collision with root package name */
    public int f355328e;

    public e2(iw0 findeEcrObj) {
        kotlin.jvm.internal.o.g(findeEcrObj, "findeEcrObj");
        this.f355327d = findeEcrObj;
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
        return e2.class.hashCode();
    }
}

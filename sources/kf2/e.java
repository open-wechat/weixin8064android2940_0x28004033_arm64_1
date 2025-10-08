package kf2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.k82;

/* loaded from: classes9.dex */
public final class e implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final k82 f289106d;

    public e(k82 data) {
        o.g(data, "data");
        this.f289106d = data;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return e.class.getName().hashCode();
    }
}

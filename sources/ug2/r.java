package ug2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;
import wq4.p22;
import wq4.x22;

/* loaded from: classes2.dex */
public final class r implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final x22 f372872d;

    /* renamed from: e, reason: collision with root package name */
    public final p22 f372873e;

    public r(x22 jumper, p22 container) {
        kotlin.jvm.internal.o.g(jumper, "jumper");
        kotlin.jvm.internal.o.g(container, "container");
        this.f372872d = jumper;
        this.f372873e = container;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 7;
    }
}

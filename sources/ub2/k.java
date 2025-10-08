package ub2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;
import wq4.by3;

/* loaded from: classes3.dex */
public final class k implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final by3 f371841d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f371842e;

    public k(by3 floatMsg) {
        kotlin.jvm.internal.o.g(floatMsg, "floatMsg");
        this.f371841d = floatMsg;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f371841d.getInteger(0);
    }

    @Override // c75.c
    public int h() {
        return this.f371841d.getInteger(0);
    }
}

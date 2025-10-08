package hg3;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;
import wq4.el;

/* loaded from: classes3.dex */
public final class y implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final el f261515d;

    public y(el topicInfo) {
        kotlin.jvm.internal.o.g(topicInfo, "topicInfo");
        this.f261515d = topicInfo;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof y) && ((y) obj).f261515d.f398254g == this.f261515d.f398254g) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f261515d.f398254g;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}

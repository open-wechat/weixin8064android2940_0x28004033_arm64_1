package sf2;

import wq4.vr2;

/* loaded from: classes.dex */
public final class f5 implements j5 {

    /* renamed from: d */
    public final vr2 f355352d;

    /* renamed from: e */
    public final int f355353e;

    /* renamed from: f */
    public boolean f355354f;

    /* renamed from: g */
    public boolean f355355g;

    public f5(vr2 topicInfo, int i16) {
        kotlin.jvm.internal.o.g(topicInfo, "topicInfo");
        this.f355352d = topicInfo;
        this.f355353e = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof f5) && ((f5) obj).f355352d.getLong(1) == this.f355352d.getLong(1)) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355352d.getLong(1);
    }

    @Override // c75.c
    public int h() {
        return this.f355353e;
    }
}

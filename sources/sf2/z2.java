package sf2;

import wq4.tr1;

/* loaded from: classes.dex */
public final class z2 extends c75.w implements com.tencent.mm.plugin.finder.feed.model.internal.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final tr1 f355700d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f355701e;

    /* renamed from: f, reason: collision with root package name */
    public final String f355702f;

    /* renamed from: g, reason: collision with root package name */
    public final String f355703g;

    /* renamed from: h, reason: collision with root package name */
    public final int f355704h;

    public z2(tr1 lotteryInfo, boolean z16, String str, String str2, int i16) {
        kotlin.jvm.internal.o.g(lotteryInfo, "lotteryInfo");
        this.f355700d = lotteryInfo;
        this.f355701e = z16;
        this.f355702f = str;
        this.f355703g = str2;
        this.f355704h = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return z2.class.hashCode();
    }
}

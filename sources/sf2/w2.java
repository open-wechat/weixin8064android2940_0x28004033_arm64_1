package sf2;

import wq4.yy3;

/* loaded from: classes.dex */
public final class w2 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final yy3 f355646d;

    public w2(yy3 liveRecord) {
        kotlin.jvm.internal.o.g(liveRecord, "liveRecord");
        this.f355646d = liveRecord;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        w2 w2Var = obj instanceof w2 ? (w2) obj : null;
        if (w2Var == null) {
            return -1;
        }
        yy3 yy3Var = w2Var.f355646d;
        long j16 = yy3Var.getLong(4);
        yy3 yy3Var2 = this.f355646d;
        if (j16 == yy3Var2.getLong(4)) {
            return 0;
        }
        return yy3Var2.getInteger(2) > yy3Var.getInteger(2) ? 1 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return w2.class.hashCode();
    }
}

package sf2;

import wq4.x05;

/* loaded from: classes.dex */
public final class v2 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final x05 f355632d;

    public v2(x05 prizeRecord) {
        kotlin.jvm.internal.o.g(prizeRecord, "prizeRecord");
        this.f355632d = prizeRecord;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        v2 v2Var = obj instanceof v2 ? (v2) obj : null;
        if (v2Var == null) {
            return -1;
        }
        x05 x05Var = v2Var.f355632d;
        String string = x05Var != null ? x05Var.getString(4) : null;
        x05 x05Var2 = this.f355632d;
        if (kotlin.jvm.internal.o.b(string, x05Var2 != null ? x05Var2.getString(4) : null)) {
            return 0;
        }
        return x05Var2.getLong(1) > x05Var.getLong(1) ? 1 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return v2.class.hashCode();
    }
}

package sf2;

import wq4.ss0;
import wq4.ws0;

/* loaded from: classes.dex */
public final class j0 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final ws0 f355421d;

    public j0(ws0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f355421d = info;
    }

    public final Long a() {
        ss0 ss0Var = (ss0) this.f355421d.getCustom(0);
        if (ss0Var != null) {
            return Long.valueOf(ss0Var.getLong(0));
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        ss0 ss0Var;
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof j0) || (ss0Var = (ss0) this.f355421d.getCustom(0)) == null) {
            return -1;
        }
        long j16 = ss0Var.getLong(0);
        ss0 ss0Var2 = (ss0) ((j0) obj).f355421d.getCustom(0);
        return kotlin.jvm.internal.o.j(j16, ss0Var2 != null ? ss0Var2.getLong(0) : 0L);
    }

    @Override // c75.c
    public long getItemId() {
        ss0 ss0Var = (ss0) this.f355421d.getCustom(0);
        if (ss0Var != null) {
            return ss0Var.getLong(0);
        }
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return j0.class.getName().hashCode();
    }
}

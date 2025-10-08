package e24;

import com.tencent.mm.sdk.platformtools.m2;
import gl.xa;
import ht4.e0;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public final class p extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f218071e = {l0.getCreateSQLs(o.f218070v, "StoryVideoCacheInfo")};

    /* renamed from: f, reason: collision with root package name */
    public static final String f218072f = "MicroMsg.StoryVideoCacheStorage";

    /* renamed from: d, reason: collision with root package name */
    public final i0 f218073d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(i0 db6) {
        super(db6, o.f218070v, "StoryVideoCacheInfo", xa.f253643m);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = o.f218070v;
        this.f218073d = db6;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean insert(o item) {
        kotlin.jvm.internal.o.g(item, "item");
        return super.insert(item);
    }

    public final boolean O0(o item) {
        kotlin.jvm.internal.o.g(item, "item");
        return super.update(item, new String[0]);
    }

    public void x0() {
        m2.j(f218072f, "dropTable " + this.f218073d.delete("StoryVideoCacheInfo", null, null), null);
    }
}

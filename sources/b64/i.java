package b64;

import ht4.e0;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class i extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f12824e = {l0.getCreateSQLs(g.W, "TextStatusLike")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f12825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(i0 db6) {
        super(db6, g.W, "TextStatusLike", null);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = g.W;
        this.f12825d = db6;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean insert(g item) {
        kotlin.jvm.internal.o.g(item, "item");
        boolean zInsertNotify = super.insertNotify(item, false);
        doNotify(item.field_HashUserName);
        return zInsertNotify;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean update(g item, String... keys) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(keys, "keys");
        boolean zUpdateNotify = super.updateNotify(item, false, (String[]) Arrays.copyOf(keys, keys.length));
        doNotify(item.field_HashUserName);
        return zUpdateNotify;
    }

    @Override // ht4.q0, ht4.j0
    public void doNotify(String str) {
        super.doNotify(str, -1, null);
    }

    @Override // ht4.l0
    public boolean replace(f0 f0Var) {
        g item = (g) f0Var;
        kotlin.jvm.internal.o.g(item, "item");
        boolean zReplace = super.replace(item, false);
        doNotify(item.field_HashUserName);
        return zReplace;
    }

    @Override // ht4.l0
    public boolean update(long j16, f0 f0Var) {
        g item = (g) f0Var;
        kotlin.jvm.internal.o.g(item, "item");
        boolean zUpdate = super.update(j16, item);
        doNotify(item.field_HashUserName);
        return zUpdate;
    }

    @Override // ht4.l0
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public boolean delete(g item, String... keys) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(keys, "keys");
        boolean zDelete = super.delete(item, (String[]) Arrays.copyOf(keys, keys.length));
        doNotify(item.field_HashUserName);
        return zDelete;
    }
}

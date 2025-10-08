package b64;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class q extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f12829f = {l0.getCreateSQLs(f.f12813q2, "TextStatus")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f12830d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f12831e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(i0 db6) {
        super(db6, f.f12813q2, "TextStatus", g64.a.f236249p0);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = f.f12813q2;
        this.f12830d = db6;
        this.f12831e = oh5.h.a(new l(this));
    }

    public final f G0(String str) {
        if (str == null) {
            return null;
        }
        f fVar = (f) x0().get(str);
        if (fVar != null && !fVar.K0()) {
            return fVar;
        }
        x0().remove(str);
        return null;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean insert(f item) {
        kotlin.jvm.internal.o.g(item, "item");
        boolean zInsertNotify = super.insertNotify(item, false);
        m2.j("MicroMsg.TextStatus.TextStatusStorage", "insert:" + zInsertNotify + ", username=" + item.field_UserName + ", statusId=" + item.field_StatusID + ", iconId=" + item.field_IconID + ", " + item.field_CreateTime + ", pKey=" + item.getPrimaryKeyValue(), null);
        if (zInsertNotify) {
            x0().put(item.field_UserName, item);
            doNotify(item.field_UserName);
        }
        return zInsertNotify;
    }

    @Override // ht4.l0
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public boolean replace(f item) {
        kotlin.jvm.internal.o.g(item, "item");
        boolean zReplace = super.replace(item, false);
        m2.j("MicroMsg.TextStatus.TextStatusStorage", "replace:" + zReplace + ", username=" + item.field_UserName + ", statusId=" + item.field_StatusID + ", iconId" + item.field_IconID + ", " + item.field_CreateTime, null);
        if (zReplace) {
            x0().put(item.field_UserName, item);
            doNotify(item.field_UserName);
        }
        return zReplace;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public boolean update(f item, String... keys) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(keys, "keys");
        boolean zUpdateNotify = super.updateNotify(item, false, (String[]) Arrays.copyOf(keys, keys.length));
        m2.j("MicroMsg.TextStatus.TextStatusStorage", "update:" + zUpdateNotify + ", " + item.field_UserName + ", statusId=" + item.field_StatusID + ", iconId=" + item.field_IconID + ", clusterId=" + c.b(item) + ", pKey=" + item.getPrimaryKeyValue(), null);
        if (zUpdateNotify) {
            x0().put(item.field_UserName, item);
            doNotify(item.field_UserName);
        }
        return zUpdateNotify;
    }

    @Override // ht4.l0
    public boolean delete(f0 f0Var, String[] keys) {
        f item = (f) f0Var;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(keys, "keys");
        boolean zDelete = super.delete(item, (String[]) Arrays.copyOf(keys, keys.length));
        if (zDelete) {
            x0().remove(item.field_UserName);
            doNotify(item.field_UserName);
        }
        return zDelete;
    }

    @Override // ht4.q0, ht4.j0
    public void doNotify(String str) {
        m2.m("MicroMsg.TextStatus.TextStatusStorage", "db doNotify: " + str, new Object[0]);
        super.doNotify(str);
    }

    @Override // ht4.l0
    public boolean update(long j16, f0 f0Var) {
        f item = (f) f0Var;
        kotlin.jvm.internal.o.g(item, "item");
        boolean zUpdate = super.update(j16, item);
        m2.j("MicroMsg.TextStatus.TextStatusStorage", "update: " + zUpdate + ", " + item.field_UserName + ", statusId=" + item.field_StatusID + ", iconId=" + item.field_IconID + ", clusterId=" + c.b(item), null);
        if (zUpdate) {
            x0().put(item.field_UserName, item);
            doNotify(item.field_UserName);
        }
        return zUpdate;
    }

    public final ConcurrentHashMap x0() {
        return (ConcurrentHashMap) ((oh5.n) this.f12831e).getValue();
    }
}

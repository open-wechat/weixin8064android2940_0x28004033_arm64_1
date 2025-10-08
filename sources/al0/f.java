package al0;

import gl.t7;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes4.dex */
public final class f extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f4133e = {l0.getCreateSQLs(e.f4132t, "MagicSclFrameSetInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f4134d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i0 db6) {
        super(db6, e.f4132t, "MagicSclFrameSetInfo", t7.f252652i);
        o.g(db6, "db");
        e0 e0Var = e.f4132t;
        this.f4134d = db6;
    }

    public final e x0(String bizName, String frameSetId) {
        o.g(bizName, "bizName");
        o.g(frameSetId, "frameSetId");
        e eVar = new e();
        eVar.field_bizName = bizName;
        eVar.field_frameSetName = bl0.a.b(frameSetId);
        String strM0 = n0.m0(frameSetId, "-", frameSetId);
        eVar.field_frameSetRootPath = n0.o0(strM0, "_", strM0);
        if (get(eVar, "bizName", "frameSetName", "frameSetRootPath")) {
            return eVar;
        }
        return null;
    }
}

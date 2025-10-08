package ak1;

import gl.e1;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f4082e;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f4083d;

    static {
        e0 e0Var = a.f4081s;
        f4082e = new String[]{l0.getCreateSQLs(a.f4081s, "BizFollowedContactDigest")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i0 db6) {
        super(db6, a.f4081s, "BizFollowedContactDigest", e1.f249081i);
        o.g(db6, "db");
        e0 e0Var = a.f4081s;
        this.f4083d = db6;
    }
}

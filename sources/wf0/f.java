package wf0;

import gl.d9;
import ht4.i0;
import ht4.l0;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f391542e = {l0.getCreateSQLs(d9.f248982t, "PredictResultCache"), "ALTER TABLE PredictResultCache ADD COLUMN score float"};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f391543d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i0 db6) {
        super(db6, d9.f248982t, "PredictResultCache", f391542e);
        o.g(db6, "db");
        this.f391543d = db6;
    }
}

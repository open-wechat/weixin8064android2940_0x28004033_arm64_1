package ll0;

import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f298672d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(pg.a.g(d0.clicfg_matrix_lifecycle_ext_executor, true));
        m2.j("MicroMsg.MatrixLifecycleBoot", "enable external executor: " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}

package hh1;

import com.tencent.mm.sdk.platformtools.r4;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;
import rg0.j1;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f261616d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        r4 r4VarE = r4.E("roam_backup_convs_calc_cache", j1.b().h(), 1);
        if (System.currentTimeMillis() - r4VarE.p("last_clean_time", 0L) > TimeUnit.DAYS.toMillis(7L)) {
            r4VarE.d();
            r4VarE.y("last_clean_time", System.currentTimeMillis());
        }
        return r4VarE;
    }
}

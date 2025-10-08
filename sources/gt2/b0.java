package gt2;

import com.tencent.mm.repairer.config.albumpicker.RepairerConfigAlbumMediaLoaderFakeInvalidCount;
import v55.c1;

/* loaded from: classes10.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f255746d = new b0();

    public b0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Integer numG = wk5.h0.g(c1.f378898a.k(new RepairerConfigAlbumMediaLoaderFakeInvalidCount()));
        return Integer.valueOf(numG != null ? numG.intValue() : 0);
    }
}

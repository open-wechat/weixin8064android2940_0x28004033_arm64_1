package di;

import com.tencent.mm.matrix.o0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: g */
    public static final long f211609g;

    /* renamed from: h */
    public static final long f211610h;

    /* renamed from: i */
    public static final /* synthetic */ int f211611i = 0;

    /* renamed from: a */
    public final gb5.a f211612a;

    /* renamed from: b */
    public final b f211613b;

    /* renamed from: c */
    public final String f211614c;

    /* renamed from: d */
    public final String f211615d;

    /* renamed from: e */
    public final boolean f211616e;

    /* renamed from: f */
    public final int f211617f;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f211609g = timeUnit.toMillis(1L);
        f211610h = timeUnit.toMillis(20L);
    }

    public c(gb5.a aVar, b bVar, boolean z16, String str, String str2, boolean z17, int i16, a aVar2) {
        this.f211612a = aVar;
        this.f211613b = bVar;
        this.f211614c = str;
        this.f211615d = str2;
        this.f211616e = z17;
        this.f211617f = i16;
    }

    public long a() {
        String strB = ((o0) this.f211612a).b("clicfg_matrix_resource_detect_interval_millis", "");
        boolean zK0 = x8.K0(strB);
        long j16 = f211609g;
        return zK0 ? j16 : x8.U(strB, j16);
    }
}

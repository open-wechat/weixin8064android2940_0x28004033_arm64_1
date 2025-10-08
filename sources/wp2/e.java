package wp2;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f394228a = new e();

    public static void a(e eVar, int i16, String tag, String value, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        eVar.getClass();
        o.g(tag, "tag");
        o.g(value, "value");
        m2.j("FinderCustomizeReporter", "[report25102] type:" + i16 + ", tag:" + tag + ", value:" + tag, null);
        g0.INSTANCE.c(25102, "0", Integer.valueOf(i16), tag, value);
    }
}

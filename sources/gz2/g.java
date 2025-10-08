package gz2;

import com.tencent.mm.plugin.report.service.g0;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: a */
    public static final g f257164a = new g();

    public final void a(c accountType, String loginUrl, e type, d result, int i16, int i17) {
        o.g(accountType, "accountType");
        o.g(loginUrl, "loginUrl");
        o.g(type, "type");
        o.g(result, "result");
        g0.INSTANCE.g(21127, true, true, false, Integer.valueOf(result.f257157d), Integer.valueOf(type.f257162d), loginUrl, Integer.valueOf(i16), Integer.valueOf(accountType.f257151d), Integer.valueOf(i17));
    }
}

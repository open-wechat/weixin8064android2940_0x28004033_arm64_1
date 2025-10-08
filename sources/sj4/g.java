package sj4;

import com.tencent.mm.plugin.report.service.g0;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public abstract class g {
    public static final void a(e action, f type, String str, int i16, int i17, int i18, String str2, String str3) {
        o.g(action, "action");
        o.g(type, "type");
        action.toString();
        type.toString();
        g0.INSTANCE.c(21074, str, Integer.valueOf(i17), Integer.valueOf(type.f356844d), str2, str3, Integer.valueOf(action.f356837d), Integer.valueOf(i18), Integer.valueOf(i16));
    }
}

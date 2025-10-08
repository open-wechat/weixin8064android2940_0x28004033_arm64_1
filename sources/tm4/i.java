package tm4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;

/* loaded from: classes8.dex */
public final class i {

    /* renamed from: a */
    public static final i f365905a = new i();

    public final void a(String bizType, String bizId, String str, String str2) {
        kotlin.jvm.internal.o.g(bizType, "bizType");
        kotlin.jvm.internal.o.g(bizId, "bizId");
        g0.INSTANCE.c(24610, bizType, bizId, str, str2, Integer.valueOf(oj.C() ? 1 : 0), "", Integer.valueOf(js4.d.b() ? 1 : 0), Integer.valueOf(is4.a.q(a3.f181960a) > 1.0f ? 1 : 0));
    }

    public final void b(String functionId, String errorCode, String str) {
        kotlin.jvm.internal.o.g(functionId, "functionId");
        kotlin.jvm.internal.o.g(errorCode, "errorCode");
        g0.INSTANCE.c(24610, "4", functionId, errorCode, str, "", Integer.valueOf(oj.C() ? 1 : 0), Integer.valueOf(js4.d.b() ? 1 : 0), Integer.valueOf(is4.a.q(a3.f181960a) > 1.0f ? 1 : 0));
    }
}

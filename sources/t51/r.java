package t51;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import yr.a4;
import zc1.a0;

/* loaded from: classes8.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f361573a = new r();

    /* renamed from: b, reason: collision with root package name */
    public static final a0 f361574b = new a0();

    public final void a(String appId, String data) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.WxaToNativeCallbacksRegistry", "appId:" + appId + ", data:" + data, null);
        a0 a0Var = f361574b;
        a0Var.getClass();
        Iterator it = a0Var.c(appId).iterator();
        while (it.hasNext()) {
            ((a4) it.next()).a(appId, data);
        }
    }
}

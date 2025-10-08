package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class j1 implements r21.c {
    @Override // r21.c
    public void a(String tag, Throwable tr5, String format) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(tr5, "tr");
        kotlin.jvm.internal.o.g(format, "format");
        m2.n(tag, tr5, format, new Object[0]);
    }

    @Override // r21.c
    public void e(String tag, String msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.e(tag, msg, null);
    }

    @Override // r21.c
    public void i(String tag, String msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j(tag, msg, null);
    }
}

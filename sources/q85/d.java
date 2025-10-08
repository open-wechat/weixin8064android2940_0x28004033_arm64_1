package q85;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d implements n85.a {

    /* renamed from: a, reason: collision with root package name */
    public static final d f333703a = new d();

    @Override // n85.a
    public void a(String tag, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(obj, "obj");
        m2.o(tag, str, obj);
    }

    @Override // n85.a
    public void d(String tag, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(obj, "obj");
    }

    @Override // n85.a
    public void e(String tag, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(obj, "obj");
        m2.e(tag, str, obj);
    }

    @Override // n85.a
    public void i(String tag, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(obj, "obj");
        m2.j(tag, str, obj);
    }

    @Override // n85.a
    public void printErrStackTrace(String tag, Throwable tr5, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(tr5, "tr");
        o.g(obj, "obj");
        m2.n(tag, tr5, str, obj);
    }

    @Override // n85.a
    public void w(String tag, String str, Object... obj) {
        o.g(tag, "tag");
        o.g(obj, "obj");
        m2.s(tag, str, obj);
    }
}

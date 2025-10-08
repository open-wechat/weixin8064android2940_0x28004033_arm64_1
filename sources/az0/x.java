package az0;

import android.content.Context;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes10.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public final zy0.a f10447a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10448b;

    /* renamed from: c, reason: collision with root package name */
    public final x0 f10449c;

    /* renamed from: d, reason: collision with root package name */
    public Context f10450d;

    /* renamed from: e, reason: collision with root package name */
    public long f10451e;

    public x(zy0.a pcContext) {
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
        this.f10447a = pcContext;
        this.f10448b = c();
        this.f10449c = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));
    }

    public final x a(Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        return ((zy0.b) this.f10447a).a(clazz);
    }

    public final Context b() {
        Context context = this.f10450d;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.o.o("context");
        throw null;
    }

    public abstract String c();

    public void d(bz0.a config) {
        kotlin.jvm.internal.o.g(config, "config");
        Long l16 = config.f18680b.f18684d;
        kotlin.jvm.internal.o.f(l16, "getMediaId(...)");
        this.f10451e = l16.longValue();
        Context playerContext = ((zy0.b) this.f10447a).getPlayerContext();
        kotlin.jvm.internal.o.g(playerContext, "<set-?>");
        this.f10450d = playerContext;
        f(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
    }

    public final void e(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.e(this.f10448b, hashCode() + " mediaId: " + this.f10451e + " >> " + msg, null);
    }

    public final void f(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j(this.f10448b, hashCode() + " mediaId: " + this.f10451e + " >> " + msg, null);
    }

    public final void g(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.s(this.f10448b, hashCode() + " mediaId: " + this.f10451e + " >> " + msg, null);
    }

    public void h() {
        f("pause");
    }

    public void i() {
    }

    public void j() {
        f("release");
        y0.e(this.f10449c, null, 1, null);
    }
}

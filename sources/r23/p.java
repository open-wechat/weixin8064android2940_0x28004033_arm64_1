package r23;

import com.tencent.mm.plugin.magicbrush.u3;

/* loaded from: classes8.dex */
public final class p implements o23.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f341641a;

    /* renamed from: b, reason: collision with root package name */
    public final u3 f341642b;

    public p(String instanceName, u3 clientMgr) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(clientMgr, "clientMgr");
        this.f341641a = instanceName;
        this.f341642b = clientMgr;
    }

    @Override // o23.a
    public void a(int i16, String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f341642b.ge(this.f341641a, i16, msg);
    }

    @Override // o23.a
    public void b() {
        this.f341642b.aa(this.f341641a);
    }

    @Override // o23.a
    public void c(int i16) {
        this.f341642b.x8(this.f341641a, i16);
    }

    @Override // o23.a
    public void d(String event, String data, String privateData, int i16) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(privateData, "privateData");
        this.f341642b.ya(this.f341641a, event, data, privateData, i16);
    }

    @Override // o23.a
    public void e(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f341642b.Rb(this.f341641a, envId, msg);
    }

    @Override // o23.a
    public void f(int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f341642b.Af(this.f341641a, i16, i17, i18, i19, i26, i27);
    }

    @Override // o23.a
    public void g(boolean z16) {
        this.f341642b.y8(this.f341641a, z16);
    }

    @Override // o23.a
    public void h(int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f341642b.w8(this.f341641a, i16, i17, i18, i19, i26, i27);
    }

    @Override // o23.a
    public void i(String logStr) {
        kotlin.jvm.internal.o.g(logStr, "logStr");
        this.f341642b.yg(this.f341641a, logStr);
    }

    @Override // o23.a
    public String k(String event, String data, String privateData) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(privateData, "privateData");
        String strY8 = this.f341642b.Y8(this.f341641a, event, data, privateData);
        kotlin.jvm.internal.o.f(strY8, "invokeSync(...)");
        return strY8;
    }

    @Override // o23.a
    public void l(int i16, float[] left, float[] top, float[] width, float[] height) {
        kotlin.jvm.internal.o.g(left, "left");
        kotlin.jvm.internal.o.g(top, "top");
        kotlin.jvm.internal.o.g(width, "width");
        kotlin.jvm.internal.o.g(height, "height");
        this.f341642b.e9(this.f341641a, i16, left, top, width, height);
    }

    @Override // o23.a
    public void onCreated() {
        this.f341642b.X4(this.f341641a);
    }

    @Override // o23.a
    public void onDestroy() {
        this.f341642b.l(this.f341641a);
    }

    @Override // o23.a
    public void p(int i16, boolean z16) {
        this.f341642b.A7(this.f341641a, i16, z16);
    }
}

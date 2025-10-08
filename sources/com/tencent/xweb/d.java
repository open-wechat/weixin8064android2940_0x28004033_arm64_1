package com.tencent.xweb;

/* loaded from: classes6.dex */
public class d implements zf5.b {

    /* renamed from: b, reason: collision with root package name */
    public static d f204224b;

    /* renamed from: a, reason: collision with root package name */
    public zf5.b f204225a;

    public static synchronized d g() {
        if (f204224b == null) {
            f204224b = new d();
        }
        return f204224b;
    }

    @Override // zf5.b
    public String a(String str) {
        zf5.b bVar = this.f204225a;
        if (bVar != null) {
            return bVar.a(str);
        }
        return null;
    }

    @Override // zf5.b
    public void b(String str, String str2) {
        zf5.b bVar = this.f204225a;
        if (bVar != null) {
            bVar.b(str, str2);
        }
    }

    @Override // zf5.b
    public void c() {
        zf5.b bVar = this.f204225a;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // zf5.b
    public synchronized void d(boolean z16) {
        zf5.b bVar = this.f204225a;
        if (bVar != null) {
            bVar.d(z16);
        }
    }

    @Override // zf5.b
    public void e() {
        zf5.b bVar = this.f204225a;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // zf5.b
    public void f(WebView webView, boolean z16) {
        zf5.b bVar = this.f204225a;
        if (bVar != null) {
            bVar.f(webView, z16);
        }
    }

    @Override // zf5.b
    public void flush() {
        zf5.b bVar = this.f204225a;
        if (bVar != null) {
            bVar.flush();
        }
    }
}

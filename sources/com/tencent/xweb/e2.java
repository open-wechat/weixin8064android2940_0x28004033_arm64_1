package com.tencent.xweb;

import com.tencent.mars.cdn.CdnLogic;
import gg5.w3;
import java.util.concurrent.ConcurrentHashMap;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class e2 extends gg5.v0 implements xf5.b {

    /* renamed from: f, reason: collision with root package name */
    public final b2 f204246f;

    /* renamed from: g, reason: collision with root package name */
    public final c2 f204247g;

    /* renamed from: h, reason: collision with root package name */
    public final xf5.c f204248h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f204249i = new Object();

    /* renamed from: j, reason: collision with root package name */
    public boolean f204250j = false;

    public e2(boolean z16, b2 b2Var, String str, String str2, int i16) {
        this.f204246f = b2Var;
        c2 c2Var = new c2();
        this.f204247g = c2Var;
        c2Var.f204211a = 0;
        c2Var.f204212b = 0;
        c2Var.f204213c = 2;
        c2Var.f204214d = str;
        c2Var.f204215e = str2;
        c2Var.f204220j = z16;
        c2Var.f204221k = i16;
        xf5.c cVar = new xf5.c();
        this.f204248h = cVar;
        cVar.f423209a = this;
    }

    @Override // xf5.b
    public void a(String str, String str2, boolean z16) {
        synchronized (this.f204249i) {
            this.f204247g.f204218h = z16;
            this.f204250j = false;
            this.f204249i.notify();
        }
    }

    @Override // xf5.b
    public void b(String str, int i16, boolean z16) {
        synchronized (this.f204249i) {
            c2 c2Var = this.f204247g;
            c2Var.f204211a = 1;
            c2Var.f204212b = i16;
            c2Var.f204218h = z16;
            this.f204250j = false;
            this.f204249i.notify();
        }
    }

    @Override // xf5.b
    public void c(String str, long j16, long j17) {
        c2 c2Var = this.f204247g;
        if (c2Var.f204219i != j17) {
            c2Var.f204219i = j17;
        }
        j(Integer.valueOf((int) j16), Integer.valueOf((int) j17));
    }

    @Override // gg5.v0
    public Object d(Object[] objArr) {
        int iA;
        b2 b2Var = this.f204246f;
        if (b2Var != null) {
            b2Var.a(this.f204247g.f204213c);
        }
        this.f204247g.f204216f = System.currentTimeMillis();
        this.f204247g.f204217g = gg5.z.a(XWalkEnvironment.f321769c);
        xf5.c cVar = this.f204248h;
        if (cVar != null) {
            if (xf5.c.f423208b != null) {
                c2 c2Var = this.f204247g;
                String str = c2Var.f204214d;
                String str2 = c2Var.f204215e;
                int i16 = c2Var.f204221k;
                cVar.getClass();
                xf5.a aVar = xf5.c.f423208b;
                if (aVar != null) {
                    yn1.c cVar2 = (yn1.c) aVar;
                    com.tencent.mm.sdk.platformtools.m2.j("XWeb.MM.FileDownloaderXWEBProxy", "addDownloadTask, url:%s, filepath:%s, bizType:%s", str, str2, Integer.valueOf(i16));
                    dm.l lVar = new dm.l();
                    lVar.f214947d = "task_FileDownloaderXWEBProxy";
                    lVar.field_mediaId = str;
                    lVar.field_fullpath = str2;
                    lVar.f214975z = str;
                    lVar.field_fileType = CdnLogic.PCDNAppID.kStoriesVideo;
                    lVar.f214949f = cVar2.f437911b;
                    lVar.A = 60;
                    lVar.B = 600;
                    lVar.C = false;
                    yn1.b bVar = new yn1.b(cVar2, null);
                    bVar.f437907a = cVar;
                    bVar.f437908b = str2;
                    ((ConcurrentHashMap) cVar2.f437910a).put(str, bVar);
                    iA = qn1.d.e().a(lVar);
                    com.tencent.mm.sdk.platformtools.m2.j("XWeb.MM.FileDownloaderXWEBProxy", "addDownloadTask, result:" + iA, null);
                } else {
                    iA = -1;
                }
                if (iA != 0) {
                    c2 c2Var2 = this.f204247g;
                    c2Var2.f204211a = 1;
                    c2Var2.f204212b = -1;
                    return -1;
                }
                synchronized (this.f204249i) {
                    try {
                        this.f204250j = true;
                        this.f204249i.wait(600000L);
                    } catch (InterruptedException e16) {
                        w3.d("WXFileDownloaderTask", "download error", e16);
                        this.f204250j = false;
                        c2 c2Var3 = this.f204247g;
                        c2Var3.f204211a = 2;
                        c2Var3.f204212b = -101;
                    }
                    if (this.f204250j) {
                        c2 c2Var4 = this.f204247g;
                        c2Var4.f204211a = 1;
                        c2Var4.f204212b = -100;
                    }
                    c2 c2Var5 = this.f204247g;
                    if (c2Var5.f204211a == 0 && c2Var5.f204212b == 0) {
                        return 0;
                    }
                    w3.c("WXFileDownloaderTask", "download errorType:" + this.f204247g.f204211a + ", errorcode:" + this.f204247g.f204212b + ", waitTimeout:" + this.f204250j);
                    return -1;
                }
            }
        }
        c2 c2Var6 = this.f204247g;
        c2Var6.f204211a = 2;
        c2Var6.f204212b = -1;
        return -1;
    }

    @Override // gg5.v0
    public void f(Object obj) {
        if (this.f204247g.f204220j) {
            f2.f204268a = null;
            w3.f("WXFileDownloaderTask", "runtime onCancelled");
        } else {
            w3.f("WXFileDownloaderTask", "plugin onCancelled");
        }
        b2 b2Var = this.f204246f;
        if (b2Var != null) {
            b2Var.e();
        }
    }

    @Override // gg5.v0
    public void g(Object obj) {
        f2.c(this.f204247g, this.f204246f, "WXFileDownloaderTask", (Integer) obj);
    }

    @Override // gg5.v0
    public void h() {
        f2.a("WXFileDownloaderTask", this.f204247g, this);
    }

    @Override // gg5.v0
    public void i(Object[] objArr) {
        f2.b(this.f204246f, (Integer[]) objArr);
    }
}

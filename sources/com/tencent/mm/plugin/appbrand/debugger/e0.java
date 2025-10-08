package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f73309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f73310e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f73311f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Runnable f73312g;

    public e0(String str, String str2, String str3, Runnable runnable) {
        this.f73309d = str;
        this.f73310e = str2;
        this.f73311f = str3;
        this.f73312g = runnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        OutputStream outputStream;
        String str = this.f73311f;
        Runnable runnable = this.f73312g;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.b.o());
        String str2 = this.f73309d;
        sb6.append(str2);
        sb6.append("-");
        String str3 = this.f73310e;
        sb6.append(str3);
        sb6.append("-");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append(".js");
        String string = sb6.toString();
        OutputStream outputStreamL = null;
        try {
            com.tencent.mm.network.f2 f2VarD = com.tencent.mm.network.n.d(str, null);
            f2VarD.d(10000);
            f2VarD.h(20000);
            f2VarD.k("GET");
            f2VarD.b();
            InputStream inputStream = f2VarD.getInputStream();
            if (inputStream != 0) {
                try {
                    outputStreamL = w6.L(string, false);
                    wm5.d.b(inputStream, outputStreamL);
                    outputStreamL.flush();
                } catch (Exception e16) {
                    e = e16;
                    outputStream = outputStreamL;
                    outputStreamL = inputStream;
                    try {
                        m2.e("MicroMsg.AppBrand.ForceOpenAppNotify", "try download autoTestInjectJs appId:%s, name:%s, url:%s, failed, exception=%s", str2, str3, str, e);
                        wm5.d.a(outputStreamL);
                        wm5.d.a(outputStream);
                        runnable.run();
                    } catch (Throwable th6) {
                        th = th6;
                        wm5.d.a(outputStreamL);
                        wm5.d.a(outputStream);
                        runnable.run();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    outputStream = outputStreamL;
                    outputStreamL = inputStream;
                    wm5.d.a(outputStreamL);
                    wm5.d.a(outputStream);
                    runnable.run();
                    throw th;
                }
            }
            c0.c(str2, str3, string);
            wm5.d.a(inputStream);
            wm5.d.a(outputStreamL);
        } catch (Exception e17) {
            e = e17;
            outputStream = null;
        } catch (Throwable th8) {
            th = th8;
            outputStream = null;
        }
        runnable.run();
    }
}

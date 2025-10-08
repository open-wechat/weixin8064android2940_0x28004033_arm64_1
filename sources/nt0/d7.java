package nt0;

import android.net.Uri;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;

/* loaded from: classes13.dex */
public class d7 {

    /* renamed from: a, reason: collision with root package name */
    public z6 f314167a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f314168b;

    /* renamed from: c, reason: collision with root package name */
    public final String f314169c;

    /* renamed from: d, reason: collision with root package name */
    public final BlockingQueue f314170d = new ArrayBlockingQueue(80);

    /* renamed from: e, reason: collision with root package name */
    public b7 f314171e = null;

    /* renamed from: f, reason: collision with root package name */
    public a7 f314172f = null;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f314173g;

    public d7(boolean z16, String str) {
        this.f314167a = null;
        this.f314168b = false;
        this.f314169c = "";
        rg0.j1.i();
        this.f314173g = new y6(this, rg0.j1.e().a());
        this.f314167a = null;
        this.f314168b = z16;
        this.f314169c = str;
    }

    public static void a(d7 d7Var, long j16, long j17) {
        if (d7Var.f314168b) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(86L, j16, j17, false);
        }
    }

    public static String b(String str, int i16) {
        if (str == null) {
            return null;
        }
        String lowerCase = "";
        try {
            Uri uri = Uri.parse(str);
            if (uri != null && uri.getQueryParameter("wxtype") != null) {
                lowerCase = uri.getQueryParameter("wxtype").toLowerCase();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GetPicService", e16, "parse image type error: %s", e16.getMessage());
        }
        String str2 = (com.tencent.mm.sdk.platformtools.x8.K0(lowerCase) || !lowerCase.toLowerCase().contains("png")) ? str.toLowerCase().endsWith("gif") ? ".gif" : ResourcesUtils.JPG : ".png";
        if (rg0.j1.a()) {
            return py2.a.a() + "/reader_" + i16 + "_" + rj.k.g(str.getBytes()) + str2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetPicService", "genFileName, account not ready", null);
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(vj0.b.D() + "/imagecache");
        if (!r6Var.m()) {
            r6Var.H();
        }
        return r6Var.o() + "/reader_" + i16 + "_" + rj.k.g(str.getBytes()) + str2;
    }

    public String c(String str, int i16, int i17, String str2) {
        Future future;
        String strB = b(str, i16);
        try {
            if (com.tencent.mm.vfs.w6.k(strB)) {
                return strB;
            }
        } catch (Exception e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetPicService", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
        try {
            ((ArrayBlockingQueue) this.f314170d).add(new c7(this, str, strB, i17, str2));
            z6 z6Var = this.f314167a;
            if (z6Var != null) {
                Future future2 = z6Var.f314572g;
                if ((future2 == null || future2.isDone()) ? false : true) {
                    return null;
                }
            }
            z6 z6Var2 = this.f314167a;
            if (z6Var2 != null && (future = z6Var2.f314572g) != null) {
                future.cancel(false);
            }
            this.f314167a = new z6(this);
            ((rd5.t0) rd5.t0.f344539d).g(this.f314167a);
            return null;
        } catch (Exception e17) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetPicService", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e17));
            return null;
        }
    }
}

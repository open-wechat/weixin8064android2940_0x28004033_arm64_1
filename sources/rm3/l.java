package rm3;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.downloader.model.g1;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import gx.v1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;
import rd5.t0;
import rg0.j1;
import wq4.or4;
import wq4.rf5;
import wq4.rr4;

/* loaded from: classes9.dex */
public final class l implements u0, g1 {

    /* renamed from: n */
    public static final String f347127n;

    /* renamed from: o */
    public static final String f347128o;

    /* renamed from: d */
    public final boolean f347129d;

    /* renamed from: f */
    public Long f347131f;

    /* renamed from: m */
    public boolean f347135m;

    /* renamed from: e */
    public String f347130e = "";

    /* renamed from: g */
    public final qm3.a f347132g = new qm3.a();

    /* renamed from: h */
    public final ArrayList f347133h = new ArrayList();

    /* renamed from: i */
    public final ReentrantLock f347134i = new ReentrantLock();

    static {
        String str = g.f347117a;
        f347127n = "wechat_rtos_service";
        f347128o = g.f347117a;
    }

    public l(boolean z16) {
        this.f347129d = z16;
    }

    public final void a() {
        String strValueOf = String.valueOf(r4.G().getString("patch_id", ""));
        this.f347130e = strValueOf;
        m mVar = m.f347136a;
        String str = f347127n;
        String strA = mVar.a(str, strValueOf);
        String str2 = mVar.b(str, this.f347130e) + "config.json";
        m2.j("MicroMsg.Rtos.SoResCheckProcessor", "checkLocalResource patchId:" + this.f347130e + ", so:" + strA + ", config:" + str2, null);
        ((t0) t0.f344539d).g(new j(strA, str2, this));
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        Long l16 = this.f347131f;
        if (l16 != null && l16.longValue() == j16) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "onTaskFailed taskId:" + j16 + ", errCode" + i16, null);
            d(-4);
        }
    }

    public final void c() {
        m2.j("MicroMsg.Rtos.SoResCheckProcessor", "checkRemoteUpdateFail", null);
        if (this.f347129d) {
            e(-1);
        } else {
            a();
        }
    }

    public final void d(int i16) {
        m2.j("MicroMsg.Rtos.SoResCheckProcessor", "downloadFail. errorCode:" + i16, null);
        if (this.f347129d) {
            e(i16);
        } else {
            a();
        }
    }

    public final void e(int i16) {
        m2.j("MicroMsg.Rtos.SoResCheckProcessor", "onCheckCallback errorCode:%d", Integer.valueOf(i16));
        ReentrantLock reentrantLock = this.f347134i;
        reentrantLock.lock();
        j1.d().s(3899, this);
        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
        r0.i().s(this);
        qm3.a aVar = this.f347132g;
        aVar.f338134h = i16;
        m2.j("MicroMsg.Rtos.SoResCheckProcessor", "report " + aVar, null);
        g0.INSTANCE.c(26515, Integer.valueOf(aVar.f338127a), aVar.f338128b, Integer.valueOf(aVar.f338129c), Integer.valueOf(aVar.f338130d), Integer.valueOf(aVar.f338131e), Integer.valueOf(aVar.f338132f), aVar.f338133g, Integer.valueOf(aVar.f338134h), aVar.f338135i);
        ArrayList arrayList = this.f347133h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            o.f(next, "next(...)");
            ((mm3.g) next).a(i16);
        }
        arrayList.clear();
        this.f347135m = false;
        reentrantLock.unlock();
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        Long l16 = this.f347131f;
        if (l16 != null && l16.longValue() == j16) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "onTaskFinished taskId:" + j16 + ", savedFilePath" + str, null);
            ((t0) t0.f344539d).g(new k(this, str));
        }
    }

    public final void g(mm3.g gVar) {
        ReentrantLock reentrantLock = this.f347134i;
        reentrantLock.lock();
        if (this.f347135m) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "isChecking ignore add listener and check remote update.", null);
        } else {
            ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
            r0.i().a(this);
            j1.d().a(3899, this);
            this.f347130e = String.valueOf(r4.G().getString("patch_id", ""));
            qm3.a aVar = this.f347132g;
            aVar.getClass();
            String str = f347128o;
            o.g(str, "<set-?>");
            aVar.f338128b = str;
            String str2 = this.f347130e;
            o.g(str2, "<set-?>");
            aVar.f338135i = str2;
            boolean z16 = this.f347129d;
            aVar.f338127a = !z16 ? 1 : 0;
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "checkRemoteUpdate baseId:" + str + " patchId:" + this.f347130e + " scene:" + aVar.f338127a, null);
            eu.g0 g0Var = (eu.g0) n0.c(eu.g0.class);
            String str3 = this.f347130e;
            ((du.a) g0Var).getClass();
            j1.d().g(new f(str, str3, z16));
            this.f347135m = true;
        }
        if (gVar != null) {
            this.f347133h.add(gVar);
        }
        reentrantLock.unlock();
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
        Long l16 = this.f347131f;
        if (l16 != null && l16.longValue() == j16) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "onTaskMd5Checking taskId:" + j16, null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
        Long l16 = this.f347131f;
        if (l16 != null && l16.longValue() == j16) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "onTaskProgressChanged taskId:" + j16 + " recvLen:" + j17 + " totalLen:" + j18, null);
            int i16 = (int) ((j17 * ((long) 100)) / j18);
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "onCheckCallback process:%d", Integer.valueOf(i16));
            Iterator it = this.f347133h.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                o.f(next, "next(...)");
                ((mm3.g) next).b(i16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
        Long l16 = this.f347131f;
        if (l16 != null && l16.longValue() == j16) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "onTaskResumed taskId:" + j16, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        String Url;
        if (!(n1Var instanceof e)) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "ignore other check scene", null);
            return;
        }
        qm3.a aVar = this.f347132g;
        aVar.f338129c = i16;
        aVar.f338130d = i17;
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "check fail", null);
            c();
            return;
        }
        m2.j("MicroMsg.Rtos.SoResCheckProcessor", "check so cgi success", null);
        or4 or4Var = (or4) ((f) ((e) n1Var)).f275086d.f66621b.f66604a;
        rr4 rr4Var = or4Var.f406751d;
        aVar.f338132f = or4Var.f406756i;
        String str2 = str == null ? "" : str;
        aVar.getClass();
        aVar.f338133g = str2;
        if (rr4Var == null) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "check error code:" + or4Var.f406756i + ", error msg:" + str, null);
            c();
            return;
        }
        int i18 = rr4Var.f409236e;
        aVar.f338131e = i18;
        if (i18 != 1) {
            if (i18 == 2) {
                rf5 rf5Var = rr4Var.f409240i;
                if (rf5Var == null || (Url = rf5Var.f409026f) == null) {
                    m2.j("MicroMsg.Rtos.SoResCheckProcessor", "node url is null.", null);
                    c();
                    return;
                }
                o.f(Url, "Url");
                String MD5 = rr4Var.f409240i.f409024d;
                o.f(MD5, "MD5");
                m2.j("MicroMsg.Rtos.SoResCheckProcessor", "checkRemoteUpdateSuccessAndStartDownload and start download:".concat(Url), null);
                com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
                t0Var.f91787a = Url;
                m mVar = m.f347136a;
                String soName = f347127n;
                o.g(soName, "soName");
                t0Var.f91790d = ShareConstants.SO_PATH + soName + ".so";
                t0Var.f91791e = MD5;
                t0Var.f91795i = false;
                t0Var.f91797k = true;
                t0Var.f91792f = 2;
                t0Var.f91796j = false;
                ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                this.f347131f = Long.valueOf(r0.i().b(t0Var));
                return;
            }
            if (i18 != 3 && i18 != 4) {
                m2.j("MicroMsg.Rtos.SoResCheckProcessor", "unknown state: " + rr4Var.f409236e, null);
                c();
                return;
            }
        }
        m2.j("MicroMsg.Rtos.SoResCheckProcessor", "node state: " + rr4Var.f409236e, null);
        c();
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        Long l16 = this.f347131f;
        if (l16 != null && l16.longValue() == j16) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "onTaskPaused taskId:" + j16, null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        Long l16 = this.f347131f;
        if (l16 != null && l16.longValue() == j16) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "onTaskStarted taskId:" + j16 + ", savedFilePath" + str, null);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        Long l16 = this.f347131f;
        if (l16 != null && l16.longValue() == j16) {
            m2.j("MicroMsg.Rtos.SoResCheckProcessor", "onTaskRemoved taskId:" + j16, null);
        }
    }
}

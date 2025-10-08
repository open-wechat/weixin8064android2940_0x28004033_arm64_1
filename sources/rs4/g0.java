package rs4;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import java.io.File;
import wq4.yf5;

/* loaded from: classes11.dex */
public class g0 extends com.tencent.mm.sandbox.monitor.l {

    /* renamed from: g */
    public final String[] f349268g;

    /* renamed from: h */
    public f0 f349269h;

    /* renamed from: i */
    public ps4.b f349270i;

    /* renamed from: j */
    public int f349271j;

    /* renamed from: k */
    public final boolean f349272k;

    /* renamed from: l */
    public final String f349273l;

    /* renamed from: m */
    public final String f349274m;

    /* renamed from: n */
    public boolean f349275n;

    /* renamed from: o */
    public final q3 f349276o;

    /* renamed from: p */
    public final ps4.b f349277p;

    public g0(int i16, String str, int i17, String[] strArr, boolean z16) {
        super(i16, str, i17, z16);
        this.f349269h = null;
        this.f349271j = 0;
        this.f349272k = false;
        this.f349275n = false;
        this.f349276o = new a0(this);
        this.f349277p = new c0(this);
        this.f349268g = strArr;
    }

    public static void e(g0 g0Var, yf5 yf5Var) {
        g0Var.getClass();
        try {
            ot4.d.b(new b0(g0Var, yf5Var), "NetSceneGetUpdatePackFromCDN_genApk");
        } catch (Exception e16) {
            m2.e("MicroMsg.NetSceneGetUpdatePackFromCDN", "exception in genNewAPKInNewThread()", null);
            m2.n("MicroMsg.NetSceneGetUpdatePackFromCDN", e16, "", new Object[0]);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.arg1 = 3;
            messageObtain.obj = yf5Var;
            g0Var.f349276o.sendMessage(messageObtain);
        }
    }

    @Override // ps4.c
    public void a(ps4.b bVar) {
        this.f349270i = bVar;
        if (!eo.m.c().equals("mounted")) {
            m2.e("MicroMsg.NetSceneGetUpdatePackFromCDN", "SDCard not available.", null);
            bVar.d(-1, -1, null);
            return;
        }
        if (this.f349275n) {
            m2.e("MicroMsg.NetSceneGetUpdatePackFromCDN", "netscene had been canceled.", null);
            bVar.d(-1, -1, null);
            return;
        }
        int length = 0;
        boolean z16 = this.f181819e ? !w4.y(a3.f181960a) : false;
        boolean z17 = this.f349272k;
        String[] strArr = this.f349268g;
        if (z16 || f() >= strArr.length) {
            m2.e("MicroMsg.NetSceneGetUpdatePackFromCDN", "exceed max download url. url count = " + strArr.length, null);
            if (z17) {
                bVar.d(1, -1, null);
                return;
            } else {
                bVar.d(-1, -1, null);
                return;
            }
        }
        if (!eo.i.c(this.f181816b)) {
            m2.e("MicroMsg.NetSceneGetUpdatePackFromCDN", "SDCard full", null);
            if (z17) {
                bVar.d(13, -1, null);
                return;
            } else {
                bVar.d(-1, -1, null);
                return;
            }
        }
        int i16 = this.f181816b;
        String strD = d();
        if (strD != null) {
            File file = new File(strD);
            if (file.exists()) {
                length = (int) file.length();
            }
        }
        f0 f0Var = new f0(this, i16, length, this.f349277p);
        this.f349269h = f0Var;
        f0Var.execute(strArr[f()]);
    }

    @Override // com.tencent.mm.sandbox.monitor.l
    public String b() {
        boolean z16 = this.f349272k;
        String str = com.tencent.mm.sandbox.monitor.l.f181814f;
        if (z16) {
            return str + this.f349274m + ".apk";
        }
        return str + this.f181818d + ".apk";
    }

    @Override // ps4.c
    public void cancel() {
        this.f349275n = true;
        f0 f0Var = this.f349269h;
        if (f0Var == null || f0Var.isCancelled()) {
            return;
        }
        this.f349269h.cancel(true);
    }

    @Override // com.tencent.mm.sandbox.monitor.l
    public String d() {
        if (!this.f349272k) {
            return super.d();
        }
        return com.tencent.mm.sandbox.monitor.l.f181814f + this.f349273l + ".temp";
    }

    public final int f() {
        m2.j("MicroMsg.NetSceneGetUpdatePackFromCDN", "requestCount=" + this.f349271j + ", curLinkIdx = " + (this.f349271j / 5), null);
        return this.f349271j / 5;
    }

    public g0(int i16, String str, int i17, String str2, String str3, String str4, boolean z16) {
        super(i16, str, i17, z16);
        this.f349269h = null;
        this.f349271j = 0;
        this.f349272k = false;
        this.f349275n = false;
        this.f349276o = new a0(this);
        this.f349277p = new c0(this);
        this.f349268g = new String[]{str2};
        this.f349272k = true;
        this.f349273l = str3;
        this.f349274m = str4;
    }
}

package rs4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.File;
import wq4.yf5;

/* loaded from: classes11.dex */
public class c0 implements ps4.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f349249a;

    public c0(g0 g0Var) {
        this.f349249a = g0Var;
    }

    @Override // ps4.b
    public void a(int i16, int i17) {
        this.f349249a.f349270i.a(i16, i17);
    }

    @Override // ps4.a
    public void b(long j16) {
        this.f349249a.f349270i.b(j16);
    }

    @Override // ps4.a
    public void c(long j16) {
        this.f349249a.f349270i.c(j16);
    }

    @Override // ps4.b
    public void d(int i16, int i17, yf5 yf5Var) {
        int length;
        g0 g0Var = this.f349249a;
        if (i16 != 0) {
            m2.e("MicroMsg.NetSceneGetUpdatePackFromCDN", "scene error. netRet=" + i16, null);
            if (i16 == -2) {
                w6.h(g0Var.d());
            }
            g0Var.f349271j++;
            g0Var.a(g0Var.f349270i);
            return;
        }
        m2.j("MicroMsg.NetSceneGetUpdatePackFromCDN", "scene success", null);
        try {
            String strD = g0Var.d();
            String str = g0Var.f181818d;
            if (strD != null) {
                File file = new File(strD);
                length = !file.exists() ? 0 : (int) file.length();
            }
            if (length < g0Var.f181816b) {
                m2.j("MicroMsg.NetSceneGetUpdatePackFromCDN", "scene continue;", null);
                g0Var.a(g0Var.f349270i);
                return;
            }
            if (g0Var.f349272k) {
                if (g0Var.f349273l.equalsIgnoreCase(h0.a(g0Var.d()))) {
                    g0.e(g0Var, yf5Var);
                    return;
                }
                m2.e("MicroMsg.NetSceneGetUpdatePackFromCDN", "pack md5 check error", null);
                w6.h(g0Var.d());
                g0Var.f349270i.d(2, -1, yf5Var);
                return;
            }
            if (!str.equalsIgnoreCase(h0.a(g0Var.d()))) {
                m2.e("MicroMsg.NetSceneGetUpdatePackFromCDN", "update pack check error", null);
                w6.h(g0Var.d());
                g0Var.f349270i.d(-1, -1, yf5Var);
                return;
            }
            h0.b(com.tencent.mm.sandbox.monitor.l.f181814f, str + ".temp", str + ".apk");
            g0Var.f349270i.d(200, 0, yf5Var);
        } catch (Exception e16) {
            m2.e("MicroMsg.NetSceneGetUpdatePackFromCDN", "error occured during pack processing", null);
            m2.n("MicroMsg.NetSceneGetUpdatePackFromCDN", e16, "", new Object[0]);
            g0Var.f349270i.d(-1, -1, yf5Var);
        }
    }
}

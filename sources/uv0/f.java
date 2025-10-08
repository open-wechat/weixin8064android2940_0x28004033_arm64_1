package uv0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import wk.h0;

/* loaded from: classes10.dex */
public class f implements k6 {

    /* renamed from: d */
    public String f376201d = null;

    /* renamed from: e */
    public final BlockingQueue f376202e = new ArrayBlockingQueue(1024);

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        bl.g gVar = new bl.g();
        String strA = c.a();
        try {
            m2.j("MicroMsg.SpeexEncoderWorker", "path " + strA, null);
            z7 z7VarA = z7.a(strA);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = a3.f199467a;
            z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            gVar.b(strA + this.f376201d + ".temp");
            while (true) {
                ArrayBlockingQueue arrayBlockingQueue = (ArrayBlockingQueue) this.f376202e;
                if (arrayBlockingQueue.size() <= 0) {
                    break;
                }
                h0 h0Var = (h0) arrayBlockingQueue.poll();
                if (h0Var.f392575a != null && h0Var.f392576b > 0) {
                    gVar.a(h0Var, 0);
                }
            }
            gVar.d();
            try {
                z7 z7VarA2 = z7.a(strA + this.f376201d + ".temp");
                String str2 = z7VarA2.f199965f;
                if (str2 != null) {
                    String strK2 = e8.k(str2, false, false);
                    if (!str2.equals(strK2)) {
                        z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                    }
                }
                z7 z7VarA3 = z7.a(strA + this.f376201d + ".spx");
                String str3 = z7VarA3.f199965f;
                if (str3 != null) {
                    String strK3 = e8.k(str3, false, false);
                    if (!str3.equals(strK3)) {
                        z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
                    }
                }
                b3 b3Var2 = a3.f199467a;
                z2 z2VarO3 = b3Var2.o(z7VarA2, null);
                z2 z2VarO4 = b3Var2.o(z7VarA3, null);
                if (z2VarO3.a() && z2VarO4.a()) {
                    try {
                        z2VarO4.f199952a.v(z2VarO4.f199953b, z2VarO3.f199952a, z2VarO3.f199953b);
                    } catch (IOException unused) {
                    }
                }
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.SpeexEncoderWorker", "exception:%s", c4.c(e16));
            }
            o.b().c();
            return true;
        } catch (Exception e17) {
            m2.e("MicroMsg.SpeexEncoderWorker", "filename open failed, ", e17);
            return true;
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        return false;
    }

    public boolean c(int i16, int i17, int i18) {
        m2.j("MicroMsg.SpeexEncoderWorker", "init ", null);
        ((ArrayBlockingQueue) this.f376202e).clear();
        int i19 = h.f376216g;
        this.f376201d = String.format("%s%d_%d_%d_%d", i19 != 1 ? i19 != 2 ? "single_" : "app_" : "chatroom_", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(System.currentTimeMillis()));
        return true;
    }
}

package dz;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a f217042d;

    public b(a aVar) {
        this.f217042d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        boolean z16;
        if (1 == ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_delete_egg_spring_media, 0)) {
            m2.j("MicroMsg.EggSpringFeatureService", "clear useless media.", null);
            w6.f(a.f217037e);
            w6.f(a.f217038f);
            return;
        }
        this.f217042d.getClass();
        String str = a.f217039g;
        try {
            InputStream inputStreamOpen = a3.f181960a.getAssets().open("innerLuckyBag.wxam");
            try {
                r6 r6Var = new r6(z7.a(str));
                if (!r6Var.m()) {
                    r6Var.r().H();
                    try {
                        OutputStream outputStreamI = w6.I(r6Var);
                        try {
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i16 = inputStreamOpen.read(bArr);
                                    if (i16 == -1) {
                                        break;
                                    } else {
                                        outputStreamI.write(bArr, 0, i16);
                                    }
                                }
                                z16 = true;
                            } catch (IOException e16) {
                                m2.n("MicroMsg.EggSpringFeatureService", e16, "copy err!!!", new Object[0]);
                                z16 = false;
                            }
                            if (outputStreamI != null) {
                                outputStreamI.close();
                            }
                        } catch (Throwable th6) {
                            if (outputStreamI != null) {
                                try {
                                    outputStreamI.close();
                                } catch (Throwable th7) {
                                    th6.addSuppressed(th7);
                                }
                            }
                            throw th6;
                        }
                    } catch (IOException e17) {
                        m2.n("MicroMsg.EggSpringFeatureService", e17, "open dst err!!!", new Object[0]);
                        z16 = false;
                    }
                    if (!z16) {
                        w6.h(str);
                    }
                    m2.j("MicroMsg.EggSpringFeatureService", "copy result!!![%s].", Boolean.valueOf(z16));
                    if (inputStreamOpen == null) {
                        return;
                    }
                } else if (inputStreamOpen == null) {
                    return;
                }
                inputStreamOpen.close();
            } finally {
            }
        } catch (IOException e18) {
            m2.n("MicroMsg.EggSpringFeatureService", e18, "open loading_lucky_bag file err!!!", new Object[0]);
        }
    }
}

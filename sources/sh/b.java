package sh;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.tencent.matrix.openglleak.hook.OpenGLHook;
import com.tencent.matrix.openglleak.utils.EGLHelper;
import com.tencent.mm.matrix.b0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import vi.j;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IBinder f356088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f356089e;

    public b(c cVar, IBinder iBinder) {
        this.f356089e = cVar;
        this.f356088d = iBinder;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    @Override // java.lang.Runnable
    public void run() {
        com.tencent.matrix.openglleak.detector.c aVar;
        String str;
        String str2;
        com.tencent.matrix.openglleak.detector.c cVar;
        d dVar = this.f356089e.f356090d;
        dVar.getClass();
        ?? r36 = "destory test process";
        String str3 = "";
        j.b("matrix.OpenglLeakPlugin", "onServiceConnected", new Object[0]);
        if (dVar.f356093i) {
            return;
        }
        int i16 = com.tencent.matrix.openglleak.detector.b.f34332d;
        IBinder iBinder = this.f356088d;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.matrix.openglleak.detector.IOpenglIndexDetector");
            aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof com.tencent.matrix.openglleak.detector.c)) ? new com.tencent.matrix.openglleak.detector.a(iBinder) : (com.tencent.matrix.openglleak.detector.c) iInterfaceQueryLocalInterface;
        }
        try {
            Map mapOg = aVar.og();
            if (mapOg == null) {
                j.b("matrix.OpenglLeakPlugin", "indexMap null", new Object[0]);
                try {
                    dVar.f356093i = true;
                    j.c("matrix.OpenglLeakPlugin", "destory test process", new Object[0]);
                    aVar.kh();
                    r36 = r36;
                } catch (RemoteException e16) {
                    j.d("matrix.OpenglLeakPlugin", e16, "", new Object[0]);
                    r36 = r36;
                }
            } else {
                try {
                    j.b("matrix.OpenglLeakPlugin", "indexMap:" + mapOg, new Object[0]);
                    EGLHelper.a();
                    j.b("matrix.OpenglLeakPlugin", "init env", new Object[0]);
                    str3 = "glTexImage2D";
                    cVar = aVar;
                    try {
                        try {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        str = "destory test process";
                    }
                    try {
                        int iIntValue = ((Integer) mapOg.get("glGenTextures")).intValue() * ((Integer) mapOg.get("glDeleteTextures")).intValue() * ((Integer) mapOg.get("glGenBuffers")).intValue() * ((Integer) mapOg.get("glDeleteBuffers")).intValue() * ((Integer) mapOg.get("glGenFramebuffers")).intValue() * ((Integer) mapOg.get("glDeleteFramebuffers")).intValue() * ((Integer) mapOg.get("glGenRenderbuffers")).intValue() * ((Integer) mapOg.get("glDeleteRenderbuffers")).intValue() * ((Integer) mapOg.get(str3)).intValue() * ((Integer) mapOg.get("glBindTexture")).intValue() * ((Integer) mapOg.get("glBindBuffer")).intValue() * ((Integer) mapOg.get("glBindFramebuffer")).intValue() * ((Integer) mapOg.get("glBindRenderbuffer")).intValue() * ((Integer) mapOg.get("glTexImage3D")).intValue() * ((Integer) mapOg.get("glRenderbufferStorage")).intValue() * ((Integer) mapOg.get("glBufferData")).intValue();
                        aVar = null;
                        j.b("matrix.OpenglLeakPlugin", "hookResult = " + iIntValue, new Object[0]);
                        if (iIntValue != 0) {
                            e eVar = d.f356091m;
                            if (eVar != null) {
                                ((b0) eVar).a();
                            }
                        } else if (d.f356091m != null) {
                            g0.INSTANCE.B(1403L, 39L, 1L);
                            m2.e("OpenglLeakPlugin.TAG", "onHookFail call & report", null);
                        }
                        j.c("matrix.OpenglLeakPlugin", "hook genTexture = %s", Boolean.valueOf(OpenGLHook.getInstance().hook("glGenTextures", ((Integer) mapOg.get("glGenTextures")).intValue())));
                        OpenGLHook.getInstance().hook("glDeleteTextures", ((Integer) mapOg.get("glDeleteTextures")).intValue());
                        OpenGLHook.getInstance().hook("glGenBuffers", ((Integer) mapOg.get("glGenBuffers")).intValue());
                        OpenGLHook.getInstance().hook("glDeleteBuffers", ((Integer) mapOg.get("glDeleteBuffers")).intValue());
                        OpenGLHook.getInstance().hook("glGenFramebuffers", ((Integer) mapOg.get("glGenFramebuffers")).intValue());
                        OpenGLHook.getInstance().hook("glDeleteFramebuffers", ((Integer) mapOg.get("glDeleteFramebuffers")).intValue());
                        OpenGLHook.getInstance().hook("glGenRenderbuffers", ((Integer) mapOg.get("glGenRenderbuffers")).intValue());
                        OpenGLHook.getInstance().hook("glDeleteRenderbuffers", ((Integer) mapOg.get("glDeleteRenderbuffers")).intValue());
                        OpenGLHook.getInstance().hook(str3, ((Integer) mapOg.get(str3)).intValue());
                        OpenGLHook.getInstance().hook("glTexImage3D", ((Integer) mapOg.get("glTexImage3D")).intValue());
                        OpenGLHook.getInstance().hook("glBindTexture", ((Integer) mapOg.get("glBindTexture")).intValue());
                        OpenGLHook.getInstance().hook("glBindBuffer", ((Integer) mapOg.get("glBindBuffer")).intValue());
                        OpenGLHook.getInstance().hook("glBindRenderbuffer", ((Integer) mapOg.get("glBindRenderbuffer")).intValue());
                        OpenGLHook.getInstance().hook("glBufferData", ((Integer) mapOg.get("glBufferData")).intValue());
                        OpenGLHook.getInstance().hook("glRenderbufferStorage", ((Integer) mapOg.get("glRenderbufferStorage")).intValue());
                        j.b("matrix.OpenglLeakPlugin", "hook finish", new Object[0]);
                        dVar = dVar;
                        r36 = 1;
                        try {
                            dVar.f356093i = true;
                            j.c("matrix.OpenglLeakPlugin", "destory test process", new Object[0]);
                            cVar.kh();
                        } catch (RemoteException e17) {
                            String str4 = "";
                            j.d("matrix.OpenglLeakPlugin", e17, str4, new Object[0]);
                            r36 = str4;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        dVar = dVar;
                        str = "destory test process";
                        str2 = "";
                        try {
                            j.d("matrix.OpenglLeakPlugin", th, str2, new Object[0]);
                            try {
                                dVar.f356093i = true;
                                j.c("matrix.OpenglLeakPlugin", str, new Object[0]);
                                cVar.kh();
                            } catch (RemoteException e18) {
                                j.d("matrix.OpenglLeakPlugin", e18, str2, new Object[0]);
                            }
                        } catch (Throwable th9) {
                            try {
                                dVar.f356093i = true;
                                j.c("matrix.OpenglLeakPlugin", str, new Object[0]);
                                cVar.kh();
                                throw th9;
                            } catch (RemoteException e19) {
                                j.d("matrix.OpenglLeakPlugin", e19, str2, new Object[0]);
                                throw th9;
                            }
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                    str = "destory test process";
                    cVar = aVar;
                }
            }
        } catch (Throwable th11) {
            th = th11;
            str = r36;
            str2 = str3;
            cVar = aVar;
        }
    }
}

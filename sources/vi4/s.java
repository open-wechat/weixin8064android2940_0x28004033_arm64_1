package vi4;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.plugin.webview.core.r1;
import com.tencent.mm.plugin.webview.webcompt.j1;
import com.tencent.mm.sdk.platformtools.a3;
import gg5.w3;

@cv4.b
/* loaded from: classes6.dex */
public class s extends bv4.w {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        ih4.i iVar = ih4.i.f270105a;
        ((rd5.t0) rd5.t0.f344539d).k(ih4.c.f270099d, 10000L, "WebCanvasPackageDownManager");
        ih4.z.f270130a.c(false);
        so4.b.b(new j1(), "//webcompt");
        so4.b.b(new r1(), "//webview");
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        yn1.c cVar;
        super.onCreate(context);
        vg0.b bVarA = rg0.j1.p().a();
        if (!bVarA.a()) {
            bVarA.b(":tools");
        }
        if (a3.v()) {
            ((zv.a) ((aw.e) bv4.n0.c(aw.e.class))).getClass();
            synchronized (yn1.c.class) {
                if (yn1.c.f437909c == null) {
                    yn1.c.f437909c = new yn1.c();
                }
                qn1.d.e();
                cVar = yn1.c.f437909c;
            }
            w3.f("WXFileDownloaderBridge", "setFileDownloaderProxy:" + cVar);
            xf5.c.f423208b = cVar;
            r rVar = new r(new q(this));
            if (Looper.myLooper() == Looper.getMainLooper()) {
                rVar.run();
            } else {
                new Handler(Looper.getMainLooper()).post(rVar);
            }
        }
    }
}

package wn3;

import android.os.Bundle;
import com.tencent.mm.plugin.scanner.view.s;
import com.tencent.scanlib.ui.ScanView;
import java.io.UnsupportedEncodingException;
import kotlin.jvm.internal.o;
import xn3.d0;
import xn3.q;
import xn3.w;

/* loaded from: classes13.dex */
public final class l extends j {

    /* renamed from: g, reason: collision with root package name */
    public final g f394019g;

    /* renamed from: h, reason: collision with root package name */
    public final w f394020h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f394021i;

    public l(String session, int i16, int i17, boolean z16, ScanView scanView, f uiCallback, s loadingViewModel, q aiImageHandleCallback) {
        o.g(session, "session");
        o.g(scanView, "scanView");
        o.g(uiCallback, "uiCallback");
        o.g(loadingViewModel, "loadingViewModel");
        o.g(aiImageHandleCallback, "aiImageHandleCallback");
        this.f394019g = new g(session, i16, i17, z16, scanView, uiCallback, loadingViewModel);
        this.f394020h = new w(aiImageHandleCallback);
    }

    @Override // wn3.d
    public void b(long j16, Object obj) throws UnsupportedEncodingException {
        w wVar;
        k kVar = (k) obj;
        if (this.f394021i) {
            return;
        }
        if (kVar != null && kVar.f394017a == 1) {
            Object obj2 = kVar.f394018b;
            if (obj2 instanceof Bundle) {
                g gVar = this.f394019g;
                if (gVar != null) {
                    gVar.b(j16, (Bundle) obj2);
                    return;
                }
                return;
            }
        }
        if (kVar != null && kVar.f394017a == 2) {
            Object obj3 = kVar.f394018b;
            if (!(obj3 instanceof d0) || (wVar = this.f394020h) == null) {
                return;
            }
            wVar.b(j16, (d0) obj3);
        }
    }

    @Override // wn3.j
    public void c(long j16, boolean z16) {
    }

    @Override // wn3.d
    public void destroy() {
        this.f394021i = true;
        g gVar = this.f394019g;
        if (gVar != null) {
            gVar.destroy();
        }
        w wVar = this.f394020h;
        if (wVar != null) {
            wVar.destroy();
        }
    }
}

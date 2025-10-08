package wn3;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.scanner.model.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.scanlib.ui.ScanView;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes10.dex */
public final class c extends j implements h, u0 {

    /* renamed from: g, reason: collision with root package name */
    public b f394004g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.plugin.scanner.model.c f394005h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.scanner.model.g f394006i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.plugin.scanner.model.g f394007m;

    public c(int i16, ScanView scanView, i uiCallback, b scanCallback) {
        o.g(scanView, "scanView");
        o.g(uiCallback, "uiCallback");
        o.g(scanCallback, "scanCallback");
        this.f394014d = scanView;
        this.f394015e = uiCallback;
        this.f394016f = scanView.getContext();
        this.f394004g = scanCallback;
        this.f394005h = new a(this);
        j1.d().a(2580, this);
    }

    @Override // wn3.h
    public void a(int i16, Bundle bundle) {
        ScanView scanView;
        m2.j("MicroMsg.AiImageHandler", "notify Event: %d", Integer.valueOf(i16));
        if (i16 == 1 || i16 == 2) {
            ScanView scanView2 = this.f394014d;
            if (scanView2 != null) {
                scanView2.f();
                return;
            }
            return;
        }
        if (i16 != 3) {
            if (i16 == 5 && (scanView = this.f394014d) != null) {
                scanView.e();
                return;
            }
            return;
        }
        i iVar = this.f394015e;
        if (iVar != null) {
            iVar.x();
        }
    }

    @Override // wn3.d
    public void b(long j16, Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            return;
        }
        int i16 = bundle.getInt("scan_source", 0);
        com.tencent.mm.plugin.scanner.model.c cVar = this.f394005h;
        if (i16 == 1) {
            if (this.f394007m == null) {
                this.f394007m = new com.tencent.mm.plugin.scanner.model.g(i16, cVar);
            }
            com.tencent.mm.plugin.scanner.model.g gVar = this.f394007m;
            if (gVar != null) {
                gVar.f149540f = null;
            }
            if (gVar != null) {
                gVar.d(j16, bundle);
                return;
            }
            return;
        }
        if (i16 != 2) {
            return;
        }
        if (this.f394006i == null) {
            this.f394006i = new com.tencent.mm.plugin.scanner.model.g(i16, cVar);
        }
        com.tencent.mm.plugin.scanner.model.g gVar2 = this.f394006i;
        if (gVar2 != null) {
            gVar2.f149540f = null;
        }
        if (gVar2 != null) {
            gVar2.d(j16, bundle);
        }
    }

    @Override // wn3.j
    public void c(long j16, boolean z16) {
        com.tencent.mm.plugin.scanner.model.g gVar = this.f394007m;
        if (gVar != null) {
            gVar.c(j16, z16);
        }
        com.tencent.mm.plugin.scanner.model.g gVar2 = this.f394006i;
        if (gVar2 != null) {
            gVar2.c(j16, z16);
        }
    }

    @Override // wn3.d
    public void destroy() {
        this.f394016f = null;
        this.f394014d = null;
        this.f394015e = null;
        this.f394004g = null;
        j1.d().s(2580, this);
        com.tencent.mm.plugin.scanner.model.g gVar = this.f394006i;
        if (gVar != null) {
            m2.j("MicroMsg.AiScanImageUploader", "release", null);
            gVar.f149539e = null;
        }
        com.tencent.mm.plugin.scanner.model.g gVar2 = this.f394007m;
        if (gVar2 != null) {
            m2.j("MicroMsg.AiScanImageUploader", "release", null);
            gVar2.f149539e = null;
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        com.tencent.mm.plugin.scanner.model.g gVar;
        Object[] objArr = new Object[4];
        boolean z16 = false;
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = str;
        objArr[3] = n1Var != null ? Integer.valueOf(n1Var.getType()) : null;
        m2.j("MicroMsg.AiImageHandler", "AiScanImage onSceneEnd errType %d, errCode %d, errMsg %s, scene type: %s", objArr);
        if (n1Var != null && n1Var.getType() == 2580) {
            z16 = true;
        }
        if (z16) {
            int i18 = n1Var instanceof z ? ((z) n1Var).f149788f : -1;
            if (i18 != 1) {
                if (i18 == 2 && (gVar = this.f394006i) != null) {
                    gVar.f(i16, i17, str, n1Var);
                    return;
                }
                return;
            }
            com.tencent.mm.plugin.scanner.model.g gVar2 = this.f394007m;
            if (gVar2 != null) {
                gVar2.f(i16, i17, str, n1Var);
            }
        }
    }
}

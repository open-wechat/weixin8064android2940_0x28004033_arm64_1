package vh4;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gj4.y2;
import r90.u3;
import r90.v3;

/* loaded from: classes4.dex */
public final class d0 implements u3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f381824a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f381825b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f381826c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f381827d;

    public d0(gj4.j jVar, y2 y2Var, String str, String str2) {
        this.f381824a = jVar;
        this.f381825b = y2Var;
        this.f381826c = str;
        this.f381827d = str2;
    }

    public final void a(String str, boolean z16, String str2, Bundle bundle) {
        try {
            m2.j("MicroMsg.WebSearch.StartAdQRScanJSApi", "onClickDirect qr onFinish, isSuccess is " + z16 + ", errMsg is " + str2 + ", url is " + str, null);
            y2 y2Var = this.f381825b;
            gj4.j jVar = this.f381824a;
            if (z16) {
                jVar.f247399d.c(y2Var.f247558c, "startAdQRScan:ok", null);
            } else {
                if (x8.D0(str2, "inValid QRCode")) {
                    jVar.f247399d.c(y2Var.f247558c, "startAdQRScan:failed. QR Type error", null);
                    return;
                }
                ((q90.l) ((v3) n0.c(v3.class))).aa(this.f381826c, 3, this.f381827d, bundle != null ? bundle.getInt("qr_url_type_key") : 0);
                jVar.f247399d.c(y2Var.f247558c, "startAdQRScan:failed", null);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebSearch.StartAdQRScanJSApi", "onFinish, exp is " + th6, null);
        }
    }
}

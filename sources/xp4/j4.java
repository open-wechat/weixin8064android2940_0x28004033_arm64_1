package xp4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;
import tq4.rf;

/* loaded from: classes6.dex */
public class j4 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Context f426013d;

    /* renamed from: e */
    public String f426014e;

    /* renamed from: f */
    public q20.k f426015f;

    /* renamed from: g */
    public com.tencent.mm.ui.widget.dialog.r3 f426016g;

    /* renamed from: h */
    public final com.tencent.mm.sdk.platformtools.e4 f426017h = new com.tencent.mm.sdk.platformtools.e4(new i4(this), false);

    public j4(Context context) {
        this.f426013d = context;
    }

    public void a(String str) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ViewQZone", "go fail, qqNum is null", null);
            return;
        }
        this.f426014e = str;
        String str2 = (String) n8.b().q().l(46, null);
        String str3 = (String) n8.b().q().l(72, null);
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ViewQZone", "get a2key:[%s], get new a2key:[%s]", str2, str3);
        if (x8.K0(str2) && x8.K0(str3)) {
            b(str);
            return;
        }
        n8.e().a(233, this);
        q20.j jVar = (q20.j) bv4.n0.c(q20.j.class);
        int iB = rj.v.b(str);
        int iA = rf.a();
        ((p20.u) jVar).getClass();
        this.f426015f = new com.tencent.mm.modelsimple.j0(iB, iA);
        n8.e().g((com.tencent.mm.modelbase.n1) this.f426015f);
        this.f426017h.c(3000L, 3000L);
    }

    public final void b(String str) {
        Intent intent = new Intent();
        Context context = this.f426013d;
        intent.putExtra("rawUrl", context.getString(R.string.bg7, str));
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        intent.putExtra("neverGetA8Key", true);
        oq4.l.j(context, "webview", ".ui.tools.ContactQZoneWebView", intent, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        this.f426017h.d();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f426016g;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        n8.e().s(233, this);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ViewQZone", "getA8Key fail, errType = " + i16 + ", errCode = " + i17, null);
            b(this.f426014e);
            return;
        }
        com.tencent.mm.modelsimple.j0 j0Var = (com.tencent.mm.modelsimple.j0) ((q20.k) n1Var);
        String strS = j0Var.S();
        if (strS == null || strS.length() == 0) {
            b(this.f426014e);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strS);
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("geta8key_session_id", j0Var.Q());
        oq4.l.j(this.f426013d, "webview", ".ui.tools.ContactQZoneWebView", intent, null);
    }
}

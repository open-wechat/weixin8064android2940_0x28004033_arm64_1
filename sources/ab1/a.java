package ab1;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.a3;
import j11.w0;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f2140d;

    public a(b bVar, Intent intent) {
        this.f2140d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String stringExtra = this.f2140d.getStringExtra("extra_item");
        bb1.b bVar = (bb1.b) h9.Ma(bb1.b.class);
        if (stringExtra == null || bVar == null) {
            return;
        }
        bVar.getClass();
        bb1.a aVar = new bb1.a();
        aVar.field_token = stringExtra;
        if (!bVar.get(aVar, "token") || (str = aVar.field_token) == null || !str.equals(stringExtra)) {
            aVar = null;
        }
        if (aVar == null) {
            return;
        }
        w0 w0Var = new w0();
        w0Var.f275952b = aVar.field_appid;
        w0Var.f275950a = aVar.field_username;
        w0Var.f275954c = aVar.field_versionType;
        w0Var.f275956d = aVar.field_appVersion;
        w0Var.f275967k = 1223;
        b5 b5Var = (b5) n0.c(b5.class);
        if (b5Var != null) {
            ((oc) b5Var).Ia(a3.f181960a, w0Var);
        }
    }
}

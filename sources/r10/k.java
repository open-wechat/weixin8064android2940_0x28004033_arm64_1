package r10;

import a31.n;
import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import es2.z;
import iw1.c0;
import iw1.e0;

@cv4.b
/* loaded from: classes9.dex */
public class k extends w implements s10.j, s10.i {

    /* renamed from: d, reason: collision with root package name */
    public boolean f341375d = false;

    public String aa(js2.g gVar) {
        if (gVar == null || !(gVar instanceof im4.f)) {
            return "";
        }
        op.d dVar = ((im4.f) gVar).f271082r;
        String str = dVar != null ? dVar.f321257b : null;
        return "{\"shopAppId\":\"" + (str != null ? str : "") + "\";\"shopLabelId\":" + (dVar != null ? dVar.f321263h : 0) + '}';
    }

    public void da() {
        a31.h hVar = new a31.h();
        ((d0) ((z) n0.c(z.class))).cb(hVar);
        hVar.create();
        a31.g gVar = new a31.g();
        ((d0) ((z) n0.c(z.class))).hb(7, gVar);
        gVar.f();
        ((d0) ((z) n0.c(z.class))).Ta(new n());
        ((d0) ((z) n0.c(z.class))).Ta(new a31.l());
    }

    public void fa() {
        im4.i iVar = new im4.i();
        ((d0) ((z) n0.c(z.class))).cb(iVar);
        iVar.create();
        im4.c cVar = new im4.c();
        ((d0) ((z) n0.c(z.class))).hb(15, cVar);
        cVar.f();
        ((d0) ((z) n0.c(z.class))).Ta(new im4.j());
        ((d0) ((z) n0.c(z.class))).Ta(new im4.g());
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        this.f341375d = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_local_search_weshop_enabled, true);
        m2.j("FtsExtensionService", "WeShopEnabled: " + this.f341375d, null);
    }
}

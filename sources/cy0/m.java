package cy0;

import android.view.View;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.libpag.PAGFile;
import rd5.t0;
import rd5.u0;

/* loaded from: classes9.dex */
public final class m implements yi.j {

    /* renamed from: a, reason: collision with root package name */
    public final String f206793a;

    /* renamed from: b, reason: collision with root package name */
    public final int f206794b;

    /* renamed from: c, reason: collision with root package name */
    public final int f206795c;

    /* renamed from: d, reason: collision with root package name */
    public final String f206796d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f206797e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f206798f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f206799g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f206800h;

    public m(yi.o cfg) {
        kotlin.jvm.internal.o.g(cfg, "cfg");
        this.f206793a = "PagLoader";
        this.f206794b = 3;
        this.f206795c = 5;
        this.f206796d = "";
        this.f206799g = oh5.h.a(e.f206765d);
        this.f206800h = oh5.h.a(new l(this));
        this.f206796d = cfg.f437008a;
        this.f206797e = cfg.f437009b;
        this.f206798f = cfg.f437010c;
    }

    public static final boolean e(m mVar, String str) {
        mVar.getClass();
        boolean zK = w6.k(str);
        String str2 = mVar.f206793a;
        m2.j(str2, "fileExist = " + zK + ", path = " + str, null);
        if (!zK) {
            return false;
        }
        PAGFile pAGFileLoad = PAGFile.Load(str);
        if (!(pAGFileLoad != null)) {
            pAGFileLoad = null;
        }
        if (pAGFileLoad != null) {
            return true;
        }
        if (!mVar.f206797e) {
            return false;
        }
        m2.j(str2, "[checkFileLoadSuccess], del path:" + str, null);
        w6.h(str);
        return false;
    }

    public final boolean f(String str) {
        if (!(this.f206796d.length() == 0)) {
            return true;
        }
        m2.e(this.f206793a, "tag = " + str + ", path is null, return ", null);
        return false;
    }

    public String g(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f206796d);
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        return sb6.toString();
    }

    public Object h(String str, String str2, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        if (!f(str2)) {
            rVar.resumeWith(Result.m311constructorimpl(null));
        }
        boolean z16 = str.length() == 0;
        String str3 = this.f206793a;
        if (z16) {
            m2.j(str3, "[load] tag:" + str2 + ", url:" + str + ", empty return", null);
            rVar.resumeWith(Result.m311constructorimpl(null));
        }
        String strG = g(str);
        us4.n nVar = new us4.n(rVar);
        m2.j(str3, "[load] tag:" + str2 + ", url:" + str + ", path:" + strG + '}', null);
        if (e(this, strG)) {
            m2.j(str3, "[load] finished-cache tag:" + str2 + ", url:" + str + ", path:" + strG + '}', null);
            nVar.a(PAGFile.Load(strG));
        } else {
            ((pj0.o) ((oh5.n) this.f206800h).getValue()).b(new dy0.f(new ey0.a(str, strG, this.f206797e, new h(this, str2, str, strG, nVar))), new i(this, str2, str, strG, nVar));
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public void i(String url, View pagView, String str) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(pagView, "pagView");
        m2.j(this.f206793a, "[load] tag:" + str + ", url:" + url, null);
        if (f(str)) {
            if (!(url.length() == 0)) {
                u0 u0Var = t0.f344539d;
                ((t0) u0Var).h(new g(this, url, str, pagView), this.f206793a + "-[load]");
                return;
            }
            m2.j(this.f206793a, "[load] tag:" + str + ", url:" + url + ", empty return", null);
        }
    }

    public Object j(String str, String str2, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        if (!f(str2)) {
            rVar.resumeWith(Result.m311constructorimpl(null));
        }
        boolean z16 = str.length() == 0;
        String str3 = this.f206793a;
        if (z16) {
            m2.j(str3, "[load] tag:" + str2 + ", url:" + str + ", empty return", null);
            rVar.resumeWith(Result.m311constructorimpl(null));
        }
        String strG = g(str);
        us4.n nVar = new us4.n(rVar);
        m2.j(str3, "[load] tag:" + str2 + ", url:" + str + ", path:" + strG + '}', null);
        if (e(this, strG)) {
            m2.j(str3, "[load] finished-cache tag:" + str2 + ", url:" + str + ", path:" + strG + '}', null);
            nVar.a(RfxPagFile.Load(strG));
        } else {
            ((pj0.o) ((oh5.n) this.f206800h).getValue()).b(new dy0.h(new ey0.d(str, strG, this.f206797e, new j(this, str2, str, strG, nVar))), new k(this, str2, str, strG, nVar));
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}

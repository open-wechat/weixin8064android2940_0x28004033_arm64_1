package g71;

import android.text.TextUtils;
import android.webkit.URLUtil;

/* loaded from: classes8.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final f71.b f236499a;

    /* renamed from: b, reason: collision with root package name */
    public final p f236500b;

    /* renamed from: c, reason: collision with root package name */
    public final n f236501c;

    /* renamed from: d, reason: collision with root package name */
    public final f71.d f236502d;

    /* renamed from: e, reason: collision with root package name */
    public final h71.s f236503e;

    /* renamed from: f, reason: collision with root package name */
    public final d f236504f;

    public l(f71.b bVar, h71.c cVar, h71.s sVar) {
        if (this.f236504f == null) {
            this.f236504f = new j(null, null);
        }
        this.f236501c = new a0("com.tencent.mm.video", new j71.f(), this.f236504f, cVar, new j71.c(sVar.f259621p, sVar.f()), sVar);
        this.f236500b = new p();
        this.f236499a = bVar;
        if (bVar != null) {
            this.f236502d = new f71.d(bVar, e71.a.a().f219502k);
        }
        this.f236503e = sVar;
    }

    public g a(String str, String str2) {
        n nVar = this.f236501c;
        nVar.f236528u = str2;
        f71.d dVar = this.f236502d;
        if (dVar != null) {
            dVar.f226174k = str2;
        }
        p pVar = this.f236500b;
        pVar.getClass();
        boolean z16 = !URLUtil.isNetworkUrl(str);
        int i16 = j71.g.f278081a;
        boolean z17 = !TextUtils.isEmpty(str) && str.startsWith("file:///android_asset");
        boolean z18 = !TextUtils.isEmpty(str) && str.startsWith("android.resource://");
        if (z17) {
            b bVar = new b(e71.a.a().f219492a);
            j71.g.p(4, str2 + "DataSourceBuilder", "play asset file, dataSource:" + bVar, null);
            return bVar;
        }
        if (z18) {
            c0 c0Var = new c0(e71.a.a().f219492a);
            j71.g.p(4, str2 + "DataSourceBuilder", "play raw file, dataSource:" + c0Var, null);
            return c0Var;
        }
        if (z16) {
            j71.g.p(4, str2 + "DataSourceBuilder", "play local file, dataSource:" + pVar, null);
            return pVar;
        }
        if (this.f236499a == null || !e71.a.a().f219495d) {
            j71.g.p(5, str2 + "DataSourceBuilder", "cache disabled, dataSource:" + nVar, null);
            return nVar;
        }
        f71.f fVar = new f71.f(this.f236499a, nVar, pVar, this.f236503e.f259617l ? dVar : null, false, true, new k(this));
        fVar.f226196v = str2;
        j71.g.p(4, str2 + "DataSourceBuilder", "cache enabled, dataSource:" + fVar, null);
        return fVar;
    }
}

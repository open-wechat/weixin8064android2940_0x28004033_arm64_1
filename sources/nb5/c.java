package nb5;

import android.content.Context;
import com.eclipsesource.mmv8.Platform;
import kb5.d;
import kb5.e;
import kb5.f;
import l.o;
import l.p;
import l.t;
import l.w;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class c implements d {

    /* renamed from: d */
    public final String f309757d;

    /* renamed from: n */
    public e f309764n;

    /* renamed from: e */
    public String f309758e = "";

    /* renamed from: f */
    public String f309759f = "";

    /* renamed from: g */
    public String f309760g = "";

    /* renamed from: h */
    public int f309761h = -1;

    /* renamed from: i */
    public lb5.a f309762i = lb5.a.f297390h;

    /* renamed from: m */
    public mb5.a f309763m = mb5.a.f303797v;

    /* renamed from: o */
    public boolean f309765o = false;

    /* renamed from: p */
    public boolean f309766p = true;

    /* renamed from: q */
    public boolean f309767q = false;

    /* renamed from: r */
    public boolean f309768r = false;

    public c(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context".concat(" can not be null"));
        }
        int iP = c.a.p(context);
        this.f309757d = iP != 1 ? iP != 2 ? iP != 3 ? iP != 4 ? iP != 5 ? Platform.UNKNOWN : "ethernet" : "wifi" : "4G" : "3G" : "2G";
    }

    @Override // kb5.d
    public void a(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("lookupContext".concat(" can not be null"));
        }
        w wVar = tVar.f294795a;
        this.f309758e = wVar.f294821b;
        this.f309759f = wVar.f294834o;
        this.f309760g = wVar.f294825f;
        this.f309761h = tVar.e();
    }

    @Override // kb5.d
    public void b(p pVar, o oVar) {
        if (pVar == null) {
            throw new IllegalArgumentException("dns".concat(" can not be null"));
        }
        if (oVar == null) {
            throw new IllegalArgumentException("stat".concat(" can not be null"));
        }
        g.b.d("%s.merge(%s, %s) called", super.toString(), pVar, oVar);
        boolean z16 = false;
        if (this.f309767q) {
            this.f309765o = this.f309765o && oVar.d();
        } else {
            this.f309765o = oVar.d();
            this.f309767q = true;
        }
        if (this.f309766p && oVar.c()) {
            z16 = true;
        }
        this.f309766p = z16;
        this.f309768r = oVar.f();
        if ("Local".equals(pVar.a().f294780a)) {
            this.f309762i = (lb5.a) oVar;
        } else {
            this.f309763m = (mb5.a) oVar;
        }
        ((ib5.c) ib5.d.f269223c).execute(new b(this, new f(e.f288282g, this)));
    }

    @Override // l.o
    public boolean c() {
        return this.f309766p;
    }

    @Override // l.o
    public boolean d() {
        return this.f309765o;
    }

    @Override // kb5.d
    public String e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            e eVar = this.f309764n;
            jSONObject.put("v4_ips", eVar == null ? "" : c.a.e(eVar.f288283d, ","));
            e eVar2 = this.f309764n;
            jSONObject.put("v6_ips", eVar2 == null ? "" : c.a.e(eVar2.f288284e, ","));
            String str = this.f309759f;
            if (str == null) {
                str = "";
            }
            jSONObject.put("request_name", str);
            jSONObject.put("ttl", String.valueOf(this.f309763m.f303802o));
            jSONObject.put("client_ip", String.valueOf(this.f309763m.f303801n));
            jSONObject.put("expired_time", String.valueOf(this.f309763m.f303803p));
            return jSONObject.toString();
        } catch (Exception e16) {
            g.b.c("exception: %s", e16);
            return "";
        }
    }

    @Override // l.o
    public boolean f() {
        return this.f309768r;
    }

    @Override // kb5.d
    public void g(e eVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("ipSet".concat(" can not be null"));
        }
        this.f309764n = eVar;
    }

    public String toString() {
        return super.toString() + "{netType='" + this.f309757d + "', hostname='" + this.f309758e + "', requestHostname='" + this.f309759f + "', channel='" + this.f309760g + "', curNetStack=" + this.f309761h + ", localDnsStat=" + this.f309762i + ", restDnsStat=" + this.f309763m + ", ipSet=" + this.f309764n + ", lookupSuccess=" + this.f309765o + ", lookupGetEmptyResponse=" + this.f309766p + ", hasBeenMerge=" + this.f309767q + '}';
    }
}

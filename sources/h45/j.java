package h45;

import android.content.Context;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import lv0.b0;
import lv0.p;
import lv0.q;
import r53.i3;
import rg0.j1;

/* loaded from: classes11.dex */
public class j implements l {

    /* renamed from: a */
    public final on5.b f259080a;

    /* renamed from: b */
    public nn5.i f259081b;

    /* renamed from: c */
    public nn5.i f259082c = null;

    /* renamed from: d */
    public boolean f259083d = false;

    /* renamed from: e */
    public boolean f259084e = false;

    /* renamed from: f */
    public b f259085f = null;

    /* renamed from: g */
    public a f259086g = null;

    /* renamed from: h */
    public Context f259087h = null;

    /* renamed from: i */
    public final q3 f259088i = new d(this);

    public j() {
        nn5.i iVar = null;
        this.f259080a = null;
        this.f259081b = null;
        nn5.h hVar = nn5.h.Header;
        pn5.c.b(kn5.c.class, "Api class cannot be null");
        try {
            kn5.a aVar = (kn5.a) kn5.c.class.newInstance();
            pn5.c.a("XMr2y8FEVEqZBcZ1TU3gLA", "Invalid Api key");
            pn5.c.a("kyWwA5vbB6H1NDQFufR9hD5vWGStxhweIbatclCo", "Invalid Api secret");
            pn5.c.b("wechatapp://sign-in-twitter.wechatapp.com/", "Callback can't be null");
            pn5.c.b(aVar, "You must specify a valid api through the provider() method");
            pn5.c.a("XMr2y8FEVEqZBcZ1TU3gLA", "You must provide an api key");
            pn5.c.a("kyWwA5vbB6H1NDQFufR9hD5vWGStxhweIbatclCo", "You must provide an api secret");
            nn5.a aVar2 = new nn5.a("XMr2y8FEVEqZBcZ1TU3gLA", "kyWwA5vbB6H1NDQFufR9hD5vWGStxhweIbatclCo", "wechatapp://sign-in-twitter.wechatapp.com/", hVar, null, null);
            kn5.b bVar = (kn5.b) aVar;
            bVar.getClass();
            this.f259080a = new on5.a(bVar, aVar2);
            if (j1.b().m()) {
                String str = (String) j1.u().d().l(69377, null);
                String str2 = (String) j1.u().d().l(69378, null);
                if (!x8.K0(str) && !x8.K0(str2)) {
                    iVar = new nn5.i(str, str2, null);
                }
            } else {
                m2.e("Twitter", "acchas not ready for restoreTwitterAccessToken", null);
            }
            this.f259081b = iVar;
        } catch (Exception e16) {
            throw new ln5.b("Error while creating the Api object", e16);
        }
    }

    public final void a(c cVar) {
        this.f259083d = false;
        this.f259082c = null;
        b bVar = this.f259085f;
        if (bVar != null) {
            bVar.h4(cVar);
        }
    }

    public void b(b bVar, Context context) {
        if (this.f259083d) {
            return;
        }
        g0.INSTANCE.idkeyStat(583L, 0L, 1L, false);
        this.f259085f = bVar;
        this.f259087h = context;
        this.f259083d = true;
        ot4.d.b(new e(this), "Twitter_doOAuth");
    }

    public void c() {
        d(false);
        a(c.Canceled);
        g0.INSTANCE.idkeyStat(583L, 3L, 1L, false);
    }

    public final void d(boolean z16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p(10251, z16 ? "1" : "2"));
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new q(arrayList));
    }

    public final void e(nn5.i iVar) {
        a3.f181960a.getSharedPreferences(a3.e(), 0);
        if (iVar == null) {
            j1.u().d().w(69377, "");
            j1.u().d().w(69378, "");
        } else {
            j1.u().d().w(69377, iVar.f312929d);
            j1.u().d().w(69378, iVar.f312930e);
        }
    }
}

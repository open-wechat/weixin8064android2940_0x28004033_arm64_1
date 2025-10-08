package com.tencent.mm.plugin.profile.ui.tab.data;

import androidx.lifecycle.j0;
import androidx.lifecycle.x;
import bv4.n0;
import cg3.z;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.finder.service.a1;
import com.tencent.mm.plugin.finder.service.z0;
import com.tencent.mm.plugin.profile.ui.tab.h;
import com.tencent.mm.plugin.profile.ui.tab.m;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i1;
import com.tencent.mm.ui.MMActivity;
import g32.n6;
import hg3.j;
import hg3.p;
import ig3.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pp2.x4;
import rg0.j1;
import wq4.gk;
import wq4.hk;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0004\r\u000e\u000f\u0010B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\f\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/data/BizProfileDataFetcher;", "Landroidx/lifecycle/x;", "", "addContactScene", "", "bizUsername", "Lcom/tencent/mm/ui/MMActivity;", "context", "searchClickId", "", "isAuthor", "<init>", "(ILjava/lang/String;Lcom/tencent/mm/ui/MMActivity;Ljava/lang/String;Z)V", "hg3/f", "hg3/g", "hg3/h", "hg3/i", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class BizProfileDataFetcher implements x {

    /* renamed from: d */
    public final int f145189d;

    /* renamed from: e */
    public final String f145190e;

    /* renamed from: f */
    public final MMActivity f145191f;

    /* renamed from: g */
    public final String f145192g;

    /* renamed from: h */
    public final boolean f145193h;

    /* renamed from: i */
    public final j0 f145194i;

    /* renamed from: m */
    public final hk f145195m;

    /* renamed from: n */
    public final j0 f145196n;

    /* renamed from: o */
    public final j0 f145197o;

    /* renamed from: p */
    public final j0 f145198p;

    /* renamed from: q */
    public final j0 f145199q;

    /* renamed from: r */
    public final j0 f145200r;

    /* renamed from: s */
    public boolean f145201s;

    /* renamed from: t */
    public boolean f145202t;

    /* renamed from: u */
    public boolean f145203u;

    /* renamed from: v */
    public int f145204v;

    /* renamed from: w */
    public int f145205w;

    public BizProfileDataFetcher(int i16, String bizUsername, MMActivity context, String str, boolean z16) {
        o.g(bizUsername, "bizUsername");
        o.g(context, "context");
        this.f145189d = i16;
        this.f145190e = bizUsername;
        this.f145191f = context;
        this.f145192g = str;
        this.f145193h = z16;
        this.f145194i = new j0();
        this.f145195m = z.a(bizUsername);
        this.f145196n = new j0();
        this.f145197o = new j0();
        this.f145198p = new j0();
        this.f145199q = new j0();
        this.f145200r = new j0();
        this.f145205w = 0;
    }

    public static com.tencent.mm.modelbase.o b(BizProfileDataFetcher bizProfileDataFetcher, int i16, int i17, g gVar, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i17 = 20;
        }
        if ((i18 & 4) != 0) {
            gVar = null;
        }
        bizProfileDataFetcher.getClass();
        l lVar = new l();
        if (bizProfileDataFetcher.f145193h) {
            lVar.f66577d = 28057;
            lVar.f66576c = "/cgi-bin/mmbiz-bin/bizattr/bizprofilev2mp";
        } else {
            lVar.f66577d = 2656;
            lVar.f66576c = "/cgi-bin/mmbiz-bin/bizattr/bizprofilev2";
        }
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        gk gkVar = new gk();
        gkVar.f399987d = bizProfileDataFetcher.f145190e;
        gkVar.f399988e = i16;
        gkVar.f399989f = gVar;
        gkVar.f399990g = i17;
        gkVar.f399993m = bizProfileDataFetcher.f145189d;
        gkVar.f399992i = i1.f183472b;
        gkVar.f399994n = bizProfileDataFetcher.f145192g;
        lVar.f66574a = gkVar;
        lVar.f66575b = new hk();
        return lVar.a();
    }

    public final f a(int i16) {
        if (i16 >= 0 && i16 != 0) {
            if (i16 == 1) {
                return f.f269928h;
            }
            if (i16 != 2 && i16 == 3) {
                return f.f269927g;
            }
            return f.f269929i;
        }
        return f.f269929i;
    }

    public final void c() {
        if (this.f145201s) {
            m2.j("MicroMsg.BizProfileDataFetcher", "not obtailBizInfoFromCgi, use cache", null);
            return;
        }
        this.f145201s = true;
        l lVar = new l();
        if (this.f145193h) {
            lVar.f66577d = 28057;
            lVar.f66576c = "/cgi-bin/mmbiz-bin/bizattr/bizprofilev2mp";
        } else {
            lVar.f66577d = 2656;
            lVar.f66576c = "/cgi-bin/mmbiz-bin/bizattr/bizprofilev2";
        }
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        gk gkVar = new gk();
        gkVar.f399987d = this.f145190e;
        gkVar.f399995o = this.f145204v;
        gkVar.f399996p = this.f145205w;
        gkVar.f399988e = 0;
        gkVar.f399990g = 5;
        gkVar.f399993m = this.f145189d;
        gkVar.f399992i = i1.f183472b;
        gkVar.f399994n = this.f145192g;
        lVar.f66574a = gkVar;
        lVar.f66575b = new hk();
        c3.e(lVar.a(), new j(this, true), false, this.f145191f);
    }

    public final void d(String finderUsername, g gVar, boolean z16) {
        o.g(finderUsername, "finderUsername");
        x4 x4Var = (x4) n0.c(x4.class);
        hg3.l lVar = new hg3.l(this, z16);
        a1 a1Var = (a1) x4Var;
        a1Var.getClass();
        j1.d().a(8460, new z0(finderUsername, lVar, a1Var));
        j1.d().g(new n6(0, 0, finderUsername, "", gVar, 0, null));
    }

    public final void e() {
        m2.j("MicroMsg.BizProfileDataFetcher", "begin syncCacheDraftBizMsg", null);
        m mVar = m.f145284a;
        m.f145285b.c(new h(new p(this)));
    }
}

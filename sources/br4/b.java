package br4;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import br4.b;
import br4.k;
import br4.m;
import br4.n;
import br4.p;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FcmUnRegisterEvent;
import com.tencent.mm.autogen.events.WebViewExWindowCloseEvent;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.modelavatar.g;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelsimple.w0;
import com.tencent.mm.plugin.expt.pageflow.l;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import eo4.e;
import kotlin.jvm.internal.o;
import nt0.l8;
import nt0.w1;
import rg0.j1;
import rt.c0;
import tw4.e1;
import wk5.n0;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f17524a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static WebViewExWindowCloseEvent f17525b;

    static {
        final b0 b0Var = b0.f50648d;
        new IListener<WebViewExWindowCloseEvent>(b0Var) { // from class: com.tencent.mm.qqlogin.ChangeQQLoginTypeManager$exWindowCloseEventIListener$1
            {
                this.__eventId = 1684674094;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WebViewExWindowCloseEvent event = (WebViewExWindowCloseEvent) iEvent;
                o.g(event, "event");
                if (o.b(event.f52330g.f213809a, "escape_change_qq_login_type")) {
                    b bVar = b.f17524a;
                    if (!n0.y("", "ChangeQQLoginType_sendmsg", false) && n0.y("", "ChangeQQLoginType_kickout", false)) {
                        b.f17525b = event;
                        p pVar = new p();
                        Object objL = j1.u().d().l(6, null);
                        String str = objL instanceof String ? (String) objL : null;
                        if (((a) ((e) j1.s(e.class))).b().b("EnableModAlias", 0) != 0 && w1.u() && x8.K0(w1.d()) && x8.K0(str)) {
                            Context context = a3.f181960a;
                            e1.B(context, context.getString(R.string.f48830is1), null, a3.f181960a.getString(R.string.bln), a3.f181960a.getString(R.string.f46319sg), true, k.f17536d, null);
                        } else {
                            m2.j("MicroMsg.ChangeQQLoginType.LogoutHelper", "reprot: MM_LightPushCloseWechat == OP_LogoutConfirm", null);
                            g0.INSTANCE.idkeyStat(99L, 145L, 1L, false);
                            if (j1.d() != null && j1.d().f66669d != null) {
                                j1.d().f66669d.x(false);
                            }
                            m2.s("MicroMsg.ChangeQQLoginType.LogoutHelper", "dklogout User LOGOUT Now uin:%d , clear cookie", Integer.valueOf(j1.b().h()));
                            new FcmUnRegisterEvent().e();
                            ((l) ((iw1.n0) bv4.n0.c(iw1.n0.class))).ga();
                            s1 s1VarD = j1.d();
                            m mVar = new m(pVar);
                            pVar.f17548c = mVar;
                            s1VarD.a(255, mVar);
                            w0 w0Var = new w0(2);
                            w0Var.f67298f = 2;
                            j1.d().g(w0Var);
                            e4 e4Var = new e4(Looper.getMainLooper(), (d4) new n(w0Var, pVar), false);
                            pVar.f17549d = e4Var;
                            e4Var.c(12000L, 12000L);
                            Context context2 = a3.f181960a;
                            pVar.f17551f = e1.P(context2, context2.getString(R.string.f46545yv), a3.f181960a.getString(R.string.f46364tq), true, false, new br4.o(w0Var, pVar));
                            if (j1.a()) {
                                c0 c0Var = (c0) bv4.n0.c(c0.class);
                                String strS = w1.s();
                                ((w) c0Var).getClass();
                                l8.f314322c.b(g.c(strS, false, false));
                            }
                            m2.j("MicroMsg.ChangeQQLoginType.LogoutHelper", "reprot: MM_LightPushCloseWechat == OP_LogoutOutside", null);
                        }
                    } else {
                        b.f17524a.a(event);
                    }
                }
                return false;
            }
        };
    }

    public final void a(WebViewExWindowCloseEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Object obj = event.f52330g.f213810b.get("liteAppUuid");
        String str = obj instanceof String ? (String) obj : null;
        long j16 = str != null ? Long.parseLong(str) : 0L;
        m2.j("MicroMsg.ChangeQQLoginTypeManager", "NEXT_ESCAPE_CHANGE_QQ_LOGIN, liteAppUuid=" + j16, null);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        Intent intent = new Intent();
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        LiteAppCenter.closeWindow(j16, intent);
        d0.d(z9.f182650b, null, ar4.c.class, a.f17523d);
        f17525b = null;
    }
}

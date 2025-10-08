package br4;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.BackupCoreResetEvent;
import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.booter.p2;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelsimple.n1;
import com.tencent.mm.modelsimple.r0;
import com.tencent.mm.plugin.report.service.f0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.f3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.oj;
import dl.ij;
import nt0.w1;
import nt0.z9;
import rg0.j1;
import rg0.k2;
import rg0.y;
import tw4.e1;
import vr.v1;

/* loaded from: classes9.dex */
public final class p {

    /* renamed from: a */
    public u0 f17546a;

    /* renamed from: b */
    public u0 f17547b;

    /* renamed from: c */
    public u0 f17548c;

    /* renamed from: d */
    public e4 f17549d;

    /* renamed from: e */
    public e4 f17550e;

    /* renamed from: f */
    public ProgressDialog f17551f;

    public static final void a(p pVar) {
        pVar.getClass();
        if (j1.b().u()) {
            String str = z.f182616a;
            if (oj.A() && !w1.y()) {
                s1 s1VarD = j1.d();
                d dVar = new d(pVar);
                pVar.f17546a = dVar;
                s1VarD.a(281, dVar);
                ((o90.e) ((p90.j) n0.c(p90.j.class))).getClass();
                n1 n1Var = new n1(2, 0, 0, "");
                j1.d().g(n1Var);
                pVar.b();
                e4 e4Var = new e4(Looper.getMainLooper(), (d4) new e(n1Var, pVar), false);
                pVar.f17549d = e4Var;
                e4Var.c(5000L, 5000L);
                Context context = a3.f181960a;
                pVar.f17551f = e1.P(context, context.getString(R.string.yv), a3.f181960a.getString(R.string.l7z), true, true, new f(n1Var, pVar));
                return;
            }
        }
        pVar.b();
        e4 e4Var2 = new e4(Looper.getMainLooper(), (d4) new g(pVar), false);
        pVar.f17550e = e4Var2;
        e4Var2.c(3000L, 3000L);
        Context context2 = a3.f181960a;
        pVar.f17551f = e1.P(context2, context2.getString(R.string.yv), a3.f181960a.getString(R.string.tq), true, true, new h(pVar));
    }

    public final void b() {
        s1 s1VarD = j1.d();
        j jVar = new j(this);
        this.f17547b = jVar;
        s1VarD.a(282, jVar);
        ((o90.e) ((p90.j) n0.c(p90.j.class))).getClass();
        j1.d().g(new r0(0));
    }

    public final void c() {
        m2.j("MicroMsg.ChangeQQLoginType.LogoutHelper", "logout mm", null);
        ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
        p2.c();
        LogoutEvent logoutEvent = new LogoutEvent();
        ij ijVar = logoutEvent.f51831g;
        ijVar.getClass();
        ijVar.f213154a = 0;
        logoutEvent.e();
        BackupProcessMgrExitEvent backupProcessMgrExitEvent = new BackupProcessMgrExitEvent();
        backupProcessMgrExitEvent.f51340g.f213367a = true;
        backupProcessMgrExitEvent.e();
        f3.b("show_whatsnew");
        k2.a(a3.f181960a, true);
        f0.e(8);
        y yVarN = j1.n();
        yVarN.getClass();
        yVarN.f345592b.g(new z9(new rg0.p(yVarN), "reset accinfo"));
        new BackupCoreResetEvent().e();
        a3.f181960a.getSharedPreferences("switch_account_preferences", 0).edit().putBoolean("last_logout_switch_account", false).commit();
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        intent.putExtra("Intro_Switch", true);
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.r(intent, a3.f181960a);
    }
}

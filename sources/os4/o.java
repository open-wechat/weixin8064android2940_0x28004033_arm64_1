package os4;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Resources;
import androidx.window.embedding.ActivityFilter;
import androidx.window.embedding.SplitController;
import androidx.window.embedding.SplitPairFilter;
import androidx.window.embedding.SplitPairRule;
import androidx.window.embedding.SplitPlaceholderRule;
import com.tencent.mm.R;
import com.tencent.mm.app.h5;
import com.tencent.mm.app.o5;
import com.tencent.mm.app.q5;
import com.tencent.mm.ipcinvoker.h0;
import com.tencent.mm.ipcinvoker.i0;
import com.tencent.mm.legacy.app.WeChatSplash;
import com.tencent.mm.legacy.app.WeChatSplashStartup;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.ui;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.tinker.entry.ApplicationLike;
import iw1.c0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import rg0.j1;

/* loaded from: classes11.dex */
public class o extends a {
    @Override // os4.a
    public void c(ApplicationLike applicationLike) {
        float f16;
        super.c(applicationLike);
        Application application = applicationLike.getApplication();
        h5 h5VarA = h5.a(application);
        if ((h5VarA == h5.f50836h || h5VarA == h5.f50838m) && ui.h()) {
            SplitController.initialize(application.getApplicationContext(), R.xml.b2);
            ComponentName componentName = new ComponentName(a3.f181961b, "com.tencent.mm.ui.LauncherUI");
            ComponentName componentName2 = new ComponentName(a3.f181961b, "com.tencent.mm.*");
            ComponentName componentName3 = new ComponentName(a3.f181961b, "com.tencent.mm.ui.chatting.ChattingUI");
            ComponentName componentName4 = new ComponentName(a3.f181961b, "com.tencent.mm.ui.EmptyActivity");
            int i16 = (int) (a3.f181960a.getResources().getDisplayMetrics().density * 600.0f);
            int i17 = (int) (a3.f181960a.getResources().getDisplayMetrics().density * 600.0f);
            if (oj.A()) {
                pg pgVarA = qg.a(a3.f181960a);
                int iMin = Math.min(pgVarA.f196354a, pgVarA.f196355b);
                i16 = iMin > 0 ? iMin + 5 : (int) (a3.f181960a.getResources().getDisplayMetrics().density * 701.0f);
                f16 = 0.3f;
            } else {
                f16 = 0.5f;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(new SplitPairFilter(componentName, componentName2, null));
            int i18 = i16;
            float f17 = f16;
            SplitController.getInstance().registerRule(new SplitPairRule(hashSet, false, true, false, i18, i17, f17, 3));
            HashSet hashSet2 = new HashSet();
            hashSet2.add(new SplitPairFilter(componentName, componentName3, null));
            SplitController.getInstance().registerRule(new SplitPairRule(hashSet2, false, true, true, i18, i17, f17, 3));
            Intent intent = new Intent();
            intent.setComponent(componentName4);
            LinkedHashSet linkedHashSet = new LinkedHashSet(1);
            linkedHashSet.add(new ActivityFilter(componentName, null));
            SplitController.getInstance().registerRule(new SplitPlaceholderRule(linkedHashSet, intent, i16, i17, f16, 3));
        }
        WeChatSplash.a();
    }

    @Override // os4.a
    public void d(ApplicationLike applicationLike) {
        z7 z7Var;
        ArrayList arrayListE = e(applicationLike);
        ol.i iVar = (ol.i) ol.i.f320405g.b();
        Application application = applicationLike.getApplication();
        Application[] applicationArr = iVar.f320408c;
        if (applicationArr[0] == null) {
            synchronized (applicationArr) {
                Application[] applicationArr2 = iVar.f320408c;
                if (applicationArr2[0] == null) {
                    applicationArr2[0] = application;
                    iVar.f320406a.a(application);
                    m2.j("MicroMsg.FirstScreenArrangement2", "[+] installed.", null);
                }
            }
        }
        Application application2 = applicationLike.getApplication();
        if (o5.MATCH_NOT_PLAIN_NOT_ISOLATED_PROCESSES.matches(application2)) {
            l lVar = new l(this, application2);
            h0[] h0VarArr = i0.f64356a;
            synchronized (h0VarArr) {
                h0VarArr[0] = lVar;
            }
        }
        Application application3 = applicationLike.getApplication();
        a3.f181964e = js4.i.e(application3.getResources(), application3, false);
        if (h5.a(application3).f50854f) {
            String strA = vj0.h.f383360b.a("login_user_name", "");
            String strE = vj0.b.e();
            z7 z7VarA = strE == null ? null : z7.a(strE);
            if (z7VarA == null) {
                z7Var = new z7(null, null, e8.k("version_history.cfg", false, false), null, null);
            } else {
                z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/version_history.cfg", false, false), z7VarA.f199966g, z7VarA.f199967h);
            }
            if (x8.K0(strA)) {
                z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7Var, null);
                if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                    js4.b.h();
                }
            }
            js4.e.f284031j = new m(this);
            qy1.d dVarG = qy1.d.g();
            c0 c0Var = c0.clicfg_expt_test_1;
            boolean z16 = !dVarG.l("clicfg_dont_manually_notify_res_changed_on_appbrand", true, true, true);
            if (!o5.MATCH_APPBRAND.matches(application3) || z16) {
                js4.i iVar2 = (js4.i) a3.f181964e;
                iVar2.i(iVar2.getConfiguration());
            }
            q5.f51142a = null;
            q5.f51143b = "com.tencent.mm.boot";
            Resources resources = application3.getResources();
            fv4.k.e(application3, q5.f51143b);
            q5.f51144c = application3;
            q5.f51145d = resources;
        }
        f(arrayListE);
        WeChatSplash.b(this.f322174b, new WeChatSplashStartup());
        if (a3.q()) {
            j1.i().m(new n(this));
        }
    }
}

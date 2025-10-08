package com.tencent.mm.plugin.backup.backuppcui;

import ag1.m;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.b;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.repairer.config.backup.RepairerConfigBackupCacheClear;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b4;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.nb;
import com.tencent.mm.ui.widget.dialog.i1;
import fg1.c;
import fg1.c0;
import fg1.t;
import gg1.a;
import gg1.a0;
import gg1.b0;
import gg1.f;
import gg1.g0;
import gg1.y;
import gg1.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.g9;
import o90.e;
import r53.i3;
import rg0.j1;
import rg1.j;
import tw4.e1;
import v55.c1;
import vr.v1;
import zf1.d;
import zf1.g;
import zf1.i;
import zf1.l;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI;", "Lcom/tencent/mm/ui/MMWizardActivity;", "Lag1/m;", "Lzf1/d;", "<init>", "()V", "gg1/a", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class BackupMigratePCUI extends MMWizardActivity implements m, d {

    /* renamed from: p, reason: collision with root package name */
    public static final a f87039p = new a(null);

    /* renamed from: f, reason: collision with root package name */
    public hl.d f87040f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f87041g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f87042h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f87043i;

    /* renamed from: m, reason: collision with root package name */
    public int f87044m;

    /* renamed from: n, reason: collision with root package name */
    public long f87045n;

    /* renamed from: o, reason: collision with root package name */
    public final Handler f87046o = new Handler(Looper.getMainLooper());

    @Override // zf1.e
    public void D(int i16) throws Resources.NotFoundException {
        k7(i16);
    }

    @Override // zf1.e
    public void H() {
    }

    @Override // zf1.d
    public void O3() throws Resources.NotFoundException {
        int i16 = R6().f228972a;
        if (i16 == 1) {
            T6().f444539a = 11;
            boolean z16 = x8.f182599a;
            k7(11);
            return;
        }
        if (i16 == 2) {
            T6().f444539a = 21;
            boolean z17 = x8.f182599a;
            k7(21);
        } else if (i16 == 3) {
            T6().f444539a = 12;
            boolean z18 = x8.f182599a;
            k7(12);
        } else {
            if (i16 != 4) {
                return;
            }
            T6().f444539a = 22;
            boolean z19 = x8.f182599a;
            k7(22);
        }
    }

    public final j Q6() {
        j jVarM = c.i().m();
        o.f(jVarM, "getMoveChooseServer(...)");
        return jVarM;
    }

    public final fg1.d R6() {
        fg1.d dVarJ = c.i().j();
        o.f(dVarJ, "getBackupPcProcessMgr(...)");
        return dVarJ;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public final void S6() throws Resources.NotFoundException {
        T6().f444539a = 12;
        boolean z16 = x8.f182599a;
        k7(12);
        int i16 = c.o().f228978g;
        if (i16 == 100) {
            h1.M("weixin", 17);
        } else if (i16 == 101) {
            h1.M("weixin", 18);
        } else {
            h1.M("weixin", 17);
        }
    }

    public final g T6() {
        g gVarE = c.i().e();
        o.f(gVarE, "getParameters(...)");
        return gVarE;
    }

    public final t U6() {
        t tVarK = c.i().k();
        o.f(tVarK, "getBackupPcRecoverServer(...)");
        return tVarK;
    }

    public final void V6() {
        c.i().h().e();
        U6().b(true, true, -100);
        ((e) ((p90.j) n0.c(p90.j.class))).getClass();
        h1.M("weixin", 19);
        N6(1);
    }

    public final void W6() {
        hl.d dVar = this.f87040f;
        if (dVar == null) {
            o.o("vb");
            throw null;
        }
        if (dVar.f262545m == null) {
            dVar.f262545m = (TextView) dVar.f262533a.findViewById(R.id.odf);
        }
        dVar.f262545m.setText(R.string.a9r);
        hl.d dVar2 = this.f87040f;
        if (dVar2 == null) {
            o.o("vb");
            throw null;
        }
        dVar2.h().setVisibility(8);
        hl.d dVar3 = this.f87040f;
        if (dVar3 == null) {
            o.o("vb");
            throw null;
        }
        dVar3.d().setVisibility(8);
        hl.d dVar4 = this.f87040f;
        if (dVar4 == null) {
            o.o("vb");
            throw null;
        }
        dVar4.g().setVisibility(8);
        hl.d dVar5 = this.f87040f;
        if (dVar5 == null) {
            o.o("vb");
            throw null;
        }
        dVar5.a().setVisibility(8);
        hl.d dVar6 = this.f87040f;
        if (dVar6 == null) {
            o.o("vb");
            throw null;
        }
        dVar6.b().setVisibility(8);
        hl.d dVar7 = this.f87040f;
        if (dVar7 == null) {
            o.o("vb");
            throw null;
        }
        dVar7.i().setVisibility(8);
        hl.d dVar8 = this.f87040f;
        if (dVar8 == null) {
            o.o("vb");
            throw null;
        }
        dVar8.m().setVisibility(8);
        hl.d dVar9 = this.f87040f;
        if (dVar9 == null) {
            o.o("vb");
            throw null;
        }
        dVar9.o().setVisibility(8);
        hl.d dVar10 = this.f87040f;
        if (dVar10 == null) {
            o.o("vb");
            throw null;
        }
        dVar10.k().setVisibility(8);
        hl.d dVar11 = this.f87040f;
        if (dVar11 == null) {
            o.o("vb");
            throw null;
        }
        dVar11.f().setVisibility(8);
        hl.d dVar12 = this.f87040f;
        if (dVar12 == null) {
            o.o("vb");
            throw null;
        }
        dVar12.e().setVisibility(8);
        hl.d dVar13 = this.f87040f;
        if (dVar13 != null) {
            dVar13.g().setVisibility(8);
        } else {
            o.o("vb");
            throw null;
        }
    }

    public final void X6(TextView btn) {
        o.g(btn, "btn");
        btn.setBackground(getDrawable(R.drawable.f37860jk));
        btn.setTextColor(getResources().getColor(R.color.f36366ab0));
    }

    public final void Y6(int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        hl.d dVar = this.f87040f;
        if (dVar == null) {
            o.o("vb");
            throw null;
        }
        dVar.e().getLayoutParams().width = is4.a.b(getContext(), i17);
        hl.d dVar2 = this.f87040f;
        if (dVar2 == null) {
            o.o("vb");
            throw null;
        }
        dVar2.e().getLayoutParams().height = is4.a.b(getContext(), i18);
        if (i19 > 0) {
            hl.d dVar3 = this.f87040f;
            if (dVar3 == null) {
                o.o("vb");
                throw null;
            }
            dVar3.e().setIconColor(getResources().getColor(i19));
        } else {
            hl.d dVar4 = this.f87040f;
            if (dVar4 == null) {
                o.o("vb");
                throw null;
            }
            dVar4.e().setIconColor(getResources().getColor(R.color.f35552f5));
        }
        hl.d dVar5 = this.f87040f;
        if (dVar5 == null) {
            o.o("vb");
            throw null;
        }
        dVar5.e().setImageResource(i16);
        hl.d dVar6 = this.f87040f;
        if (dVar6 != null) {
            dVar6.e().setVisibility(0);
        } else {
            o.o("vb");
            throw null;
        }
    }

    public final void Z6(TextView btn) throws Resources.NotFoundException {
        o.g(btn, "btn");
        btn.setBackground(getDrawable(R.drawable.b5u));
        btn.setTextColor(getResources().getColor(R.color.f36137vo));
    }

    public final void a7(TextView btn) throws Resources.NotFoundException {
        o.g(btn, "btn");
        btn.setBackground(getDrawable(R.drawable.f37871jy));
        btn.setTextColor(getResources().getColor(R.color.f35550f3));
    }

    public final void b7(int i16, int i17, di5.a callback) {
        o.g(callback, "callback");
        i1 i1Var = new i1((Context) getContext(), 1, true);
        i1Var.f198461i = new y(this, i17);
        i1Var.f198469q = new z(callback);
        i1Var.q(getString(i16), 17, 0);
        i1Var.u();
    }

    public final void c7() {
        hl.d dVar = this.f87040f;
        if (dVar == null) {
            o.o("vb");
            throw null;
        }
        dVar.k().setVisibility(0);
        hl.d dVar2 = this.f87040f;
        if (dVar2 == null) {
            o.o("vb");
            throw null;
        }
        dVar2.j().setText(R.string.f46643a72);
        hl.d dVar3 = this.f87040f;
        if (dVar3 != null) {
            dVar3.j().setOnClickListener(new a0(this));
        } else {
            o.o("vb");
            throw null;
        }
    }

    @Override // ag1.m
    public void d6(LinkedList linkedList, i iVar, int i16) {
    }

    public final void d7(boolean z16) throws Resources.NotFoundException {
        hl.d dVar = this.f87040f;
        if (dVar == null) {
            o.o("vb");
            throw null;
        }
        dVar.h().setVisibility(0);
        if (z16) {
            hl.d dVar2 = this.f87040f;
            if (dVar2 == null) {
                o.o("vb");
                throw null;
            }
            Button buttonH = dVar2.h();
            o.f(buttonH, "getMini(...)");
            X6(buttonH);
            return;
        }
        hl.d dVar3 = this.f87040f;
        if (dVar3 == null) {
            o.o("vb");
            throw null;
        }
        Button buttonH2 = dVar3.h();
        o.f(buttonH2, "getMini(...)");
        Z6(buttonH2);
    }

    public final void e7() throws Resources.NotFoundException {
        if (R6().f228978g == 101) {
            Y6(R.raw.icons_outlined_move_pc_to_cellphone, 192, 80, 0);
        } else {
            Y6(R.raw.icons_outlined_move_to_computer, 192, 80, 0);
        }
    }

    public final void f7() {
        Intent className = new Intent().setClassName(a3.f181960a, "com.tencent.mm.ui.LauncherUI");
        o.f(className, "setClassName(...)");
        className.addFlags(67108864);
        className.putExtra("nofification_type", "back_to_pc_collapse_notification");
        ArrayList arrayList = new ArrayList();
        arrayList.add(className);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI", "startLauncherUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI", "startLauncherUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    public final void g7() throws Resources.NotFoundException {
        if (!U6().e() && !U6().e()) {
            T6().f444539a = 27;
            boolean z16 = x8.f182599a;
            k7(27);
        } else {
            this.f87045n = System.currentTimeMillis();
            U6().h();
            long j16 = hg1.i.f261357p.f261425d / 1024;
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.f87045n);
            f87039p.a(105, iCurrentTimeMillis, (int) j16, (int) (j16 / iCurrentTimeMillis));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44264j6;
    }

    public final void h7() {
        c.i().h().e();
        c.i().l().e(true);
        T6().f444539a = -100;
        boolean z16 = x8.f182599a;
        ((e) ((p90.j) n0.c(p90.j.class))).getClass();
        h1.M("weixin", 19);
        N6(1);
    }

    public final void i7() {
        this.f87041g = true;
        c.i().h().e();
        c.i().l().e(true);
        ((e) ((p90.j) n0.c(p90.j.class))).getClass();
        h1.M("weixin", 19);
        c.p(24);
    }

    public final void j7(int i16, String speed) {
        o.g(speed, "speed");
        hl.d dVar = this.f87040f;
        if (dVar == null) {
            o.o("vb");
            throw null;
        }
        dVar.a().setVisibility(0);
        hl.d dVar2 = this.f87040f;
        if (dVar2 == null) {
            o.o("vb");
            throw null;
        }
        dVar2.a().setProgress(i16);
        hl.d dVar3 = this.f87040f;
        if (dVar3 == null) {
            o.o("vb");
            throw null;
        }
        dVar3.a().setProgressDrawable(getResources().getDrawable(R.drawable.aoy));
        hl.d dVar4 = this.f87040f;
        if (dVar4 == null) {
            o.o("vb");
            throw null;
        }
        dVar4.b().setVisibility(0);
        hl.d dVar5 = this.f87040f;
        if (dVar5 == null) {
            o.o("vb");
            throw null;
        }
        dVar5.b().setText(speed);
        hl.d dVar6 = this.f87040f;
        if (dVar6 == null) {
            o.o("vb");
            throw null;
        }
        dVar6.k().setVisibility(0);
        hl.d dVar7 = this.f87040f;
        if (dVar7 == null) {
            o.o("vb");
            throw null;
        }
        dVar7.j().setText(R.string.a_v);
        hl.d dVar8 = this.f87040f;
        if (dVar8 != null) {
            dVar8.j().setOnClickListener(new g0(this));
        } else {
            o.o("vb");
            throw null;
        }
    }

    @Override // ag1.m
    public void k1(LinkedList linkedList) {
        String strW = l.w(Q6().g());
        o.f(strW, "getLengthStr(...)");
        m7(R.string.aci, getString(R.string.a7b, strW));
        hl.d dVar = this.f87040f;
        if (dVar == null) {
            o.o("vb");
            throw null;
        }
        dVar.o().setVisibility(0);
        hl.d dVar2 = this.f87040f;
        if (dVar2 == null) {
            o.o("vb");
            throw null;
        }
        dVar2.n().setEnabled(true);
        hl.d dVar3 = this.f87040f;
        if (dVar3 != null) {
            dVar3.c().setEnabled(true);
        } else {
            o.o("vb");
            throw null;
        }
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x078a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k7(int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI.k7(int):void");
    }

    @Override // ag1.l
    public void l2(LinkedList linkedList) {
    }

    public final void l7(int i16, int i17) {
        m7(i16, i17 == 0 ? null : getString(i17));
    }

    public final void m7(int i16, String str) {
        hl.d dVar = this.f87040f;
        if (dVar == null) {
            o.o("vb");
            throw null;
        }
        if (dVar.f262551s == null) {
            dVar.f262551s = (TextView) dVar.f262533a.findViewById(R.id.l5a);
        }
        dVar.f262551s.setVisibility(0);
        hl.d dVar2 = this.f87040f;
        if (dVar2 == null) {
            o.o("vb");
            throw null;
        }
        if (dVar2.f262551s == null) {
            dVar2.f262551s = (TextView) dVar2.f262533a.findViewById(R.id.l5a);
        }
        dVar2.f262551s.setText(i16);
        if (str == null) {
            hl.d dVar3 = this.f87040f;
            if (dVar3 != null) {
                dVar3.q().setVisibility(8);
                return;
            } else {
                o.o("vb");
                throw null;
            }
        }
        hl.d dVar4 = this.f87040f;
        if (dVar4 == null) {
            o.o("vb");
            throw null;
        }
        dVar4.q().setVisibility(0);
        hl.d dVar5 = this.f87040f;
        if (dVar5 == null) {
            o.o("vb");
            throw null;
        }
        dVar5.q().setText(str);
        hl.d dVar6 = this.f87040f;
        if (dVar6 == null) {
            o.o("vb");
            throw null;
        }
        dVar6.q().setTextColor(getResources().getColor(R.color.BW_0_Alpha_0_5));
        hl.d dVar7 = this.f87040f;
        if (dVar7 != null) {
            dVar7.q().setBackgroundColor(getResources().getColor(R.color.a9d));
        } else {
            o.o("vb");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.f87040f = new hl.d(getContentView());
        b supportActionBar = getSupportActionBar();
        o.d(supportActionBar);
        supportActionBar.o();
        hl.d dVar = this.f87040f;
        if (dVar == null) {
            o.o("vb");
            throw null;
        }
        dVar.d().setOnClickListener(new gg1.e(this));
        d7(false);
        hl.d dVar2 = this.f87040f;
        if (dVar2 == null) {
            o.o("vb");
            throw null;
        }
        dVar2.h().setOnClickListener(new f(this));
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.getClass();
        nb.e();
        if (c.i().j().f228987p) {
            c.i().j().f228987p = false;
            int iD = l.d();
            if (iD < 20) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(400L, 4L, 1L, false);
                g0Var.c(13736, 4, c.i().j().f228973b, l.A(this), 0, Integer.valueOf(c.i().j().f228986o));
                e1.l(this, R.string.aab, R.string.aaa, R.string.acg, 0, false, new zf1.j(iD), null, R.color.f35537ej);
            }
        }
        if (((b4) ((u1) ((i3) j1.s(i3.class))).ma()).q0()) {
            g9.a();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f87046o.removeCallbacksAndMessages(null);
        g gVarT6 = T6();
        boolean z16 = x8.f182599a;
        if (gVarT6.f444539a == -25) {
            return;
        }
        int i16 = T6().f444539a;
        if (i16 == 27 || i16 == 15) {
            int i17 = c.i().j().f228972a;
            m2.j("MicroMsg.BackupMigratePCUI", "exitBackupPc. commandMode:%d", Integer.valueOf(i17));
            T6().f444539a = 100;
            c.i().l().g(100);
            if (1 == i17 || 3 == i17) {
                Q6().e();
                Q6().f();
                c.i().l().e(true);
                c.i().h().e();
            } else if (2 == i17 || 4 == i17) {
                c.i().k().b(true, true, -100);
                c.i().h().e();
            }
            R6().h();
            ((e) ((p90.j) n0.c(p90.j.class))).getClass();
            h1.M("weixin", 19);
        } else {
            if (i16 == 100 ? true : ph5.n0.M(new ji5.i(-1, -101, -1), Integer.valueOf(i16))) {
                T6().f444539a = 100;
                c.i().l().e(true);
                c.i().h().e();
                R6().h();
            }
        }
        Q6().f();
        if (c1.f378898a.g(new RepairerConfigBackupCacheClear()) == 1) {
            j jVarM = c.i().m();
            jVarM.getClass();
            m2.j("MicroMsg.ConvChooseHelper", "clearChooseDataNow", null);
            jVarM.f345630t.clear();
            jVarM.f345631u = null;
            jVarM.f345625o = null;
            jVarM.f345616g = false;
            jVarM.f345615f = false;
            e4 e4Var = jVarM.f345622i;
            if (e4Var != null) {
                e4Var.d();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        c0 c0VarL = c.i().l();
        synchronized (c0VarL.f228963d) {
            ((HashSet) c0VarL.f228963d).remove(this);
        }
        t tVarU6 = U6();
        synchronized (tVarU6.f229026n) {
            ((HashSet) tVarU6.f229026n).remove(this);
        }
        Q6().f345613d = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        super.onResume();
        Q6().f345613d = this;
        c0 c0VarL = c.i().l();
        synchronized (c0VarL.f228963d) {
            ((HashSet) c0VarL.f228963d).add(this);
        }
        t tVarU6 = U6();
        synchronized (tVarU6.f229026n) {
            ((HashSet) tVarU6.f229026n).add(this);
        }
        g gVarT6 = T6();
        boolean z16 = x8.f182599a;
        if (gVarT6.f444539a == -100) {
            T6().f444539a = 100;
        }
        k7(T6().f444539a);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f87041g = getIntent().getBooleanExtra("isRecoverTransferFinishFromBanner", false);
    }

    public final void x() throws Resources.NotFoundException {
        Y6(R.raw.icons_outlined_done3, 80, 80, R.color.f35342m);
        gg1.c cVar = gg1.c.f246820d;
        hl.d dVar = this.f87040f;
        if (dVar == null) {
            o.o("vb");
            throw null;
        }
        dVar.f().setVisibility(0);
        hl.d dVar2 = this.f87040f;
        if (dVar2 == null) {
            o.o("vb");
            throw null;
        }
        Button buttonF = dVar2.f();
        o.f(buttonF, "getKnowBtn(...)");
        a7(buttonF);
        hl.d dVar3 = this.f87040f;
        if (dVar3 == null) {
            o.o("vb");
            throw null;
        }
        dVar3.f().setTextColor(getResources().getColor(R.color.f35537ej));
        hl.d dVar4 = this.f87040f;
        if (dVar4 == null) {
            o.o("vb");
            throw null;
        }
        dVar4.f().setText(R.string.f46425vi);
        hl.d dVar5 = this.f87040f;
        if (dVar5 != null) {
            dVar5.f().setOnClickListener(new b0(this, cVar));
        } else {
            o.o("vb");
            throw null;
        }
    }
}

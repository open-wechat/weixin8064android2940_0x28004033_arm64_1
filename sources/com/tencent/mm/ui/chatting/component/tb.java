package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.text.SpannableString;
import android.util.DisplayMetrics;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ActionBarContainer;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.repairer.config.textstatus.flutter.RepairerConfigTextStatusShowDialogOnFlutter;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI;
import com.tencent.mm.ui.conversation.EnterpriseConversationUI;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@ym.c(exportInterface = hx4.r0.class)
/* loaded from: classes7.dex */
public class tb extends a implements hx4.r0 {

    /* renamed from: e */
    public LinearLayout f188106e;

    /* renamed from: f */
    public LinearLayout f188107f;

    /* renamed from: h */
    public String f188109h;

    /* renamed from: p */
    public com.tencent.mm.ui.j f188114p;

    /* renamed from: q */
    public View f188115q;

    /* renamed from: r */
    public tc f188116r;

    /* renamed from: g */
    public final List f188108g = new LinkedList();

    /* renamed from: i */
    public int f188110i = 0;

    /* renamed from: m */
    public int f188111m = 0;

    /* renamed from: n */
    public ActionBarContainer f188112n = null;

    /* renamed from: o */
    public com.tencent.mm.ui.rb f188113o = null;

    /* renamed from: s */
    public boolean f188117s = false;

    /* renamed from: t */
    public boolean f188118t = false;

    /* renamed from: u */
    public final com.tencent.mm.ui.ub f188119u = new uc(this);

    /* renamed from: v */
    public final pt0.b f188120v = new hc(this);

    /* renamed from: w */
    public Runnable f188121w = null;

    /* renamed from: x */
    public final rt.e0 f188122x = new jc(this);

    /* renamed from: y */
    public final ht4.o0 f188123y = new kc(this);

    /* renamed from: z */
    public final pt0.g f188124z = new mc(this);
    public final pt0.g A = new oc(this);
    public final View.OnClickListener B = new rc(this);
    public final View.OnClickListener C = new sc(this);
    public final MenuItem.OnMenuItemClickListener D = new ub(this);
    public View E = null;

    public static void i0(tb tbVar) {
        tbVar.getClass();
        ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
        Activity activityG = tbVar.f186947d.g();
        String targetUserName = tbVar.f186947d.s().h1();
        ia0.f1 f1Var = (ia0.f1) k0Var;
        f1Var.getClass();
        if (activityG != null) {
            if (!(targetUserName == null || wk5.n0.K(targetUserName)) && r44.f0.f341985a.M(targetUserName) != null) {
                Configuration configuration = activityG.getResources().getConfiguration();
                kotlin.jvm.internal.o.f(configuration, "getConfiguration(...)");
                if (!(configuration.orientation == 2)) {
                    if (1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTextStatusShowDialogOnFlutter())) {
                        ia0.r0 r0Var = (ia0.r0) ((ja0.c0) bv4.n0.c(ja0.c0.class));
                        r0Var.getClass();
                        kotlin.jvm.internal.o.g(targetUserName, "targetUserName");
                        com.tencent.mm.sdk.platformtools.m2.j(r0Var.f268664d, "openFlutterStatusCardDialog: ".concat(targetUserName), null);
                        Map mapK = ph5.c1.k(new oh5.l("status_card_scene", 1), new oh5.l("status_card_user_name", targetUserName));
                        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
                        flutterPageStyle.f64121e = -1;
                        flutterPageStyle.f64120d = 1;
                        flutterPageStyle.f64123g = false;
                        flutterPageStyle.f64126m = 0;
                        flutterPageStyle.f64128o = false;
                        r0Var.da(activityG, "StatusCardDialog", mapK, "com.tencent.mm.plugin.textstatus.ui.TextStatusNewActivity", flutterPageStyle);
                    } else {
                        com.tencent.mm.plugin.textstatus.ui.y1 y1Var = new com.tencent.mm.plugin.textstatus.ui.y1(activityG, targetUserName);
                        y1Var.show();
                        f1Var.f268621d = new WeakReference(y1Var);
                    }
                }
            }
        }
        nx4.c cVar = tbVar.f186947d;
        if (cVar != null && cVar.B()) {
            return;
        }
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ka(tbVar.f186947d.s().h1(), 2L);
    }

    /* JADX WARN: Removed duplicated region for block: B:341:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x04ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A0() {
        /*
            Method dump skipped, instructions count: 1364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.tb.A0():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:357:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x02c8 A[PHI: r3
  0x02c8: PHI (r3v48 java.lang.String) = (r3v42 java.lang.String), (r3v46 java.lang.String) binds: [B:367:0x02c6, B:370:0x02dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x071c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2160
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.tb.B():void");
    }

    public void B0(int i16) {
        if (com.tencent.mm.storage.d3.a4(this.f186947d.v()) || com.tencent.mm.storage.d3.A3(this.f186947d.v()) || com.tencent.mm.storage.d3.v4(this.f186947d.v())) {
            com.tencent.mm.ui.j jVar = this.f188114p;
            jVar.getClass();
            jVar.f195794l.setVisibility(8);
        } else if (((o2) ((hx4.p) this.f186947d.f315255c.a(hx4.p.class))).f187876m) {
            com.tencent.mm.ui.j jVar2 = this.f188114p;
            jVar2.getClass();
            jVar2.f195794l.setVisibility(8);
        } else {
            com.tencent.mm.ui.j jVar3 = this.f188114p;
            boolean z16 = i16 == 0;
            jVar3.getClass();
            jVar3.f195794l.setVisibility(z16 ? 0 : 8);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() throws Resources.NotFoundException {
        F0(true);
        if (((r6) ((hx4.b0) this.f186947d.f315255c.a(hx4.b0.class))).E()) {
            B();
            ((b54.x) ((s44.w0) bv4.n0.c(s44.w0.class))).sa(this.f186947d.v(), 5);
            s44.w0 w0Var = (s44.w0) bv4.n0.c(s44.w0.class);
            Activity context = this.f186947d.g();
            String strV = this.f186947d.v();
            b54.x xVar = (b54.x) w0Var;
            xVar.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            b64.r rVarDa = xVar.da(strV);
            b54.g0 g0Var = b54.g0.f12695a;
            String str = rVarDa != null ? rVarDa.field_userName : null;
            if (str == null) {
                str = "";
            }
            g0Var.c(context, ph5.b0.c(str), "chat");
        }
    }

    public void C0(int i16) {
        com.tencent.mm.ui.j jVar = this.f188114p;
        boolean z16 = i16 == 0;
        jVar.getClass();
        jVar.f195796n.setVisibility(z16 ? 0 : 8);
    }

    public void D0(int i16) {
        com.tencent.mm.ui.j jVar = this.f188114p;
        boolean z16 = i16 == 0;
        ImageView imageView = jVar.f195798p;
        if (!z16) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(com.tencent.mm.ui.oj.C() ? R.raw.chat_reject_title_icon : R.raw.chat_reject_icon);
            imageView.setVisibility(0);
        }
    }

    public final void E0() {
        if (rg0.j1.b().m()) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.da().n(this.f188122x);
            nt0.n8.b().m().remove(this.f188123y);
        }
        this.f186947d.p().removeCallbacks(this.f188121w);
        Map map = nt0.s1.f314448a;
        jc3.m.f279135a.remove("30001001_1");
        if (this.f188116r != null) {
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().r(this.f188116r);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        E0();
    }

    public void F0(boolean z16) {
        boolean z17;
        String strC;
        nx4.c cVar = this.f186947d;
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.HeaderComponent", "[updateBannerStatus] mChattingContext == null!", null);
            return;
        }
        boolean z18 = false;
        if (cVar.f315264l.getBooleanExtra("key_record_msg_select", false).booleanValue()) {
            return;
        }
        if (this.f186947d.B()) {
            q0();
        } else if (nt0.b2.J(this.f186947d.v()) || com.tencent.mm.storage.d3.v4(this.f186947d.v()) || !w3.e(this.f186947d.v()) || ((ud) ((hx4.w0) this.f186947d.f315255c.a(hx4.w0.class))).f188202h || this.f186947d.s().o2() || this.f186947d.C()) {
            jd jdVar = (jd) ((hx4.t0) this.f186947d.f315255c.a(hx4.t0.class));
            if (jdVar.f187607e) {
                com.tencent.mm.storage.w7 w7VarO0 = yv0.w.fa().O0(jdVar.f187610h, 1);
                if (jdVar.f187608f != null || w7VarO0 != null) {
                    ((tb) ((hx4.r0) jdVar.f186947d.f315255c.a(hx4.r0.class))).j0();
                }
                z17 = true;
            } else {
                z17 = false;
            }
            if (!z17) {
                l6 l6Var = (l6) ((hx4.a0) this.f186947d.f315255c.a(hx4.a0.class));
                if (l6Var.o0() && !pz4.l0.f331997a.a()) {
                    tb tbVar = (tb) ((hx4.r0) l6Var.f186947d.f315255c.a(hx4.r0.class));
                    if (!tbVar.f186947d.f315264l.hasDestory) {
                        if (tbVar.f188106e != null) {
                            tbVar.q0();
                        }
                        if (tbVar.f186947d.e() != null && tbVar.f186947d.q() != null) {
                            tbVar.f186947d.e().q0(tbVar.f186947d.q().getColor(R.color.c));
                        }
                        androidx.appcompat.app.b supportActionBar = ((AppCompatActivity) tbVar.f186947d.g()).getSupportActionBar();
                        if (supportActionBar != null) {
                            supportActionBar.G(0.0f);
                        }
                        if (tbVar.f188107f == null) {
                            w3.d(tbVar.f186947d.f315264l, R.id.p2p);
                            tbVar.f188107f = (LinearLayout) tbVar.f186947d.g().findViewById(R.id.g7j);
                        }
                        tbVar.f188107f.removeAllViews();
                        LinearLayout linearLayout = (LinearLayout) tbVar.f186947d.g().getLayoutInflater().inflate(R.layout.xu, (ViewGroup) null);
                        tbVar.f188107f.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
                        tbVar.f188107f.setVisibility(0);
                        linearLayout.setVisibility(0);
                        hx4.a0 a0Var = (hx4.a0) tbVar.f186947d.f315255c.a(hx4.a0.class);
                        LinearLayout linearLayout2 = tbVar.f188107f;
                        l6 l6Var2 = (l6) a0Var;
                        if (l6Var2.o0()) {
                            if (com.tencent.mm.sdk.platformtools.x8.K0(l6Var2.f187714e)) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingServiceNotifyComponent", "username is null", null);
                            } else {
                                boolean zZ3 = com.tencent.mm.storage.d3.z3(l6Var2.f187714e);
                                Activity activityG = l6Var2.f186947d.g();
                                View viewFindViewById = linearLayout2.findViewById(R.id.bq4);
                                ImageView imageView = (ImageView) linearLayout2.findViewById(R.id.l8_);
                                TextView textView = (TextView) linearLayout2.findViewById(R.id.l__);
                                TextView textView2 = (TextView) linearLayout2.findViewById(R.id.lb5);
                                if (viewFindViewById != null) {
                                    viewFindViewById.setOnClickListener(new o6(l6Var2, zZ3, activityG));
                                }
                                if (imageView != null) {
                                    ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(imageView, l6Var2.f187714e);
                                }
                                if (textView != null) {
                                    if (zZ3) {
                                        h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(l6Var2.f187714e);
                                        strC = b5VarDa != null ? b5VarDa.field_nickname : "";
                                    } else {
                                        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                                        String str = l6Var2.f187714e;
                                        ((o53.a) u0Var).getClass();
                                        strC = nt0.x1.c(str);
                                    }
                                    ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                                    textView.setText(nt0.x1.c(strC));
                                }
                                if (textView2 != null) {
                                    textView2.setText(activityG.getString(zZ3 ? R.string.a00 : R.string.ffo));
                                }
                            }
                        }
                    }
                    z18 = true;
                }
                if (!z18) {
                    l0();
                }
            }
        } else {
            this.f188109h = this.f186947d.v();
            j0();
        }
        if (z16) {
            k0();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        LinearLayout linearLayout;
        if (this.f186947d.B() && (linearLayout = this.f188107f) != null && linearLayout.getVisibility() == 0) {
            nt0.s1.E(this.f186947d.s().h1());
        }
        if (com.tencent.mm.storage.d3.F4(this.f186947d.v())) {
            this.f186947d.f315264l.removeOptionMenu(4);
        }
    }

    public void G0(int i16, int i17, int i18, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        H0(i16, i17, i18, "", onMenuItemClickListener);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        com.tencent.mm.plugin.textstatus.ui.e0 e0Var;
        E0();
        s0();
        WeakReference weakReference = ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).f268621d;
        if (weakReference == null || (e0Var = (com.tencent.mm.plugin.textstatus.ui.e0) weakReference.get()) == null) {
            return;
        }
        e0Var.dismiss();
    }

    public final void H0(int i16, int i17, int i18, String str, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        com.tencent.mm.ui.wa waVarFindMenuInfo = this.f186947d.f315264l.findMenuInfo(i16);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            if (waVarFindMenuInfo == null) {
                this.f186947d.f315264l.addIconOptionMenu(i16, i17, i18, onMenuItemClickListener);
                return;
            } else {
                this.f186947d.f315264l.updateOptionMenu(i16, i17, i18, onMenuItemClickListener);
                return;
            }
        }
        if (waVarFindMenuInfo == null) {
            this.f186947d.f315264l.addIconOptionMenu(i16, i17, i18, onMenuItemClickListener);
            waVarFindMenuInfo = this.f186947d.f315264l.findMenuInfo(i16);
        } else {
            this.f186947d.f315264l.updateOptionMenu(i16, i17, i18, onMenuItemClickListener);
        }
        if (waVarFindMenuInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.HeaderComponent", "updateMenuInfo menuInfo == null", null);
            return;
        }
        this.f188116r = new tc(this, i16, str, waVarFindMenuInfo);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.f188116r);
        com.tencent.mm.plugin.newtips.model.i.a(this.f188116r);
        if (waVarFindMenuInfo.f197820m) {
            tc tcVar = this.f188116r;
            com.tencent.mm.plugin.newtips.model.q qVar = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT;
            tcVar.getClass();
            com.tencent.mm.plugin.newtips.model.i.b(tcVar, qVar, true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        if (this.f186947d.f315264l.isSupportNavigationSwipeBack()) {
            com.tencent.mm.ui.rb rbVar = new com.tencent.mm.ui.rb();
            this.f188113o = rbVar;
            BaseChattingUIFragment baseChattingUIFragment = this.f186947d.f315264l;
            rbVar.f196433x0 = baseChattingUIFragment;
            rbVar.f196435z0 = new ew4.e(baseChattingUIFragment.thisActivity(), rbVar);
            this.f186947d.f315264l.setActivityController(this.f188113o);
        }
    }

    public void I0() {
        if (this.f186947d.g() instanceof EnterpriseConversationUI) {
            this.f188114p.h(this.f188111m);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.HeaderComponent", "unreadSum:%s", Integer.valueOf(this.f188111m));
            return;
        }
        if (!(this.f186947d.g() instanceof LauncherUI) && !(this.f186947d.g() instanceof ConvBoxServiceConversationUI)) {
            TextView textView = this.f188114p.f195787e;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        qc qcVar = new qc(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.t(qcVar, 200L, "setChattingConversationUnread");
    }

    @Override // ym.d
    public void O(Configuration configuration) {
        int i16 = this.f186947d.q().getConfiguration().orientation;
        int i17 = configuration.orientation;
        this.f186947d.q().getConfiguration().orientation = configuration.orientation;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "[dealOrientationChange] %s", ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e.getContext().getResources().getConfiguration());
        if ((this.f188112n != null) & (this.f188115q != null)) {
            int iC = eo.a.c(this.f186947d.g());
            this.f188115q.setMinimumHeight(iC);
            ViewGroup.LayoutParams layoutParams = this.f188115q.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            layoutParams.height = iC;
            this.f188115q.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.f188112n.getLayoutParams();
            layoutParams2.height = iC;
            this.f188112n.setLayoutParams(layoutParams2);
        }
        com.tencent.mm.ui.rb rbVar = this.f188113o;
        if (rbVar != null) {
            rbVar.f196435z0.f224406e.r(configuration);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() throws Resources.NotFoundException {
        p0();
    }

    public void j0() {
        if (this.f186947d.f315264l.hasDestory) {
            return;
        }
        q0();
        androidx.appcompat.app.b supportActionBar = ((AppCompatActivity) this.f186947d.g()).getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.G(0.0f);
        }
        if (this.f188107f == null) {
            w3.d(this.f186947d.f315264l, R.id.p2p);
            this.f188107f = (LinearLayout) this.f186947d.g().findViewById(R.id.g7j);
        }
        this.f188107f.removeAllViews();
        LinearLayout linearLayout = (LinearLayout) this.f186947d.g().getLayoutInflater().inflate(R.layout.xp, (ViewGroup) null);
        this.f188107f.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        this.f188107f.setVisibility(0);
        linearLayout.setVisibility(0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f188109h)) {
            this.f186947d.s().getClass();
        }
        Button button = (Button) linearLayout.findViewById(R.id.bhf);
        if (((jd) ((hx4.t0) this.f186947d.f315255c.a(hx4.t0.class))).f187607e) {
            hx4.t0 t0Var = (hx4.t0) this.f186947d.f315255c.a(hx4.t0.class);
            LinearLayout linearLayout2 = this.f188107f;
            jd jdVar = (jd) t0Var;
            if (jdVar.f187608f == null) {
                com.tencent.mm.storage.w7 w7VarO0 = yv0.w.fa().O0(jdVar.f187610h, 1);
                if (w7VarO0 != null) {
                    ((TextView) linearLayout.findViewById(R.id.ll)).setText(w7VarO0.field_sayhicontent);
                    ((Button) linearLayout.findViewById(R.id.bhf)).setText(R.string.b3h);
                } else {
                    linearLayout2.setVisibility(8);
                }
            } else if (jdVar.f187609g) {
                ((TextView) linearLayout.findViewById(R.id.ll)).setText(R.string.b3j);
                button.setVisibility(8);
            } else {
                ((TextView) linearLayout.findViewById(R.id.ll)).setText(R.string.b3k);
                ((Button) linearLayout.findViewById(R.id.bhf)).setText(R.string.b3i);
            }
        }
        linearLayout.setOnClickListener(new yb(this));
        button.setOnClickListener(new cc(this, linearLayout));
        View decorView = this.f186947d.g().getWindow().getDecorView();
        decorView.getViewTreeObserver().addOnPreDrawListener(new dc(this, decorView));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11004, this.f188109h, 1);
    }

    public final void k0() {
        LinearLayout linearLayout;
        if (this.f186947d.g() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.HeaderComponent", "getActivity is null", null);
            return;
        }
        s0();
        ViewGroup viewGroup = (ViewGroup) this.f186947d.g().findViewById(R.id.bk8);
        yp4.a aVarA = com.tencent.mm.ui.conversation.banner.j.a(this.f186947d.g(), com.tencent.mm.ui.conversation.banner.i.CHATTING_MONITORED_HINT, new Object[]{pt0.c.Chatting});
        if (viewGroup == null || aVarA == null || (linearLayout = ((yp4.b) aVarA).f438413h) == null || this.E != null) {
            return;
        }
        this.E = linearLayout;
        viewGroup.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
    }

    public final void l0() {
        yp4.a aVarA;
        LinearLayout linearLayout;
        if (this.f186947d.B() || this.f188106e == null) {
            q0();
            return;
        }
        q0();
        if (this.f188106e.getTag() == null) {
            aVarA = com.tencent.mm.ui.conversation.banner.j.a(this.f186947d.g(), com.tencent.mm.ui.conversation.banner.i.CHATTING_RECOMMEND_BANNER, new Object[]{this.f186947d.v(), this.f186947d.u()});
            if (aVarA != null && (linearLayout = ((yp4.b) aVarA).f438413h) != null) {
                this.f188106e.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
            }
        } else {
            aVarA = (yp4.a) this.f188106e.getTag();
        }
        if (aVarA != null) {
            this.f188106e.setVisibility(0);
            this.f188106e.setTag(aVarA);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11003, this.f186947d.v(), 1, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m0() {
        /*
            r8 = this;
            nx4.c r0 = r8.f186947d
            java.lang.String r0 = r0.v()
            boolean r0 = com.tencent.mm.storage.d3.F4(r0)
            r1 = 3
            com.tencent.mm.ui.ub r7 = r8.f188119u
            if (r0 == 0) goto L40
            com.tencent.mm.plugin.newtips.model.e r0 = jc3.i.da()
            boolean r0 = r0.e(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 0
            java.lang.String r2 = "MicroMsg.ChattingUI.HeaderComponent"
            java.lang.String r3 = "clicfg_android_open_wxpay_search is open"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            r1 = 2131689491(0x7f0f0013, float:1.9007999E38)
            r2 = 4
            r3 = 2131778391(0x7f105b57, float:1.918831E38)
            r8.G0(r2, r3, r1, r7)
            nx4.c r1 = r8.f186947d
            com.tencent.mm.ui.chatting.BaseChattingUIFragment r2 = r1.f315264l
            r3 = 0
            r4 = 2131755191(0x7f1000b7, float:1.9141254E38)
            r5 = 2131689503(0x7f0f001f, float:1.9008023E38)
            boolean r6 = r0.booleanValue()
            r2.addIconOptionMenu(r3, r4, r5, r6, r7)
            goto La1
        L40:
            nx4.c r0 = r8.f186947d
            java.lang.String r0 = r0.v()
            boolean r0 = com.tencent.mm.storage.d3.t4(r0)
            if (r0 != 0) goto L83
            nx4.c r0 = r8.f186947d
            java.lang.String r0 = r0.v()
            boolean r0 = com.tencent.mm.storage.d3.H4(r0)
            if (r0 != 0) goto L83
            nx4.c r0 = r8.f186947d
            java.lang.String r0 = r0.v()
            boolean r0 = com.tencent.mm.storage.d3.C4(r0)
            if (r0 != 0) goto L83
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r2 = iw1.d0.clicfg_minishop_plugin_enabled
            oy1.e r0 = (oy1.e) r0
            r3 = 1
            int r0 = r0.sa(r2, r3)
            if (r3 != r0) goto La1
            nx4.c r0 = r8.f186947d
            java.lang.String r0 = r0.v()
            boolean r0 = nt0.b2.L(r0)
            if (r0 == 0) goto La1
        L83:
            com.tencent.mm.plugin.newtips.model.e r0 = jc3.i.da()
            boolean r0 = r0.e(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            nx4.c r1 = r8.f186947d
            com.tencent.mm.ui.chatting.BaseChattingUIFragment r2 = r1.f315264l
            r3 = 0
            r4 = 2131755191(0x7f1000b7, float:1.9141254E38)
            r5 = 2131689503(0x7f0f001f, float:1.9008023E38)
            boolean r6 = r0.booleanValue()
            r2.addIconOptionMenu(r3, r4, r5, r6, r7)
        La1:
            r8.I0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.tb.m0():void");
    }

    public int n0() {
        LinearLayout linearLayout = this.f188106e;
        if (linearLayout == null || !linearLayout.isShown()) {
            return 0;
        }
        return 0 + this.f188106e.getHeight();
    }

    public final void o0(int i16) {
        String strH1 = com.tencent.mm.sdk.platformtools.x8.K0(this.f188109h) ? this.f186947d.s().h1() : this.f188109h;
        if (strH1 == null || strH1.equals("")) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", strH1);
        intent.putExtra("Contact_Encryptusername", true);
        if (((jd) ((hx4.t0) this.f186947d.f315255c.a(hx4.t0.class))).f187607e) {
            ((jd) ((hx4.t0) this.f186947d.f315255c.a(hx4.t0.class))).getClass();
            intent.putExtra("Contact_IsLBSFriend", true);
            intent.putExtra("Contact_IsLbsChattingProfile", true);
            intent.putExtra("Contact_Scene", 18);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11004, this.f188109h, 2);
        }
        if (i16 != -1) {
            intent.putExtra("Contact_Scene", i16);
        }
        intent.putExtra("CONTACT_INFO_UI_SOURCE", this.f186947d.B() ? 3 : 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.HeaderComponent", "gotoContactInfoUI() called with: addContactScene = [" + i16 + "]", null);
        oq4.l.j(this.f186947d.g(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public void p0() throws Resources.NotFoundException {
        androidx.appcompat.app.b bVarN;
        BaseChattingUIFragment baseChattingUIFragment = this.f186947d.f315264l;
        if (baseChattingUIFragment.isCurrentActivity || !baseChattingUIFragment.isSupportNavigationSwipeBack()) {
            bVarN = y45.g0.N(((AppCompatActivity) this.f186947d.g()).getSupportActionBar());
            View viewR0 = r0(null);
            bVarN.y(viewR0);
            this.f188114p = new com.tencent.mm.ui.j(viewR0);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.f188112n.findViewById(R.id.ef);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.HeaderComponent", "mActionBarContainer %s", this.f188112n);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.HeaderComponent", "ctxView %s", this.f188112n.findViewById(R.id.f3));
            viewGroup.setVisibility(0);
            bVarN = y45.g0.N(this.f188113o.G());
            View viewR02 = r0(viewGroup);
            bVarN.y(viewR02);
            this.f188114p = new com.tencent.mm.ui.j(viewR02);
            int iL = bVarN.l();
            if (iL == 0) {
                DisplayMetrics displayMetrics = this.f186947d.q().getDisplayMetrics();
                iL = displayMetrics.widthPixels > displayMetrics.heightPixels ? this.f186947d.q().getDimensionPixelSize(R.dimen.ax) : this.f186947d.q().getDimensionPixelSize(R.dimen.ay);
            }
            View viewFindViewById = viewR02.findViewById(R.id.nqs);
            if (viewFindViewById != null) {
                if (((w2) ((hx4.r) this.f186947d.f315255c.a(hx4.r.class))).t()) {
                    iL = this.f186947d.q().getDimensionPixelSize(R.dimen.f5);
                    int dimensionPixelSize = this.f186947d.q().getDimensionPixelSize(R.dimen.dv);
                    viewFindViewById.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                    viewGroup.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                } else {
                    viewFindViewById.setPadding(0, 0, 0, 0);
                    viewGroup.setLayoutParams(new FrameLayout.LayoutParams(-1, this.f186947d.q().getDimensionPixelSize(R.dimen.ay)));
                }
            }
            viewR02.setMinimumHeight(iL);
            ViewGroup.LayoutParams layoutParams = viewR02.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            layoutParams.height = iL;
            layoutParams.width = -1;
            viewR02.setLayoutParams(layoutParams);
        }
        boolean zC = com.tencent.mm.ui.oj.C();
        if (bVarN.j() != null) {
            ImageView imageView = (ImageView) bVarN.j().findViewById(R.id.a4p);
            if (imageView != null && zC) {
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
                } else {
                    imageView.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
                }
            }
            TextView textView = (TextView) bVarN.j().findViewById(R.id.obn);
            if (textView != null) {
                com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
                if (zC) {
                    textView.setTextColor(this.f186947d.q().getColor(R.color.by));
                }
            }
            TextView textView2 = (TextView) bVarN.j().findViewById(R.id.nqs);
            if (textView2 != null && zC) {
                textView2.setTextColor(this.f186947d.q().getColor(R.color.by));
            }
            ImageView imageView2 = (ImageView) bVarN.j().findViewById(R.id.k10);
            if (imageView2 != null && zC) {
                if (imageView2.getDrawable() != null) {
                    imageView2.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
                } else {
                    imageView2.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
                }
            }
            ImageView imageView3 = (ImageView) bVarN.j().findViewById(R.id.ku4);
            if (imageView3 != null && zC) {
                if (imageView3.getDrawable() != null) {
                    imageView3.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
                } else {
                    imageView3.setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
                }
            }
        }
        com.tencent.mm.ui.j jVar = this.f188114p;
        jVar.getClass();
        jVar.f195797o.setVisibility(8);
        bVarN.C((bVarN.k() | 16) & (-5) & (-3) & (-9));
        LinkedList linkedList = (LinkedList) this.f188108g;
        linkedList.clear();
        linkedList.add(this.f186947d.f315264l.getStringExtra("Chat_User"));
        if (!this.f186947d.f315264l.getBooleanExtra("key_record_msg_select", false).booleanValue()) {
            u0(this.D);
            return;
        }
        this.f188114p.b(R.string.sg);
        TextView textView3 = this.f188114p.f195787e;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        this.f188114p.f195803u = false;
    }

    public final void q0() {
        this.f188106e.setVisibility(8);
        LinearLayout linearLayout = this.f188107f;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    public final View r0(ViewGroup viewGroup) {
        View view = this.f188115q;
        if (view == null) {
            if (viewGroup == null) {
                this.f188115q = com.tencent.mm.ui.ad.b(this.f186947d.g()).inflate(R.layout.ba, (ViewGroup) null);
            } else {
                this.f188115q = com.tencent.mm.ui.ad.b(this.f186947d.g()).inflate(R.layout.ba, viewGroup, false);
            }
            return this.f188115q;
        }
        if (view.getParent() == null) {
            return this.f188115q;
        }
        if (this.f188115q.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.f188115q.getParent()).removeView(this.f188115q);
            return this.f188115q;
        }
        if (viewGroup == null) {
            this.f188115q = com.tencent.mm.ui.ad.b(this.f186947d.g()).inflate(R.layout.ba, (ViewGroup) null);
        } else {
            this.f188115q = com.tencent.mm.ui.ad.b(this.f186947d.g()).inflate(R.layout.ba, viewGroup, false);
        }
        return this.f188115q;
    }

    public final void s0() {
        View view;
        ViewGroup viewGroup = (ViewGroup) this.f186947d.g().findViewById(R.id.bk8);
        if (viewGroup == null || (view = this.E) == null) {
            return;
        }
        viewGroup.removeView(view);
        this.E = null;
    }

    public void u0(final MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tencent.mm.ui.chatting.component.tb$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tb tbVar = this.f188125d;
                tbVar.getClass();
                ArrayList arrayList = new ArrayList();
                MenuItem.OnMenuItemClickListener onMenuItemClickListener2 = onMenuItemClickListener;
                arrayList.add(onMenuItemClickListener2);
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/chatting/component/HeaderComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", tbVar, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(onMenuItemClickListener2);
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/ui/chatting/component/HeaderComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", tbVar, array2);
                if (!tbVar.f186947d.f315264l.isScreenEnable()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.HeaderComponent", "Actionbar customView onclick screen not enable", null);
                    ie0.a.h(tbVar, "com/tencent/mm/ui/chatting/component/HeaderComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(tbVar, "com/tencent/mm/ui/chatting/component/HeaderComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                view.setSelected(false);
                view.setPressed(false);
                view.clearFocus();
                view.invalidate();
                view.post(new ec(tbVar, onMenuItemClickListener2));
                qf qfVar = (qf) ((hx4.g1) tbVar.f186947d.f315255c.a(hx4.g1.class));
                if (!qfVar.f188017m && !qfVar.j0()) {
                    cp3.a.a().f205209a.f57443h = qfVar.i0();
                }
                ie0.a.h(tbVar, "com/tencent/mm/ui/chatting/component/HeaderComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(tbVar, "com/tencent/mm/ui/chatting/component/HeaderComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        if (this.f186947d.l() == null || !this.f186947d.l().U3(this, onClickListener)) {
            this.f188114p.c(onClickListener);
            o2 o2Var = (o2) ((hx4.p) this.f186947d.f315255c.a(hx4.p.class));
            o2Var.i0();
            int i16 = o2Var.f187871e.booleanValue() ? o2Var.f187876m ? R.drawable.bu9 : R.drawable.ah0 : 0;
            if (i16 > 0) {
                this.f188114p.a(i16);
            } else {
                this.f188114p.a(0);
            }
            if (this.f186947d.f315264l.getIntExtra("Chat_BackBtnStyle", 0) == 1) {
                this.f188114p.b(R.string.so);
            }
        }
    }

    public void v0(String str) {
        this.f188114p.e(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(this.f186947d.g(), str, is4.a.h(this.f186947d.g(), R.dimen.h2)));
        if (((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ba(this.f186947d.s().h1())) {
            if (!com.tencent.mm.storage.d3.E4(this.f186947d.v())) {
                int iB = is4.a.b(this.f186947d.g(), 14);
                ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
                TextView textView = this.f188114p.f195791i;
                String strV = this.f186947d.v();
                s44.c cVar = s44.c.CONVERSATION_LIST;
                s44.d dVar = s44.d.OUTLINED;
                ia0.f1 f1Var = (ia0.f1) k0Var;
                f1Var.getClass();
                if (textView != null) {
                    if (!(wk5.n0.K(strV)) && f1Var.Ca(cVar, strV)) {
                        new t54.z(strV, textView, iB, dVar, cVar);
                    }
                }
                this.f188114p.f195791i.requestLayout();
                View viewFindViewById = this.f186947d.f315264l.findViewById(R.id.nqu);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(this.C);
                }
            }
            ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).getClass();
            if (1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigTextStatusShowDialogOnFlutter())) {
                ia0.r0 r0Var = (ia0.r0) ((ja0.c0) bv4.n0.c(ja0.c0.class));
                r0Var.getClass();
                boolean zSa = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).sa();
                if (r0Var.f268666f || zSa) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j(r0Var.f268664d, "openStatusPage: ready preloadEngineGroup", null);
                r0Var.f268666f = true;
                kotlinx.coroutines.l.d(r0Var.f268665e, null, null, new ia0.q0(null), 3, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        nt0.n8.b().o().a(this.f188124z);
        nt0.n8.b().p().a(this.A);
        pt0.d dVarN = nt0.n8.b().n();
        pt0.b bVar = this.f188120v;
        dVarN.getClass();
        synchronized (pt0.d.class) {
            dVarN.f330584a.add(bVar);
        }
        if (!this.f188118t) {
            m0();
        }
        this.f188118t = false;
    }

    public void w0(int i16) {
        y0(this.f186947d.q().getString(i16));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        if (rg0.j1.b().m()) {
            pt0.e eVarO = nt0.n8.b().o();
            ((ArrayList) eVarO.f330578a).remove(this.f188124z);
            pt0.f fVarP = nt0.n8.b().p();
            ((ArrayList) fVarP.f330578a).remove(this.A);
            pt0.d dVarN = nt0.n8.b().n();
            pt0.b bVar = this.f188120v;
            dVarN.getClass();
            synchronized (pt0.d.class) {
                dVarN.f330584a.remove(bVar);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() throws Resources.NotFoundException {
        this.f188110i = this.f186947d.f315264l.getIntExtra("add_scene", 0);
        this.f188111m = this.f186947d.f315264l.getIntExtra("key_chat_unread", 0);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().a(this.f188122x);
        nt0.n8.b().m().add(this.f188123y);
        u0(this.D);
        m0();
        B();
        I0();
        A0();
        q0();
        this.f188118t = true;
        String strV = this.f186947d.v();
        fc fcVar = new fc(this);
        if (nt0.s1.w() && !com.tencent.mm.sdk.platformtools.x8.K0(strV)) {
            if (com.tencent.mm.sdk.platformtools.r4.H("room_upgrade_to_wework").getBoolean(strV, false)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "handleAssociateOpenImChatroom %s member isHandle", strV);
                return;
            }
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(strV);
            if (e2VarG0 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "handleAssociateOpenImChatroom %s member is null", strV);
            } else {
                nt0.s1.s(strV, e2VarG0.field_roomowner, e2VarG0.field_memberCount, e2VarG0.field_chatroomStatus, fcVar);
            }
        }
    }

    public void y0(CharSequence charSequence) {
        View viewFindViewById;
        if (com.tencent.mm.storage.d3.h4(this.f186947d.v()) || ((g2) ((hx4.n) this.f186947d.f315255c.a(hx4.n.class))).p0()) {
            this.f188114p.g(charSequence);
            nx4.c cVar = this.f186947d;
            cVar.f315264l.updateDescription(cVar.g().getString(R.string.b13, charSequence));
            return;
        }
        if (!com.tencent.mm.storage.d3.d4(this.f186947d.s().h1())) {
            SpannableString spannableStringIa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(this.f186947d.g(), charSequence, is4.a.h(this.f186947d.g(), R.dimen.k));
            this.f188114p.g(spannableStringIa);
            if (!com.tencent.mm.storage.d3.E4(this.f186947d.v()) && (viewFindViewById = this.f186947d.f315264l.findViewById(R.id.obp)) != null) {
                viewFindViewById.setOnClickListener(this.B);
            }
            nx4.c cVar2 = this.f186947d;
            cVar2.f315264l.updateDescription(cVar2.g().getString(R.string.b13, spannableStringIa));
            return;
        }
        mx0.b0 b0Var = (mx0.b0) bv4.n0.c(mx0.b0.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string = charSequence.toString();
        this.f186947d.s().V0();
        is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.k);
        ((ox0.i2) b0Var).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, string);
        this.f188114p.g(spannableStringI);
        nx4.c cVar3 = this.f186947d;
        cVar3.f315264l.updateDescription(cVar3.g().getString(R.string.b13, spannableStringI));
    }

    public void z0(boolean z16, View.OnClickListener onClickListener, String str) {
        com.tencent.mm.ui.j jVar = this.f188114p;
        if (onClickListener == null) {
            jVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ActionBarCustomArea", "setMMTitleGotoBtn, onClickListener is null", null);
            return;
        }
        TextView textView = jVar.f195786d;
        WeImageView weImageView = jVar.f195790h;
        WeImageView weImageView2 = jVar.f195793k;
        ViewGroup viewGroup = jVar.f195789g;
        ViewGroup viewGroup2 = jVar.f195792j;
        if (z16) {
            weImageView2.setVisibility(0);
            weImageView2.setIconColor(jVar.f195791i.getCurrentTextColor());
            weImageView2.setContentDescription(str);
            viewGroup2.setOnClickListener(onClickListener);
            com.tencent.mm.ui.tools.l6.a(viewGroup2);
            weImageView.setVisibility(8);
            viewGroup.setOnClickListener(null);
            viewGroup.setClickable(false);
            viewGroup.setFocusable(true);
            viewGroup.setOnTouchListener(null);
        } else {
            weImageView.setVisibility(0);
            weImageView.setIconColor(textView.getCurrentTextColor());
            weImageView.setContentDescription(str);
            viewGroup.setOnClickListener(onClickListener);
            com.tencent.mm.ui.tools.l6.a(viewGroup);
            weImageView2.setVisibility(8);
            viewGroup2.setOnClickListener(null);
            viewGroup2.setClickable(false);
            viewGroup2.setFocusable(true);
            viewGroup2.setOnTouchListener(null);
        }
        if (z16) {
            textView.post(new com.tencent.mm.ui.i(jVar));
        } else {
            textView.post(new com.tencent.mm.ui.h(jVar));
        }
    }
}

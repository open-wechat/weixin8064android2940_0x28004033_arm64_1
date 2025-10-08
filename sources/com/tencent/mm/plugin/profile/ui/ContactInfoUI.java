package com.tencent.mm.plugin.profile.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import bu0.x2;
import bv4.n0;
import bw.f0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.v;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.l;
import com.tencent.mm.plugin.profile.l1;
import com.tencent.mm.plugin.profile.ui.tab.ContactWidgetTabBizInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.span.x;
import com.tencent.mm.repairer.config.biztimeline.RepairerConfigBizOrientation;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.a7;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.kd;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import d05.z;
import d24.d;
import f64.q;
import fg3.g;
import ht4.o0;
import ht4.x0;
import ht4.y0;
import iw1.d0;
import iw1.e0;
import j45.a;
import j60.p;
import j64.e;
import ja0.k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import jc3.i;
import je0.c;
import kotlin.jvm.internal.o;
import nt0.n8;
import ot4.b;
import q14.h;
import r53.i3;
import rd5.t0;
import rg0.a2;
import rg0.j1;
import s35.k;
import s35.m;
import s35.n;
import s44.i0;
import s44.l0;
import s44.r1;
import s53.m0;
import s53.s;
import tw4.u7;
import x51.f;
import x90.u;
import yf3.a1;
import yf3.b1;
import yf3.b5;
import yf3.d1;
import yf3.e1;
import yf3.f1;
import yf3.g1;
import yf3.h1;
import yf3.i1;
import yf3.k1;
import yf3.n1;
import yf3.o1;
import yf3.q0;
import yf3.z0;

@a2
/* loaded from: classes7.dex */
public class ContactInfoUI extends MMPreference implements o0, m0, u0, h, l0, s, x0, a {
    public static final /* synthetic */ int U = 0;
    public View K;
    public View L;
    public View R;

    /* renamed from: e */
    public r f144909e;

    /* renamed from: f */
    public vo4.a f144910f;

    /* renamed from: g */
    public NormalProfileHeaderPreference f144911g;

    /* renamed from: h */
    public boolean f144912h;

    /* renamed from: i */
    public boolean f144913i;

    /* renamed from: m */
    public int f144914m;
    private k mStatusBarHeightCallback;

    /* renamed from: n */
    public String f144915n;

    /* renamed from: o */
    public d3 f144916o;

    /* renamed from: p */
    public byte[] f144917p;

    /* renamed from: q */
    public String f144918q = null;

    /* renamed from: r */
    public String f144919r = "";

    /* renamed from: s */
    public String f144920s = "";

    /* renamed from: t */
    public PullDownListView f144921t = null;

    /* renamed from: u */
    public boolean f144922u = false;

    /* renamed from: v */
    public boolean f144923v = false;

    /* renamed from: w */
    public boolean f144924w = false;

    /* renamed from: x */
    public boolean f144925x = false;

    /* renamed from: y */
    public boolean f144926y = false;

    /* renamed from: z */
    public boolean f144927z = false;
    public long A = 0;
    public int B = 0;
    public boolean C = false;
    public final int D = 3;
    public int E = 0;
    public int F = 0;
    public r3 G = null;
    public boolean H = false;
    public final PullDownListView.IPullDownCallback I = new f1(this);

    /* renamed from: J */
    public final x f144908J = new g1(this);
    public ContactWidgetTabBizInfo M = null;
    public int N = 1;
    public String P = "";
    public long Q = 0;
    public final View.OnLayoutChangeListener S = new b1(this);
    public Runnable T = null;

    @Override // s44.l0
    public void E5(boolean z16) {
        View view = this.R;
        if (view == null) {
            m2.j("MicroMsg.ContactInfoUI", "changeStatusBgVisibility: ", null);
            return;
        }
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactInfoUI", "changeStatusBgVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/ContactInfoUI", "changeStatusBgVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/ContactInfoUI", "changeStatusBgVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/ContactInfoUI", "changeStatusBgVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // s44.l0
    public void G2() {
        m2.j("MicroMsg.ContactInfoUI", "statusUIHasStatus", null);
        this.f144924w = true;
        PullDownListView pullDownListView = this.f144921t;
        if (pullDownListView == null || !pullDownListView.f198739J) {
            return;
        }
        W6();
    }

    public final void M6(int i16) {
        try {
            View view = this.R;
            if (view == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            if (layoutParams.topMargin != i16) {
                layoutParams.topMargin = i16;
                this.R.setLayoutParams(layoutParams);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.ContactInfoUI", th6, "adjustStatusBgPosition", new Object[0]);
        }
    }

    public final View N6(View view, n1 n1Var) {
        if (n1Var.apply(view).booleanValue()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View viewN6 = N6(viewGroup.getChildAt(i16), n1Var);
            if (viewN6 != null) {
                return viewN6;
            }
        }
        return null;
    }

    public final void O6() {
        if (this.K == null || !m.f351716g) {
            return;
        }
        m mVarB = m.b(this);
        mVarB.f(this.mStatusBarHeightCallback);
        i1 i1Var = new i1(this);
        this.mStatusBarHeightCallback = i1Var;
        mVarB.d(i1Var);
        getWindow().getDecorView().requestApplyInsets();
        n.e(getWindow());
    }

    public final i0 P6() {
        NormalProfileHeaderPreference normalProfileHeaderPreference;
        r rVar = this.f144909e;
        if (rVar == null || (normalProfileHeaderPreference = (NormalProfileHeaderPreference) ((h0) rVar).h("contact_profile_header_normal")) == null) {
            return null;
        }
        return normalProfileHeaderPreference.X();
    }

    /* JADX WARN: Removed duplicated region for block: B:359:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0435  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q6(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.ContactInfoUI.Q6(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R6() {
        /*
            r3 = this;
            boolean r0 = r3.f144925x
            if (r0 == 0) goto L20
            java.lang.Class<ja0.k0> r0 = ja0.k0.class
            bv4.m r0 = bv4.n0.c(r0)
            ja0.k0 r0 = (ja0.k0) r0
            android.content.Intent r1 = r3.getIntent()
            java.lang.String r2 = "Contact_User"
            java.lang.String r1 = r1.getStringExtra(r2)
            ia0.f1 r0 = (ia0.f1) r0
            boolean r0 = r0.Ba(r1)
            if (r0 == 0) goto L20
            r0 = 1
            goto L21
        L20:
            r0 = 0
        L21:
            r3.f144924w = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.ContactInfoUI.R6():void");
    }

    @Override // s44.l0
    public void S5() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.jlw);
        if (relativeLayout == null) {
            return;
        }
        m2.j("MicroMsg.ContactInfoUI", "addStatusBackPreview: ", null);
        ((e) z.f207384a.a(this).a(e.class)).N3();
        String stringExtra = getIntent().getStringExtra("Contact_User");
        AppCompatActivity activity = getContext();
        o.g(activity, "activity");
        ((e) z.f207384a.a(activity).a(e.class)).B3(getSupportFragmentManager(), relativeLayout, stringExtra, "SCENE_CONTACT_PROFILE", true);
    }

    public final void S6() {
        PullDownListView pullDownListView;
        if (this.f144926y) {
            u7.makeText(a3.f181960a, getResources().getString(R.string.jn0), 0).show();
        } else {
            if (!this.f144923v || (pullDownListView = this.f144921t) == null) {
                return;
            }
            pullDownListView.o();
        }
    }

    public final void T6() {
        RelativeLayout relativeLayout;
        if (this.f144922u || !this.f144925x || (this.f144910f instanceof ContactWidgetTabBizInfo)) {
            return;
        }
        d3 d3Var = this.f144916o;
        if (d3Var == null || !d3.g4(d3Var.h1())) {
            d3 d3Var2 = this.f144916o;
            if ((d3Var2 == null || !d3.d4(d3Var2.h1())) && (relativeLayout = (RelativeLayout) findViewById(R.id.jlw)) != null) {
                boolean z16 = x8.f182599a;
                m2.j("MicroMsg.ContactInfoUI", "setupStory %s stack %s", this, c4.b(true));
                this.f144922u = true;
                this.f144921t = (PullDownListView) getListView();
                ((ia0.f1) ((k0) n0.c(k0.class))).Fa(getContext(), this.f144921t);
                this.f144921t.setBackground(lk.d(getContext(), R.attr.hf));
                R6();
                if (this.f144925x) {
                    this.f144921t.setBackground(null);
                    this.f144921t.f198765z = this.I;
                    View view = new View(this);
                    this.R = view;
                    view.setId(R.id.s1d);
                    relativeLayout.addView(view, 0);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    layoutParams.topMargin = nk.b(getContext()).x;
                    view.setBackgroundColor(getResources().getColor(R.color.a));
                    String stringExtra = getIntent().getStringExtra("Contact_User");
                    AppCompatActivity activity = getContext();
                    o.g(activity, "activity");
                    z zVar = z.f207384a;
                    ((e) zVar.a(activity).a(e.class)).f277670r = this;
                    AppCompatActivity activity2 = getContext();
                    o.g(activity2, "activity");
                    e eVar = (e) zVar.a(activity2).a(e.class);
                    eVar.getClass();
                    m2.j(eVar.f277659d, "addDBNotifyListener: " + stringExtra, null);
                    if (stringExtra != null) {
                        new t54.s(stringExtra, eVar);
                    }
                    if (this.f144924w) {
                        S5();
                        G2();
                    } else {
                        o1();
                    }
                }
                this.f144921t.setNavigationBarHeight(nk.c(getContext()));
                d.f207630d.f57998e = 3L;
            }
        }
    }

    public final void U6() {
        if (eo.h.c(19)) {
            getWindow().clearFlags(201327616);
        } else {
            getWindow().clearFlags(1024);
        }
    }

    public final void V6(String str) {
        if (x8.K0(this.f144918q) || this.f144914m != 15) {
            return;
        }
        v9 v9VarG0 = ((x9) n8.b().C()).G0(str);
        boolean z16 = !TextUtils.equals(v9VarG0.field_conPhone, this.f144918q);
        m2.j("MicroMsg.ContactInfoUI", "trySavePhoneToStranger isMobilePhoneChanged:%s cur:%s mobile:%s", Boolean.valueOf(z16), v9VarG0.field_conPhone, this.f144918q);
        if (z16) {
            v9 v9Var = new v9();
            v9Var.field_conRemark = "";
            if (str == null) {
                str = "";
            }
            v9Var.field_encryptUsername = str;
            v9Var.field_conRemark = v9VarG0.field_conRemark;
            v9Var.field_conDescription = v9VarG0.field_conDescription;
            v9Var.field_contactLabels = v9VarG0.field_contactLabels;
            v9Var.field_conPhone = this.f144918q;
            m2.j("MicroMsg.ContactInfoUI", "trySavePhoneToStranger mobilePhone replace finish ret:%s", Boolean.valueOf(((x9) n8.b().C()).replace(v9Var)));
        }
        if (x8.K0(this.f144918q) || this.f144914m != 15) {
            return;
        }
        m2.j("MicroMsg.ContactInfoUI", "set MM_ADDSCENE_SEARCH_PHONE source", null);
        this.f144916o.j3(15);
    }

    public final void W6() {
        NormalProfileHeaderPreference normalProfileHeaderPreference;
        m2.j("MicroMsg.ContactInfoUI", "updateUIByStory: %s %s %s %s", Boolean.valueOf(this.f144922u), Boolean.valueOf(this.f144923v), Boolean.valueOf(this.f144925x), Boolean.valueOf(this.f144924w));
        if (this.f144923v && !this.f144926y) {
            O6();
            setActionbarColor(getContext().getResources().getColor(R.color.a9e));
            setMMTitle("");
            PullDownListView pullDownListView = this.f144921t;
            if (pullDownListView != null) {
                pullDownListView.setBackground(lk.d(getContext(), R.attr.hf));
                this.f144921t.setSupportOverscroll(true);
            }
            View view = this.L;
            if (view != null) {
                view.setOnClickListener(new d1(this));
            }
        } else if (!this.f144924w || this.f144926y) {
            setActionbarColor(getContext().getResources().getColor(R.color.c));
            setMMTitle("");
            PullDownListView pullDownListView2 = this.f144921t;
            if (pullDownListView2 != null) {
                pullDownListView2.setBackground(lk.d(getContext(), R.attr.hg));
                this.f144921t.setSupportOverscroll(false);
            }
            View view2 = this.K;
            if (view2 != null) {
                view2.setPadding(0, 0, 0, 0);
            }
            if (getBounceView() != null) {
                getBounceView().setBounceEnabled(true);
            }
        } else {
            O6();
            setActionbarColor(getContext().getResources().getColor(R.color.a9e));
            setMMTitle("");
            PullDownListView pullDownListView3 = this.f144921t;
            if (pullDownListView3 != null) {
                pullDownListView3.setBackground(null);
                d3 d3Var = this.f144916o;
                if (d3Var != null) {
                    d3Var.getClass();
                }
                AppCompatActivity activity = getContext();
                o.g(activity, "activity");
                this.f144921t.setSupportOverscroll(((e) z.f207384a.a(activity).a(e.class)).L3());
            }
            View view3 = this.L;
            if (view3 != null) {
                view3.setOnClickListener(new e1(this));
            }
            if (getBounceView() != null) {
                getBounceView().setBounceEnabled(false);
            }
        }
        PullDownListView pullDownListView4 = this.f144921t;
        if (pullDownListView4 != null) {
            if (this.f144924w) {
                pullDownListView4.setSelector(R.color.a);
            } else {
                pullDownListView4.setSelector(R.color.a9e);
            }
        }
        View view4 = this.L;
        int height = view4 != null ? view4.getHeight() : 0;
        r rVar = this.f144909e;
        if (rVar != null && (normalProfileHeaderPreference = (NormalProfileHeaderPreference) ((h0) rVar).h("contact_profile_header_normal")) != null) {
            normalProfileHeaderPreference.a0(this.f144923v && !this.f144926y, height, this.f144924w && !this.f144926y);
        }
        setNavigationbarColor(getContext().getResources().getColor(R.color.a));
    }

    @Override // q14.h
    public void X1() {
        m2.j("MicroMsg.ContactInfoUI", "story_cat storyUINoStory", null);
        this.f144923v = false;
        PullDownListView pullDownListView = this.f144921t;
        if (pullDownListView != null && !pullDownListView.f198739J) {
            showTitleView();
            U6();
            this.f144921t.n();
        }
        W6();
    }

    @Override // q14.h
    public void Y0() {
        m2.j("MicroMsg.ContactInfoUI", "story_cat storyUIBackPressed", null);
        this.f144921t.n();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        Runnable runnable = this.T;
        if (runnable != null) {
            runnable.run();
            return;
        }
        d dVar = d.f207627a;
        d.f207630d.f57998e = 0L;
        super.finish();
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        if (obj == null) {
            m2.j("MicroMsg.ContactInfoUI", "onNotifyChange obj not String event:%d stg:%s obj:%s", Integer.valueOf(i16), y0Var, obj);
            return;
        }
        if ((y0Var instanceof h7) && (obj instanceof String)) {
            onNotifyChange((String) obj, null);
            return;
        }
        if ((y0Var instanceof r2) && (obj instanceof y2) && this.f144916o != null) {
            y2 y2Var = y2.USERINFO_REPORT_LAST_TIME_REPORT_DYNACFG_VER_LONG;
            if ("USERINFO_ADD_CONTACT_BY_WEWORK_USERNAME_STRING_SYNC".equals(obj.toString())) {
                onNotifyChange(this.f144916o.h1(), null);
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public View getBottomView() {
        return super.getBottomView();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        vo4.a aVar = this.f144910f;
        if (aVar == null || !((aVar instanceof b5) || (aVar instanceof ContactWidgetTabBizInfo))) {
            return super.getForceOrientation();
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigBizOrientation()) == 1) {
            return super.getForceOrientation();
        }
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public b getIdentString() {
        d3 d3Var = this.f144916o;
        if (d3Var == null || ((int) d3Var.f61774x2) == 0 || x8.K0(d3Var.h1())) {
            return new b("");
        }
        if (this.f144916o.o2()) {
            return new b("_bizContact");
        }
        String strH1 = this.f144916o.h1();
        m2.j("MicroMsg.ContactInfoUI", "getIdentityString %s", strH1);
        rd5.u0 u0Var = t0.f344539d;
        k1 k1Var = new k1(this, strH1);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        return new b(t0Var.l(k1Var, 0L));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public View getLayoutView() {
        return kd.f195872c.a("LayoutsForLauncherUI").a(LayoutInflater.from(getContext()), R.layout.dpx, null, false);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.a9;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet(super.importUIComponents());
        hashSet.add(q0.class);
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:497:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:693:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0930  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x093b  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x097d  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x098b  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 2712
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.ContactInfoUI.initView():void");
    }

    @Override // s44.l0
    public void o1() {
        m2.j("MicroMsg.ContactInfoUI", "statusUINoStatus", null);
        this.f144924w = false;
        PullDownListView pullDownListView = this.f144921t;
        if (pullDownListView != null && !pullDownListView.f198739J) {
            showTitleView();
            U6();
            this.f144921t.n();
        }
        W6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent != null) {
            getIntent().putExtra("CONTACT_INFO_UI_SOURCE", intent.getIntExtra("CONTACT_INFO_UI_SOURCE", -1));
        }
        if (i17 == -1 && intent != null && intent.getBooleanExtra("_delete_ok_", false)) {
            setResult(-1, getIntent().putExtra("_delete_ok_", true));
            finish();
        } else {
            vo4.a aVar = this.f144910f;
            if (aVar != null) {
                aVar.onActivityResult(i16, i17, intent);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        g.b(this.f144916o.h1(), v.CTRL_INDEX, this.f144914m, this.A, getIntent());
        vo4.a aVar = this.f144910f;
        if (((aVar instanceof vo4.b) && ((vo4.b) aVar).onBackPress()) || getSupportFragmentManager().isDestroyed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        d3 d3Var;
        RelativeLayout relativeLayout;
        super.onConfigurationChanged(configuration);
        m2.j("MicroMsg.ContactInfoUI", "onConfigurationChanged: ", null);
        this.f144926y = !s44.e.c(this);
        PullDownListView pullDownListView = this.f144921t;
        if (pullDownListView != null && !pullDownListView.f198739J) {
            pullDownListView.n();
        }
        if (!(this.f144910f instanceof ContactWidgetTabBizInfo) && (((d3Var = this.f144916o) == null || !d3.g4(d3Var.h1())) && this.f144924w && (relativeLayout = (RelativeLayout) findViewById(R.id.jlw)) != null)) {
            m2.j("MicroMsg.ContactInfoUI", "reSetupStory: ", null);
            ((e) z.f207384a.a(this).a(e.class)).N3();
            View view = this.R;
            if (view != null) {
                relativeLayout.removeView(view);
            }
            this.f144922u = false;
            T6();
        }
        W6();
        i0 i0VarP6 = P6();
        if (i0VarP6 != null) {
            i0VarP6.o2(getIntent().getStringExtra("Contact_User"));
        }
        vo4.a aVar = this.f144910f;
        if ((aVar instanceof b5) || (aVar instanceof ContactWidgetTabBizInfo)) {
            setRequestedOrientation(1);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f144925x = r1.f();
        R6();
        h7 h7VarR = n8.b().r();
        String stringExtra = getIntent().getStringExtra("Contact_User");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        ((o3) h7VarR).m(stringExtra);
        this.f144923v = false;
        if (this.f144925x) {
            this.f144923v = false;
        }
        if (this.f144923v || this.f144924w) {
            customfixStatusbar(true);
        }
        super.onCreate(bundle);
        r4.H("SnsMMKV").C("SnsMMKVSnsUI", true);
        this.N = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_biz_show_profile_with_contact, 1);
        this.f144926y = !s44.e.c(this);
        this.A = System.currentTimeMillis();
        View viewFindViewById = findViewById(R.id.ei);
        this.K = viewFindViewById;
        if (viewFindViewById != null) {
            this.L = viewFindViewById.findViewById(R.id.el);
        }
        W6();
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1024 | 256);
        this.f144918q = getIntent().getStringExtra("Contact_Search_Mobile");
        m2.j("MicroMsg.ContactInfoUI", "onCreate MMCore.accHasReady[%b] mobilePhone:%s", Boolean.valueOf(j1.a()), this.f144918q);
        if (!j1.b().m()) {
            finish();
            return;
        }
        ((u1) ((i3) j1.s(i3.class))).fa().a(this);
        j1.u().d().a(this);
        ((x9) n8.b().C()).f183900e.a(this, null);
        ((a7) n8.b().u()).f183231e.a(this, null);
        initView();
        hideActionbarLine();
        vo4.a aVar = this.f144910f;
        if (aVar instanceof vo4.b) {
            ((vo4.b) aVar).onCreate();
        }
        d dVar = d.f207627a;
        d.f207630d.f57999f = l1.aa(getIntent());
        j1.i();
        j1.n().f345592b.a(f.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.a(291, this);
        vo4.a aVar2 = this.f144910f;
        if ((aVar2 instanceof b5) || (aVar2 instanceof ContactWidgetTabBizInfo)) {
            setRequestedOrientation(1);
        }
        kq1.a aVar3 = (kq1.a) ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Ld(this, qq1.c.ContactInfoUI);
        aVar3.sd(this, qq1.a.Profile);
        aVar3.da(this, new h1(this));
        if (d3.G3(this.f144916o.h1())) {
            int intExtra = getIntent().getIntExtra("chat_from_scene", 0);
            HashMap map = new HashMap();
            map.put("page_id", 50179);
            map.put("page_name", "yuanbao_profile_page");
            map.put("chat_name", this.f144916o.h1());
            map.put("enter_type", Integer.valueOf(f0.a(intExtra)));
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("session_in", map, 34004);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        r4.H("SnsMMKV").C("SnsMMKVSnsUI", false);
        d.f207630d.f57999f = 0L;
        if (j1.b().m()) {
            ((u1) ((i3) j1.s(i3.class))).fa().e(this);
            j1.u().d().e(this);
            ((x9) n8.b().C()).f183900e.j(this);
            ((a7) n8.b().u()).f183231e.j(this);
        }
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(this.f144910f == null);
        m2.j("MicroMsg.ContactInfoUI", "onDestroy bodyWidget is null?%s", objArr);
        vo4.a aVar = this.f144910f;
        if (aVar != null) {
            aVar.onDetach();
        }
        vo4.a aVar2 = this.f144910f;
        if (aVar2 instanceof vo4.b) {
            ((vo4.b) aVar2).onDestroy();
        }
        if (cw3.q0.d() != null) {
            ((com.tencent.mm.plugin.sns.model.i1) cw3.q0.d()).O(this);
        }
        super.onDestroy();
        j1.i();
        j1.n().f345592b.s(f.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.s(291, this);
        l1.fa(getIntent(), 18, 1, this.f144916o.h1());
        g0.INSTANCE.c(17283, Integer.valueOf(l1.aa(getIntent())), this.f144916o.h1(), Boolean.valueOf(this.f144923v), Boolean.FALSE, Integer.valueOf(this.f144916o.L), 0);
        r3 r3Var = this.G;
        if (r3Var != null) {
            r3Var.dismiss();
            this.G = null;
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        new q3().post(new o1(this, str));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        AppCompatActivity activity = getContext();
        o.g(activity, "activity");
        if (((e) z.f207384a.a(activity).a(e.class)).C3()) {
            m2.j("MicroMsg.ContactInfoUI", "onPause: skip", null);
            super.onPause();
            return;
        }
        x2.Ka().remove(this);
        super.onPause();
        j1.e().f(new yf3.j1(this));
        if (getIntent().getBooleanExtra("key_from_wesport_right_newtips", false)) {
            ((i60.m) ((p) n0.c(p.class))).getClass();
            i.ga().m(3, getActivityBrowseTimeMs());
        } else if (getIntent().getBooleanExtra("key_from_wesport_plugin_newtips", false)) {
            ((i60.m) ((p) n0.c(p.class))).getClass();
            i.ga().m(1, getActivityBrowseTimeMs());
        }
        U6();
        PullDownListView pullDownListView = this.f144921t;
        if (pullDownListView != null) {
            pullDownListView.n();
        }
        vo4.a aVar = this.f144910f;
        if ((aVar instanceof b5) || (aVar instanceof ContactWidgetTabBizInfo)) {
            aVar.onDetach();
        }
        vo4.a aVar2 = this.f144910f;
        if (aVar2 instanceof vo4.b) {
            ((vo4.b) aVar2).onPause();
        }
        ((w90.e) ((u) n0.c(u.class))).ma(this.f144908J);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        String str = preference.f186190q;
        m2.j("MicroMsg.ContactInfoUI", str + " item has been clicked!", null);
        vo4.a aVar = this.f144910f;
        if (aVar != null) {
            aVar.b(str);
        }
        if (preference.f186190q.equals("contact_info_sns")) {
            l1.fa(getIntent(), 3, 1, this.f144916o.h1());
        } else if (preference.f186190q.equals("contact_info_more")) {
            l1.fa(getIntent(), 6, 1, this.f144916o.h1());
        }
        int intExtra = getIntent().getIntExtra("contact_sns_page", 0);
        if (intExtra != 1 && intExtra != 2) {
            m2.j("MicroMsg.ContactInfoUI", "reportSns33050 page:%d", Integer.valueOf(intExtra));
        } else if (preference.f186190q.equals("contact_profile_sns") || preference.f186190q.equals("contact_profile_send")) {
            HashMap map = new HashMap();
            if (preference.f186190q.equals("contact_profile_sns")) {
                map.put("jump_dst", 2);
            } else if (preference.f186190q.equals("contact_profile_send")) {
                map.put("jump_dst", 1);
            }
            map.put("sessionid_sns", ((by1.g) ((iw1.f0) n0.c(iw1.f0.class))).sa());
            if (fz3.d.f234378a.v()) {
                map.put("feed_fold_type", 2);
            } else {
                map.put("feed_fold_type", 1);
            }
            map.put("is_ws_block", 0);
            map.put("is_ws", 0);
            if (intExtra == 1) {
                map.put("jump_scene", 1);
                if (getIntent().getBooleanExtra("contact_sns_is_ws", false)) {
                    map.put("is_ws_block", 1);
                    map.put("is_ws", 1);
                }
            } else if (intExtra == 2) {
                map.put("jump_scene", 2);
                map.put("is_ws", 1);
            }
            map.put("sns_objecttype", getIntent().getIntExtra("contact_sns_feed_type", 0) + "");
            map.put("username_sns", getIntent().getStringExtra("contact_sns_publish_user"));
            map.put("publishid_sns", getIntent().getStringExtra("contact_sns_feed_id"));
            m2.j("MicroMsg.ContactInfoUI", "report 33050:%s", map.toString());
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("sns_jump", map, 33050);
        }
        if (preference instanceof NormalProfileHeaderPreference) {
            S6();
        }
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.ContactInfoUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.ContactInfoUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        int i17 = R.string.hhn;
        if (i16 != 19) {
            if (i16 != 82) {
                return;
            }
            if (iArr[0] != 0) {
                tw4.e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new a1(this), null);
                return;
            }
            NormalUserFooterPreference normalUserFooterPreference = (NormalUserFooterPreference) ((h0) this.f144909e).h("contact_info_footer_normal");
            if (normalUserFooterPreference != null) {
                normalUserFooterPreference.T();
                return;
            }
            return;
        }
        if (iArr[0] == 0) {
            NormalUserFooterPreference normalUserFooterPreference2 = (NormalUserFooterPreference) ((h0) this.f144909e).h("contact_info_footer_normal");
            if (normalUserFooterPreference2 != null) {
                normalUserFooterPreference2.V();
                return;
            }
            return;
        }
        if ("android.permission.CAMERA".equals(strArr[0])) {
            i17 = R.string.hh8;
        }
        if (iArr[0] == 0) {
            return;
        }
        tw4.e1.B(this, getString(i17), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new yf3.y0(this), new z0(this));
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        AppCompatActivity activity = getContext();
        o.g(activity, "activity");
        if (((e) z.f207384a.a(activity).a(e.class)).C3()) {
            m2.j("MicroMsg.ContactInfoUI", "onResume: skip", null);
            super.onResume();
            return;
        }
        x2.Ka().add(this);
        super.onResume();
        View focusedChild = ((ViewGroup) getContentView()).getFocusedChild();
        if (focusedChild != null) {
            focusedChild.clearFocus();
            m2.j("MicroMsg.ContactInfoUI", "try to clear focus. id:%s", Integer.valueOf(focusedChild.getId()));
        }
        r rVar = this.f144909e;
        if (rVar != null) {
            NormalProfileHeaderPreference normalProfileHeaderPreference = (NormalProfileHeaderPreference) ((h0) rVar).h("contact_profile_header_normal");
            this.f144911g = normalProfileHeaderPreference;
            if (normalProfileHeaderPreference != null) {
                View view = this.L;
                this.f144911g.a0(this.f144923v, view != null ? view.getHeight() : 0, this.f144924w);
            }
        }
        vo4.a aVar = this.f144910f;
        if ((aVar instanceof b5) || (aVar instanceof ContactWidgetTabBizInfo)) {
            aVar.R(this.f144909e, this.f144916o, this.f144912h, this.f144914m);
        }
        vo4.a aVar2 = this.f144910f;
        if (aVar2 instanceof vo4.b) {
            ((vo4.b) aVar2).onResume();
        }
        ((w90.e) ((u) n0.c(u.class))).aa(this.f144908J);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        d3 d3Var;
        n1Var.getType();
        if (273 == n1Var.getType() && (d3Var = this.f144916o) != null && (this.f144910f instanceof l)) {
            d3Var.h1();
            s.e.a(n1Var);
            throw null;
        }
        if (291 != n1Var.getType() || this.f144916o == null) {
            return;
        }
        new q3().post(new o1(this, this.f144916o.h1()));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        ((s44.z0) n0.c(s44.z0.class)).getClass();
        hashSet.add(q.class);
        ((s44.z0) n0.c(s44.z0.class)).getClass();
        hashSet.add(f64.i.class);
        ((k0) n0.c(k0.class)).getClass();
        hashSet.add(e.class);
        hashSet.add(r75.h1.class);
    }

    @Override // q14.h
    public void z2() {
        m2.j("MicroMsg.ContactInfoUI", "story_cat storyUIHasStory", null);
        this.f144923v = true;
        PullDownListView pullDownListView = this.f144921t;
        if (pullDownListView == null || !pullDownListView.f198739J) {
            return;
        }
        W6();
    }
}

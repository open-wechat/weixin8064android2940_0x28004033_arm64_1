package k83;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.modeltalkroom.MultiTalkGroup;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkAddMembersUI;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;
import com.tencent.mm.plugin.multitalk.ui.widget.MultiTalkControlIconLayout;
import com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.uf;
import com.tencent.mm.ui.vd;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import tw4.u7;

/* loaded from: classes13.dex */
public class a5 implements View.OnClickListener, rt.e0, com.tencent.mm.plugin.multitalk.model.k, pd4.b {
    public final MultiTalkControlIconLayout A;
    public final int B;
    public final int C;
    public final RelativeLayout D;
    public final RelativeLayout E;
    public final ConstraintLayout F;
    public final RelativeLayout G;
    public final CollapseView H;
    public boolean K;
    public final int P;
    public final FrameLayout Q;
    public final RelativeLayout R;
    public o83.a S;
    public final Runnable T;
    public final com.tencent.mm.sdk.platformtools.e4 U;
    public long V;
    public pd4.c W;
    public boolean X;

    /* renamed from: d, reason: collision with root package name */
    public final MultiTalkMainUI f287289d;

    /* renamed from: e, reason: collision with root package name */
    public final View f287290e;

    /* renamed from: f, reason: collision with root package name */
    public final RecyclerView f287291f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.multitalk.model.j f287292g;

    /* renamed from: h, reason: collision with root package name */
    public final GridLayoutManager f287293h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f287294i;

    /* renamed from: m, reason: collision with root package name */
    public final View f287295m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f287296n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f287297o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f287298p;

    /* renamed from: q, reason: collision with root package name */
    public final View f287299q;

    /* renamed from: r, reason: collision with root package name */
    public final WeImageButton f287300r;

    /* renamed from: s, reason: collision with root package name */
    public final WeImageView f287301s;

    /* renamed from: t, reason: collision with root package name */
    public final View f287302t;

    /* renamed from: u, reason: collision with root package name */
    public final View f287303u;

    /* renamed from: v, reason: collision with root package name */
    public final View f287304v;

    /* renamed from: w, reason: collision with root package name */
    public final View f287305w;

    /* renamed from: x, reason: collision with root package name */
    public final j83.a f287306x;

    /* renamed from: y, reason: collision with root package name */
    public final MultiTalkControlIconLayout f287307y;

    /* renamed from: z, reason: collision with root package name */
    public final MultiTalkControlIconLayout f287308z;
    public ArrayList I = new ArrayList();

    /* renamed from: J, reason: collision with root package name */
    public ArrayList f287288J = new ArrayList();
    public boolean L = false;
    public boolean M = true;
    public final int N = 15;

    public a5(MultiTalkMainUI multiTalkMainUI) {
        this.P = 0;
        u4 u4Var = new u4(this);
        this.T = new x4(this);
        this.U = new com.tencent.mm.sdk.platformtools.e4("MultiTalkTimer", (com.tencent.mm.sdk.platformtools.d4) new m4(this), false);
        this.X = true;
        this.f287289d = multiTalkMainUI;
        int i16 = oj.h(multiTalkMainUI).x;
        this.B = i16;
        int iB = is4.a.b(multiTalkMainUI, 52) + i16 + oj.p(multiTalkMainUI);
        this.C = iB;
        this.f287294i = (TextView) multiTalkMainUI.findViewById(R.id.o7z);
        this.f287295m = multiTalkMainUI.findViewById(R.id.ofr);
        this.f287296n = (TextView) multiTalkMainUI.findViewById(R.id.odf);
        this.f287299q = multiTalkMainUI.findViewById(R.id.nyf);
        int iK = is4.a.k(multiTalkMainUI) - is4.a.b(multiTalkMainUI, com.tencent.mm.plugin.appbrand.jsapi.pay.e2.CTRL_INDEX);
        this.P = iK;
        this.D = (RelativeLayout) multiTalkMainUI.findViewById(R.id.cib);
        this.E = (RelativeLayout) multiTalkMainUI.findViewById(R.id.gwx);
        ConstraintLayout constraintLayout = (ConstraintLayout) multiTalkMainUI.getLayoutInflater().inflate(R.layout.f45332c35, (ViewGroup) null, false);
        this.F = constraintLayout;
        RelativeLayout relativeLayout = (RelativeLayout) multiTalkMainUI.getLayoutInflater().inflate(R.layout.f45331c34, (ViewGroup) null, false);
        this.G = relativeLayout;
        ImageButton imageButton = (ImageButton) relativeLayout.findViewById(R.id.nye);
        RecyclerView recyclerView = (RecyclerView) multiTalkMainUI.findViewById(R.id.nyg);
        this.f287291f = recyclerView;
        FrameLayout frameLayout = (FrameLayout) multiTalkMainUI.findViewById(R.id.nyc);
        this.Q = frameLayout;
        com.tencent.mm.plugin.multitalk.model.j jVarM = com.tencent.mm.plugin.multitalk.model.e3.sa().m();
        this.f287292g = jVarM;
        this.R = (RelativeLayout) multiTalkMainUI.findViewById(R.id.mb7);
        View viewFindViewById = multiTalkMainUI.findViewById(R.id.ofh);
        this.f287290e = viewFindViewById;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.topMargin = oj.p(multiTalkMainUI) + is4.a.b(multiTalkMainUI, 12);
        viewFindViewById.setLayoutParams(layoutParams);
        ((RelativeLayout.LayoutParams) frameLayout.getLayoutParams()).topMargin = is4.a.b(multiTalkMainUI, 52) + oj.p(multiTalkMainUI);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(multiTalkMainUI, 3);
        this.f287293h = gridLayoutManager;
        d dVar = new d(multiTalkMainUI);
        recyclerView.setLayoutManager(gridLayoutManager);
        gridLayoutManager.B = new q4(this, dVar);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) recyclerView.getLayoutParams();
        if (iK > i16) {
            layoutParams2.width = i16;
            layoutParams2.height = iB;
        } else {
            layoutParams2.width = iK;
            layoutParams2.height = is4.a.b(multiTalkMainUI, 52) + iK + oj.p(multiTalkMainUI);
            layoutParams2.addRule(14);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "mAvatarLastHeight is %s and talkingAvatarContainerWidth is %s", Integer.valueOf(iK), Integer.valueOf(i16));
        recyclerView.setLayoutParams(layoutParams2);
        dVar.f287340p = jVarM;
        recyclerView.setAdapter(dVar);
        recyclerView.setOnScrollListener(new r4(this));
        jVarM.k(recyclerView, frameLayout, multiTalkMainUI, this);
        WeImageButton weImageButton = (WeImageButton) multiTalkMainUI.findViewById(R.id.jwj);
        this.f287300r = weImageButton;
        WeImageView weImageView = (WeImageView) multiTalkMainUI.findViewById(R.id.b1g);
        this.f287301s = weImageView;
        View viewFindViewById2 = multiTalkMainUI.findViewById(R.id.jvx);
        this.f287302t = viewFindViewById2;
        viewFindViewById2.setBackground(gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_outlined_add, -1));
        View viewFindViewById3 = multiTalkMainUI.findViewById(R.id.f42386jx1);
        this.f287303u = viewFindViewById3;
        View viewFindViewById4 = multiTalkMainUI.findViewById(R.id.f42375jv0);
        this.f287304v = viewFindViewById4;
        this.f287306x = new j83.a(multiTalkMainUI, viewFindViewById3, "screenShare", viewFindViewById4);
        viewFindViewById3.setBackground(gk.e(multiTalkMainUI, R.raw.icons_outlined_board, multiTalkMainUI.getResources().getColor(R.color.f35393an)));
        viewFindViewById2.bringToFront();
        viewFindViewById2.setOnClickListener(this);
        MultiTalkControlIconLayout multiTalkControlIconLayout = (MultiTalkControlIconLayout) constraintLayout.findViewById(R.id.jxe);
        this.f287307y = multiTalkControlIconLayout;
        multiTalkControlIconLayout.setIconEnabled(com.tencent.mm.plugin.multitalk.model.e3.sa().z());
        multiTalkControlIconLayout.setOnClickListener(u4Var);
        MultiTalkControlIconLayout multiTalkControlIconLayout2 = (MultiTalkControlIconLayout) constraintLayout.findViewById(R.id.jwo);
        this.f287308z = multiTalkControlIconLayout2;
        multiTalkControlIconLayout2.setOnClickListener(new s4(this));
        MultiTalkControlIconLayout multiTalkControlIconLayout3 = (MultiTalkControlIconLayout) constraintLayout.findViewById(R.id.jwb);
        this.A = multiTalkControlIconLayout3;
        multiTalkControlIconLayout3.setOnClickListener(new t4(this));
        this.H = (CollapseView) multiTalkMainUI.findViewById(R.id.gqk);
        View viewFindViewById5 = relativeLayout.findViewById(R.id.jw9);
        this.f287305w = viewFindViewById5;
        multiTalkControlIconLayout2.setChecked(!com.tencent.mm.plugin.multitalk.model.e3.sa().f141352e);
        multiTalkControlIconLayout3.setChecked(com.tencent.mm.plugin.multitalk.model.e3.sa().f141353f);
        multiTalkControlIconLayout.setChecked(com.tencent.mm.plugin.multitalk.model.e3.sa().B());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "talkingAvatarContainerHeight %d", Integer.valueOf(iB));
        imageButton.setOnClickListener(this);
        weImageButton.bringToFront();
        weImageButton.setOnClickListener(this);
        weImageButton.setImageDrawable(gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_outlined_mini_windows_new, -1));
        weImageButton.setIconColor(-1);
        viewFindViewById3.setOnClickListener(this);
        viewFindViewById5.setOnClickListener(this);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().a(this);
        weImageView.setOnClickListener(this);
        if (oj.y() || uf.d(multiTalkMainUI.getTaskId())) {
            weImageView.setVisibility(0);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(weImageView, "split_view_icon");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(weImageView, 40, 26430);
        }
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().B()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById5, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "<init>", "(Lcom/tencent/mm/plugin/multitalk/ui/MultiTalkMainUI;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "<init>", "(Lcom/tencent/mm/plugin/multitalk/ui/MultiTalkMainUI;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            x();
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById5, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "<init>", "(Lcom/tencent/mm/plugin/multitalk/ui/MultiTalkMainUI;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "<init>", "(Lcom/tencent/mm/plugin/multitalk/ui/MultiTalkMainUI;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J != null) {
            boolean z16 = !com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J.E();
            if (multiTalkControlIconLayout3 != null) {
                multiTalkControlIconLayout3.setEnabled(z16);
                multiTalkControlIconLayout3.setIconEnabled(z16);
            }
        }
        y();
    }

    @Override // rt.e0
    public void U(String wxUserName) {
        MultitalkFrameView multitalkFrameView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "notifyChanged %s", wxUserName);
        com.tencent.mm.plugin.multitalk.model.j jVar = this.f287292g;
        jVar.getClass();
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        j jVarG = jVar.g(wxUserName);
        if (jVarG == null || (multitalkFrameView = jVarG.f287450d) == null) {
            return;
        }
        multitalkFrameView.k();
    }

    public void b(int i16) {
        ImageButton imageButton;
        o83.a aVar = this.S;
        if (aVar != null) {
            aVar.f317320e = i16;
            m83.b0 b0Var = aVar.f317321f;
            if (b0Var != null && b0Var.f303376m != i16) {
                b0Var.f303376m = i16;
                m83.z zVar = b0Var.f303373g;
                if (zVar != null) {
                    zVar.a(i16);
                }
            }
            CollapseView collapseView = this.H;
            if (collapseView != null && (imageButton = collapseView.f141511s) != null) {
                imageButton.setRotation(360 - i16);
            }
            View view = this.f287305w;
            if (view != null) {
                view.setRotation(i16);
            }
            MultiTalkControlIconLayout multiTalkControlIconLayout = this.f287307y;
            if (multiTalkControlIconLayout != null) {
                multiTalkControlIconLayout.f141519e.setRotation(v2helper.VOIP_ENC_HEIGHT_LV1 - i16);
            }
            MultiTalkControlIconLayout multiTalkControlIconLayout2 = this.A;
            if (multiTalkControlIconLayout2 != null) {
                multiTalkControlIconLayout2.f141519e.setRotation(v2helper.VOIP_ENC_HEIGHT_LV1 - i16);
            }
            MultiTalkControlIconLayout multiTalkControlIconLayout3 = this.f287308z;
            if (multiTalkControlIconLayout3 != null) {
                multiTalkControlIconLayout3.f141519e.setRotation(v2helper.VOIP_ENC_HEIGHT_LV1 - i16);
            }
        }
    }

    public void c() {
        MultiTalkControlIconLayout multiTalkControlIconLayout = this.f287307y;
        if (multiTalkControlIconLayout == null || !multiTalkControlIconLayout.a()) {
            return;
        }
        v(false);
        com.tencent.mm.plugin.multitalk.model.e3.sa().Z(1, com.tencent.mm.plugin.multitalk.model.e3.sa().f141358m);
        com.tencent.mm.plugin.multitalk.model.u0.a(6);
        com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE.F();
        r83.g gVar = r83.g.f343355a;
        r83.g.f343373s.a();
        MultiTalkMainUI multiTalkMainUI = this.f287289d;
        u7.m(multiTalkMainUI, multiTalkMainUI.getResources().getString(R.string.ibf));
        com.tencent.mm.plugin.multitalk.model.e3.Ca().getClass();
    }

    @Override // pd4.b
    public void d(int i16) {
        if (com.tencent.mm.plugin.multitalk.model.e3.aa().c()) {
            com.tencent.mm.plugin.multitalk.model.e3.aa().getClass();
        }
    }

    public void e() {
        View view = this.f287299q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "dismissTalkingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "dismissTalkingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f287302t;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "dismissTalkingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "dismissTalkingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f287303u;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "dismissTalkingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "dismissTalkingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f287304v;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "dismissTalkingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "dismissTalkingUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void f(boolean z16) {
        View view = this.f287302t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideActionView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideActionView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f287303u;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideActionView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideActionView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f287304v;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideActionView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideActionView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z16) {
            this.f287300r.setVisibility(8);
        }
        this.f287301s.setVisibility(8);
    }

    public void g() {
        if (this.S != null) {
            b(0);
            m83.b0 b0Var = this.S.f317321f;
            if (b0Var != null) {
                b0Var.g();
            }
            this.S.g(this.R);
            this.S = null;
            z(true);
        }
    }

    public void h() {
        View view = this.f287299q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideGradientView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideGradientView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f287295m;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideGradientView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "hideGradientView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void i(MultiTalkGroup multiTalkGroup) {
        MultiTalkMainUI multiTalkMainUI = this.f287289d;
        if (multiTalkMainUI.M6()) {
            return;
        }
        com.tencent.mm.plugin.multitalk.model.j jVar = this.f287292g;
        if (jVar.j()) {
            return;
        }
        if (!jVar.j()) {
            View view = this.f287299q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f287307y.setIconEnabled(com.tencent.mm.plugin.multitalk.model.e3.sa().z());
            View view2 = this.f287302t;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!com.tencent.mm.plugin.multitalk.model.e3.sa().z()) {
                View view3 = this.f287303u;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f287304v;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (multiTalkMainUI.M6()) {
                View view5 = this.f287303u;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view6 = this.f287304v;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view7 = this.f287302t;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (com.tencent.mm.sdk.platformtools.z.f182626k) {
                View view8 = this.f287303u;
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (r83.j.a()) {
                    View view9 = this.f287304v;
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(8);
                    Collections.reverse(arrayList9);
                    ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(view9, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "inflateTalkingUI", "(Lcom/tencent/mm/modeltalkroom/MultiTalkGroup;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                    jc3.i.ga().k(this.f287306x);
                }
            }
        }
        t(multiTalkGroup, true);
        jVar.k(this.f287291f, this.Q, multiTalkMainUI, this);
        y();
    }

    public void j() {
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J != null) {
            boolean z16 = !com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J.E();
            MultiTalkControlIconLayout multiTalkControlIconLayout = this.A;
            if (multiTalkControlIconLayout != null) {
                multiTalkControlIconLayout.setEnabled(z16);
                multiTalkControlIconLayout.setIconEnabled(z16);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(boolean r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.a5.k(boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(java.util.HashSet r12) {
        /*
            r11 = this;
            com.tencent.mm.plugin.multitalk.model.j r0 = r11.f287292g
            r0.getClass()
            java.lang.String r1 = "videoUserSet"
            kotlin.jvm.internal.o.g(r12, r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r12}
            java.lang.String r2 = "openMemberToVideo, %s"
            java.lang.String r3 = "AvatarViewManager"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r1)
            k83.d r1 = r0.f141207i
            r2 = 0
            if (r1 == 0) goto Le2
            java.util.concurrent.CopyOnWriteArrayList r1 = r1.f287332e
            if (r1 == 0) goto Le2
            java.util.Iterator r1 = r1.iterator()
        L23:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Le2
            java.lang.Object r4 = r1.next()
            s73.c r4 = (s73.c) r4
            com.tencent.mm.modeltalkroom.MultiTalkGroupMember r5 = r4.f353541a
            java.lang.String r5 = r5.f67488d
            java.lang.String r6 = "usrName"
            kotlin.jvm.internal.o.f(r5, r6)
            k83.j r5 = r0.g(r5)
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L89
            com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView r5 = r5.f287450d
            if (r5 == 0) goto L89
            java.lang.String r9 = nt0.w1.s()
            java.lang.String r10 = r5.getF141535m()
            boolean r9 = kotlin.jvm.internal.o.b(r9, r10)
            if (r9 != 0) goto L5b
            boolean r9 = r5.j()
            if (r9 != 0) goto L5b
            r9 = r7
            goto L5c
        L5b:
            r9 = r2
        L5c:
            if (r9 == 0) goto L5f
            goto L60
        L5f:
            r5 = r8
        L60:
            if (r5 == 0) goto L89
            java.lang.String r9 = r5.getF141535m()
            boolean r9 = r12.contains(r9)
            if (r9 == 0) goto L7f
            k83.c5 r9 = r5.status
            k83.c5 r10 = k83.c5.f287326d
            if (r9 != r10) goto L74
            r9 = r7
            goto L75
        L74:
            r9 = r2
        L75:
            if (r9 == 0) goto L86
            java.lang.String r5 = r5.getF141535m()
            r0.l(r5, r7)
            goto L86
        L7f:
            java.lang.String r5 = r5.getF141535m()
            r0.l(r5, r2)
        L86:
            oh5.f0 r5 = oh5.f0.f319900a
            goto L8a
        L89:
            r5 = r8
        L8a:
            if (r5 != 0) goto L23
            java.lang.String r5 = "UI not ready, just init state"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r8)
            com.tencent.mm.modeltalkroom.MultiTalkGroupMember r4 = r4.f353541a
            java.lang.String r5 = r4.f67488d
            boolean r5 = r12.contains(r5)
            if (r5 == 0) goto L23
            java.lang.String r5 = nt0.w1.s()
            java.lang.String r9 = r4.f67488d
            boolean r5 = kotlin.jvm.internal.o.b(r5, r9)
            if (r5 != 0) goto L23
            com.tencent.mm.plugin.multitalk.model.v0 r5 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            com.tencent.mm.plugin.multitalk.model.k2 r5 = r5.o()
            java.util.ArrayList r5 = r5.f141228c
            if (r5 == 0) goto Lbd
            java.lang.String r9 = r4.f67488d
            boolean r5 = r5.contains(r9)
            if (r5 != r7) goto Lbd
            r5 = r7
            goto Lbe
        Lbd:
            r5 = r2
        Lbe:
            if (r5 != 0) goto L23
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r9 = "init "
            r5.<init>(r9)
            java.lang.String r9 = r4.f67488d
            r5.append(r9)
            java.lang.String r9 = " to VIDEO_SMALL"
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r8)
            java.lang.String r4 = r4.f67488d
            kotlin.jvm.internal.o.f(r4, r6)
            r0.l(r4, r7)
            goto L23
        Le2:
            r11.z(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.a5.l(java.util.HashSet):void");
    }

    public void m() {
        View view = this.f287302t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showActionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showActionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f287300r.setVisibility(0);
        if (oj.y() || uf.d(this.f287289d.getTaskId())) {
            this.f287301s.setVisibility(0);
        }
        if (com.tencent.mm.sdk.platformtools.z.f182626k) {
            View view2 = this.f287303u;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showActionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showActionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!r83.j.a()) {
                ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                jc3.i.ga().k(this.f287306x);
                return;
            }
            View view3 = this.f287304v;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showActionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showActionView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void n(int i16, boolean z16) {
        this.f287296n.setVisibility(i16);
        TextView textView = this.f287294i;
        if (i16 != 0) {
            textView.setVisibility(0);
            return;
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.U;
        e4Var.d();
        e4Var.removeCallbacksAndMessages(null);
        if (z16) {
            e4Var.c(5000L, 5000L);
        }
        textView.setVisibility(8);
    }

    public final void o() {
        MultiTalkControlIconLayout multiTalkControlIconLayout;
        boolean z16 = this.L;
        CollapseView collapseView = this.H;
        if (!z16) {
            this.L = true;
            collapseView.setVisibility(0);
            collapseView.getClass();
            Boolean bool = Boolean.TRUE;
            RelativeLayout relativeLayout = this.G;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollapseView", "setCollapseContent, animate:%s, collapseView:%s", bool, relativeLayout);
            if (collapseView.f141508p != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollapseView", "setCollapseContent already has collapseView", null);
            } else {
                if (((ViewGroup) relativeLayout.getParent()) != null) {
                    ((ViewGroup) relativeLayout.getParent()).removeView(relativeLayout);
                }
                collapseView.f141508p = relativeLayout;
                collapseView.f141503h.addView(relativeLayout);
                ImageButton imageButton = (ImageButton) relativeLayout.findViewById(R.id.nye);
                collapseView.f141511s = imageButton;
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageButton.getLayoutParams();
                int i16 = i1.f287443o;
                layoutParams.width = i16;
                layoutParams.height = i16;
                layoutParams.bottomMargin = i1.f287436h;
                collapseView.f141511s.setLayoutParams(layoutParams);
            }
            MultiTalkMainUI multiTalkMainUI = this.f287289d;
            int height = multiTalkMainUI.K6().findViewById(R.id.nyd).getHeight();
            collapseView.getClass();
            Integer numValueOf = Integer.valueOf(height);
            ConstraintLayout constraintLayout = this.F;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollapseView", "setContent animate:%s, controlView:%s, height:%s", bool, constraintLayout, numValueOf);
            if (collapseView.f141507o != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollapseView", "setContent already have content layout", null);
            } else {
                if (constraintLayout.getParent() != null) {
                    ((ViewGroup) constraintLayout.getParent()).removeView(constraintLayout);
                }
                collapseView.f141507o = constraintLayout;
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.gravity = 17;
                collapseView.f141504i.addView(collapseView.f141507o, layoutParams2);
                collapseView.f141504i.setVisibility(0);
                collapseView.f141504i.setVisibility(0);
                collapseView.setAlpha(0.0f);
                collapseView.f141502g.setAlpha(0.0f);
                collapseView.animate().alpha(1.0f).setDuration(500L).setListener(new n(collapseView));
            }
            RecyclerView recyclerView = this.f287291f;
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) recyclerView.getLayoutParams();
            int i17 = this.P;
            int i18 = this.B;
            if (i17 > i18) {
                layoutParams3.height = ((i18 / 3) * 5) + is4.a.b(multiTalkMainUI, 52) + oj.p(multiTalkMainUI);
            } else {
                layoutParams3.height = ((i17 / 3) * 5) + oj.p(multiTalkMainUI);
            }
            recyclerView.setLayoutParams(layoutParams3);
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) collapseView.findViewById(R.id.m7i).getLayoutParams();
            layoutParams4.bottomMargin = nk.c(multiTalkMainUI);
            collapseView.findViewById(R.id.m7i).setLayoutParams(layoutParams4);
            if (com.tencent.mm.plugin.multitalk.model.e3.sa().y() && (multiTalkControlIconLayout = this.f287307y) != null && !multiTalkControlIconLayout.a()) {
                com.tencent.mm.plugin.multitalk.model.e3.sa().Z(1, com.tencent.mm.plugin.multitalk.model.e3.sa().f141358m);
            }
        }
        TextView textView = this.f287297o;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = this.f287298p;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.f287297o = collapseView.f141505m;
        ImageView imageView2 = collapseView.f141506n;
        this.f287298p = imageView2;
        imageView2.setImageDrawable(gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_filled_arrow, -1));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!this.X) {
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getId() == R.id.nye) {
            com.tencent.mm.plugin.multitalk.model.e3.sa().f(true, false);
            Context context = view.getContext();
            if (context != null && !((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(context)) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                g4 g4Var = new g4(this);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(g4Var, 2000L, false);
            }
        } else if (view.getId() == R.id.jwj) {
            if (this.f287292g.j()) {
                m();
                this.H.e();
                this.f287292g.f();
                z(true);
            } else {
                com.tencent.mm.plugin.multitalk.model.u0.f141335a++;
                com.tencent.mm.plugin.multitalk.model.e3.sa().C(true);
                com.tencent.mm.plugin.multitalk.model.u0.a(8);
            }
        } else if (view.getId() == R.id.jw9) {
            com.tencent.mm.plugin.multitalk.model.e3.aa().a();
            com.tencent.mm.plugin.multitalk.model.e3.aa().getClass();
            com.tencent.mm.plugin.multitalk.model.u0.a(7);
            x();
        } else if (view.getId() == R.id.jvx) {
            com.tencent.mm.plugin.multitalk.model.u0.f141339e++;
            MultiTalkMainUI multiTalkMainUI = this.f287289d;
            if (!multiTalkMainUI.f141437x) {
                multiTalkMainUI.f141437x = true;
                Intent intent = new Intent(multiTalkMainUI, (Class<?>) MultiTalkAddMembersUI.class);
                ArrayList arrayList2 = new ArrayList();
                if (com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t != null) {
                    for (MultiTalkGroupMember multiTalkGroupMember : com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t.f67487i) {
                        int i16 = multiTalkGroupMember.f67490f;
                        if (i16 == 10 || i16 == 1) {
                            arrayList2.add(multiTalkGroupMember.f67488d);
                        }
                    }
                    intent.putExtra("titile", multiTalkMainUI.getString(R.string.h0z));
                    intent.putExtra("chatroomName", com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t.f67484f);
                    intent.putExtra("always_select_contact", x8.c1(arrayList2, ","));
                    intent.putExtra("key_need_gallery", false);
                    multiTalkMainUI.startActivityForResult(intent, 1);
                }
            }
        } else if (view.getId() == R.id.f42386jx1) {
            r83.g gVar = r83.g.f343355a;
            r83.g.f343357c = System.currentTimeMillis();
            gVar.b(1, 1);
            if (r83.j.a()) {
                com.tencent.mm.plugin.multitalk.model.u0.f141340f++;
                if (com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t != null) {
                    String str = com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t.f67482d;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProjectReportHelper", "markClickFileScreenProject", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 0L, 1L);
                this.f287289d.L6();
            } else {
                if (this.f287304v.getVisibility() != 0) {
                    com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(this.f287289d, 2, 3, false);
                    o3Var.w(this.f287289d.getResources().getString(R.string.f46425vi));
                    o3Var.v(1);
                    o3Var.x(Color.parseColor("#07C160"));
                    o3Var.i(R.layout.cia);
                    o3Var.F = new h4(this, o3Var);
                    o3Var.A();
                } else {
                    View view2 = this.f287304v;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    com.tencent.mm.ui.widget.dialog.o3 o3Var2 = new com.tencent.mm.ui.widget.dialog.o3(this.f287289d, 1, 3, false);
                    o3Var2.m(this.f287289d.getResources().getString(R.string.f46319sg), this.f287289d.getResources().getString(R.string.ibn));
                    o3Var2.u(Color.parseColor("#07C160"));
                    o3Var2.o(0);
                    o3Var2.i(R.layout.cia);
                    i4 i4Var = new i4(this, o3Var2);
                    j4 j4Var = new j4(this, o3Var2);
                    o3Var2.D = i4Var;
                    o3Var2.E = j4Var;
                    o3Var2.A();
                }
                ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                jc3.i.ga().a(35);
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("mmkv_screen_project_info");
                kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
                r4VarH.putBoolean("screen_project_has_been_educated", true);
            }
        } else if (view.getId() == R.id.b1g) {
            vd.f(this.f287289d.getTaskId(), new k4(this));
            this.f287289d.f141434u = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public void p(int i16) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        MultiTalkMainUI multiTalkMainUI = this.f287289d;
        ((WindowManager) multiTalkMainUI.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        if (displayMetrics.heightPixels / displayMetrics.density <= 540.0f) {
            u7.n(multiTalkMainUI, multiTalkMainUI.getString(R.string.k_y));
            return;
        }
        if (this.f287297o != null) {
            if (multiTalkMainUI.findViewById(R.id.k6o) != null) {
                multiTalkMainUI.findViewById(R.id.k6o).setOnClickListener(null);
            }
            CollapseView collapseView = this.H;
            if (collapseView != null) {
                collapseView.setLinkToAutoMobileListener(null);
            }
            if (this.L) {
                collapseView.setLinkToAutoMobileListener(new y4(this));
            } else if (multiTalkMainUI.findViewById(R.id.k6o) != null) {
                multiTalkMainUI.findViewById(R.id.k6o).setOnClickListener(new f4(this));
            }
            this.f287298p.setVisibility(0);
            this.f287297o.setVisibility(0);
            this.f287297o.setText(R.string.k_y);
            Runnable runnable = this.T;
            multiTalkMainUI.f141428o.removeCallbacks(runnable);
            multiTalkMainUI.f141428o.postDelayed(runnable, i16 * 1000);
        }
    }

    public void q(int i16) {
        if (com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE.s()) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            MultiTalkMainUI multiTalkMainUI = this.f287289d;
            ((WindowManager) multiTalkMainUI.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            if (displayMetrics.heightPixels / displayMetrics.density <= 540.0f) {
                u7.n(multiTalkMainUI, multiTalkMainUI.getString(R.string.k_x));
                return;
            }
            if (multiTalkMainUI.findViewById(R.id.k6o) != null) {
                multiTalkMainUI.findViewById(R.id.k6o).setOnClickListener(null);
            }
            CollapseView collapseView = this.H;
            if (collapseView != null) {
                collapseView.setLinkToAutoMobileListener(null);
            }
            if (this.L) {
                collapseView.setLinkToAutoMobileListener(new v4(this));
            } else if (multiTalkMainUI.findViewById(R.id.k6o) != null) {
                multiTalkMainUI.findViewById(R.id.k6o).setOnClickListener(new w4(this));
            }
            this.f287298p.setVisibility(8);
            this.f287297o.setVisibility(0);
            this.f287297o.setText(R.string.k_x);
            Runnable runnable = this.T;
            multiTalkMainUI.f141428o.removeCallbacks(runnable);
            multiTalkMainUI.f141428o.postDelayed(runnable, i16 * 1000);
        }
    }

    public void r(String str, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            n(8, z16);
        } else {
            this.f287296n.setText(str);
            n(0, z16);
        }
    }

    public void s() {
        if (this.M) {
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(150L);
        alphaAnimation2.setDuration(150L);
        this.M = true;
        this.f287295m.setAnimation(alphaAnimation);
        View view = this.f287295m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f287290e.setAnimation(alphaAnimation);
        View view2 = this.f287290e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "showScreenCastPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        CollapseView collapseView = this.H;
        collapseView.setAnimation(alphaAnimation2);
        collapseView.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02a2 A[Catch: all -> 0x030f, TryCatch #1 {, blocks: (B:73:0x0222, B:74:0x0236, B:76:0x023c, B:78:0x0244, B:80:0x024b, B:85:0x0258, B:87:0x025c, B:100:0x02a2, B:102:0x02bd, B:105:0x02c5, B:106:0x02d1, B:108:0x02d7, B:113:0x02e4, B:114:0x02e9, B:104:0x02c3, B:92:0x0269, B:94:0x026d, B:96:0x0287, B:99:0x028f, B:98:0x028d, B:115:0x02f2, B:116:0x02f5, B:117:0x02f6, B:118:0x02fb, B:120:0x0309, B:124:0x030d, B:125:0x030e, B:119:0x02fc), top: B:199:0x0222, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0269 A[Catch: all -> 0x030f, TryCatch #1 {, blocks: (B:73:0x0222, B:74:0x0236, B:76:0x023c, B:78:0x0244, B:80:0x024b, B:85:0x0258, B:87:0x025c, B:100:0x02a2, B:102:0x02bd, B:105:0x02c5, B:106:0x02d1, B:108:0x02d7, B:113:0x02e4, B:114:0x02e9, B:104:0x02c3, B:92:0x0269, B:94:0x026d, B:96:0x0287, B:99:0x028f, B:98:0x028d, B:115:0x02f2, B:116:0x02f5, B:117:0x02f6, B:118:0x02fb, B:120:0x0309, B:124:0x030d, B:125:0x030e, B:119:0x02fc), top: B:199:0x0222, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(com.tencent.mm.modeltalkroom.MultiTalkGroup r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 1117
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.a5.t(com.tencent.mm.modeltalkroom.MultiTalkGroup, boolean):void");
    }

    public void u(boolean z16) {
        if (!z16) {
            this.V = System.currentTimeMillis();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "start capture render", null);
        com.tencent.mm.plugin.multitalk.model.s0 s0VarAa = com.tencent.mm.plugin.multitalk.model.e3.aa();
        s0VarAa.getClass();
        com.tencent.mm.plugin.multitalk.model.s0.h(s0VarAa, false, 1, null);
        if (this.W == null) {
            this.W = new pd4.c(this);
        }
        com.tencent.mm.plugin.multitalk.model.e3.aa().getClass();
    }

    public void v(boolean z16) {
        if (!z16 && this.V != 0 && System.currentTimeMillis() - this.V > 0 && com.tencent.mm.plugin.multitalk.model.e3.sa().z()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.V;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12728, Long.valueOf(jCurrentTimeMillis > 1000 ? jCurrentTimeMillis / 1000 : 1L), com.tencent.mm.plugin.multitalk.model.o2.e(com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t));
            this.V = 0L;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.plugin.multitalk.model.s0 s0VarAa = com.tencent.mm.plugin.multitalk.model.e3.aa();
        s0VarAa.getClass();
        com.tencent.mm.plugin.multitalk.model.s0.j(s0VarAa, false, 1, null);
    }

    public final void w(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        TextView textView = this.f287294i;
        View view = this.f287295m;
        WeImageButton weImageButton = this.f287300r;
        MultiTalkMainUI multiTalkMainUI = this.f287289d;
        if (zBooleanValue) {
            weImageButton.setImageDrawable(gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_filled_back, -1));
            weImageButton.setIconColor(-1);
            view.getLayoutParams().height = is4.a.b(multiTalkMainUI, 52) + oj.p(multiTalkMainUI);
            view.setBackgroundColor(multiTalkMainUI.getResources().getColor(R.color.f35702jg));
            textView.setVisibility(4);
            View view2 = this.f287302t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f287303u;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        weImageButton.setImageDrawable(gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_outlined_mini_windows_new, -1));
        weImageButton.setIconColor(-1);
        view.getLayoutParams().height = is4.a.a(multiTalkMainUI, multiTalkMainUI.getResources().getDimension(R.dimen.a5n));
        view.setBackground(multiTalkMainUI.getResources().getDrawable(R.drawable.aqk));
        textView.setVisibility(0);
        View view4 = this.f287302t;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!com.tencent.mm.sdk.platformtools.z.f182626k) {
            View view5 = this.f287303u;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f287304v;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view7 = this.f287303u;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!r83.j.a()) {
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().k(this.f287306x);
            return;
        }
        View view8 = this.f287304v;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic", "switchTopControlStyle", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void x() {
        boolean zE = com.tencent.mm.plugin.multitalk.model.e3.aa().e();
        MultiTalkMainUI multiTalkMainUI = this.f287289d;
        View view = this.f287305w;
        if (zE) {
            view.setContentDescription(multiTalkMainUI.getString(R.string.h1s));
        } else {
            view.setContentDescription(multiTalkMainUI.getString(R.string.f48394h11));
        }
    }

    public final void y() {
        MultiTalkControlIconLayout multiTalkControlIconLayout = this.A;
        if (multiTalkControlIconLayout.isEnabled()) {
            com.tencent.mm.plugin.multitalk.model.v0 v0VarSa = com.tencent.mm.plugin.multitalk.model.e3.sa();
            boolean zA = multiTalkControlIconLayout.a();
            v0VarSa.getClass();
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MT.MultiTalkManager", "setHandsFreeUIStatus: %s", Boolean.valueOf(zA));
            v0VarSa.f141354g = zA;
        }
    }

    public void z(boolean z16) {
        GridLayoutManager gridLayoutManager;
        ArrayList arrayList;
        MultitalkFrameView multitalkFrameView;
        RecyclerView recyclerView = this.f287291f;
        if (recyclerView.getAdapter() == null || (gridLayoutManager = this.f287293h) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList2.clear();
        arrayList3.clear();
        d dVar = (d) recyclerView.getAdapter();
        int iT = gridLayoutManager.t();
        int i16 = iT == 0 ? 0 : iT - dVar.f287338n;
        int iX = (gridLayoutManager.x() - dVar.f287338n) - dVar.f287339o;
        if (i16 >= 0 && iX >= 0) {
            while (i16 <= iX) {
                j jVarG = this.f287292g.g(((s73.c) dVar.f287332e.get(i16)).f353541a.f67488d);
                if (jVarG != null && (multitalkFrameView = jVarG.f287450d) != null) {
                    if ((multitalkFrameView.status == c5.f287327e) || multitalkFrameView.j()) {
                        int iC = r83.j.c(jVarG.f287450d.getF141535m());
                        arrayList2.add(Integer.valueOf(iC));
                        int iX2 = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE.x(iC);
                        arrayList3.add(Integer.valueOf((iX2 == 102 || iX2 == 101) ? 1 : 0));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "memberIds is %s", Integer.valueOf(iC));
                    }
                }
                i16++;
            }
        } else if (recyclerView.getAdapter() != null) {
            Iterator it = ((d) recyclerView.getAdapter()).f287332e.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                s73.c cVar = (s73.c) it.next();
                boolean z17 = cVar.f353544d;
                int i18 = this.N;
                if (z17 && i17 < i18) {
                    int iC2 = r83.j.c(cVar.f353541a.f67488d);
                    arrayList2.add(Integer.valueOf(iC2));
                    int iX3 = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE.x(iC2);
                    arrayList3.add(Integer.valueOf((iX3 == 102 || iX3 == 101) ? 1 : 0));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "memberIds is %s", Integer.valueOf(iC2));
                }
                if (i17 >= i18) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        if (!(!z16 && (arrayList = this.I) != null && arrayList2.containsAll(arrayList) && this.I.containsAll(arrayList2) && arrayList3.containsAll(this.f287288J) && this.f287288J.containsAll(arrayList3)) && !com.tencent.mm.plugin.multitalk.model.e3.sa().m().j()) {
            com.tencent.mm.plugin.multitalk.ilinkservice.i4 i4Var = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE;
            i4Var.getClass();
            i4Var.H(new com.tencent.mm.plugin.multitalk.ilinkservice.g3(i4Var, arrayList2, false));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "ilink subscribeByUserMids ok, mids:" + arrayList2, null);
        }
        this.I = arrayList2;
        this.f287288J = arrayList3;
    }
}

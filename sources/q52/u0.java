package q52;

import android.content.Context;
import android.graphics.Point;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b32.s1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.m5;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderPostAnnounceItemsView;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import ph5.c1;
import rg0.j1;
import wq4.rf2;
import wq4.vf2;

/* loaded from: classes6.dex */
public final class u0 {

    /* renamed from: t, reason: collision with root package name */
    public static final String f333280t;

    /* renamed from: u, reason: collision with root package name */
    public static final float f333281u;

    /* renamed from: a, reason: collision with root package name */
    public final Context f333282a;

    /* renamed from: b, reason: collision with root package name */
    public final int f333283b;

    /* renamed from: c, reason: collision with root package name */
    public final long f333284c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f333285d;

    /* renamed from: e, reason: collision with root package name */
    public final int f333286e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f333287f;

    /* renamed from: g, reason: collision with root package name */
    public o9.i f333288g;

    /* renamed from: h, reason: collision with root package name */
    public BottomSheetBehavior f333289h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.m f333290i;

    /* renamed from: j, reason: collision with root package name */
    public int f333291j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f333292k;

    /* renamed from: l, reason: collision with root package name */
    public di5.l f333293l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f333294m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f333295n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f333296o;

    /* renamed from: p, reason: collision with root package name */
    public final int f333297p;

    /* renamed from: q, reason: collision with root package name */
    public vf2 f333298q;

    /* renamed from: r, reason: collision with root package name */
    public di5.a f333299r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f333300s;

    static {
        a20 a20Var = a20.f118939a;
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderPostOriginRuleUrl");
        if (strD == null) {
            strD = "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/GzdzwPjCFZDCZkmI";
        }
        m2.j("FinderConfig", "FINDER_POST_ORIGIN_RULE_URL info = ".concat(strD), null);
        f333280t = strD;
        Point pointB = nk.b(a3.f181960a);
        int i16 = pointB.x;
        int i17 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z16) {
            if (i17 >= i16) {
                i16 = i17;
            }
            i17 = i16;
        }
        f333281u = i17 * 0.75f;
    }

    public u0(Context context, int i16, long j16, String exportId, boolean z16, int i17) {
        rf2 rf2Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(exportId, "exportId");
        this.f333282a = context;
        this.f333283b = i16;
        this.f333284c = j16;
        this.f333285d = z16;
        this.f333286e = i17;
        this.f333291j = -1;
        this.f333292k = new ArrayList();
        s1 s1VarB = b32.h.f11556a.b(np2.c.e(context));
        boolean z17 = true;
        int integer = 0;
        if (((s1VarB != null ? s1VarB.field_additionalFlag : 0L) & 64) != 64) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.f119182q3).getValue()).p()).intValue() != 1) {
                z17 = false;
            }
        }
        this.f333294m = z17;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119197r3).getValue()).p()).intValue();
        if (iIntValue != 3) {
            integer = iIntValue;
        } else {
            q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
            if (bVarT != null && (rf2Var = (rf2) bVarT.D0().getCustom(28)) != null) {
                integer = rf2Var.getInteger(2);
            }
        }
        this.f333297p = integer;
    }

    public static final void a(u0 u0Var, String str) {
        if (u0Var.f333290i == null) {
            ep2.g gVar = new ep2.g(u0Var.f333282a);
            com.tencent.mm.plugin.finder.view.m mVar = new com.tencent.mm.plugin.finder.view.m(gVar, str);
            u0Var.f333290i = mVar;
            mVar.f124598g = new q0(u0Var, str);
            ScrollFrameLayout scrollFrameLayoutE = gVar.e();
            oj.o0(((TextView) scrollFrameLayoutE.findViewById(R.id.l0v)).getPaint(), 0.8f);
            Button button = (Button) scrollFrameLayoutE.findViewById(R.id.l0y);
            Button button2 = (Button) scrollFrameLayoutE.findViewById(R.id.l0x);
            View viewFindViewById = scrollFrameLayoutE.findViewById(R.id.l0z);
            float dimension = f333281u - scrollFrameLayoutE.getContext().getResources().getDimension(R.dimen.f36496ce);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = (int) dimension;
            viewFindViewById.setLayoutParams(layoutParams);
            button.setOnClickListener(new c0(u0Var));
            button2.setOnClickListener(new d0(u0Var));
        }
        com.tencent.mm.plugin.finder.view.m mVar2 = u0Var.f333290i;
        if (mVar2 != null) {
            m2.j("Finder.AnnounceWebViewDialogWrapper", "showDialog showAfterWebViewReady: %b, webViewReady: %b", Boolean.FALSE, Boolean.valueOf(mVar2.f124595d));
            m2.j("Finder.AnnounceWebViewDialogWrapper", "realShow", null);
            mVar2.f124592a.show();
        }
    }

    public final vf2 b() {
        rf2 rf2Var;
        LinkedList list;
        ArrayList arrayList = this.f333292k;
        int size = arrayList.size();
        int i16 = this.f333291j;
        Object obj = null;
        if (!(i16 >= 0 && i16 < size)) {
            return null;
        }
        Object obj2 = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        String str = (String) obj2;
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(this.f333282a), false, 2, null);
        if (bVarT == null || (rf2Var = (rf2) bVarT.D0().getCustom(28)) == null || (list = rf2Var.getList(0)) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (wk5.i0.o(((vf2) next).getString(1), str, false, 2, null)) {
                obj = next;
                break;
            }
        }
        return (vf2) obj;
    }

    public final void c(View view, String eventId) {
        String str = this.f333285d ? "upgrade_original_right" : "set_original_statement";
        m5 m5Var = m5.f96902a;
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("original_statement_type", Integer.valueOf(this.f333294m ? 1 : 0));
        vf2 vf2VarB = b();
        lVarArr[1] = new oh5.l("original_type", Integer.valueOf(vf2VarB != null ? vf2VarB.getInteger(0) : 0));
        lVarArr[2] = new oh5.l("feed_id", ah0.v.t(this.f333284c));
        lVarArr[3] = new oh5.l("original_statement_source_page", Integer.valueOf(this.f333286e));
        Map mapJ = c1.j(lVarArr);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        j42.o0.b(view, str, eventId, 0, mapJ, null, 20, null);
    }

    public final void d() {
        TextView textView;
        ArrayList arrayList = this.f333292k;
        int size = arrayList.size();
        int i16 = this.f333291j;
        boolean z16 = false;
        if (i16 >= 0 && i16 < size) {
            z16 = true;
        }
        if (!z16 || (textView = this.f333287f) == null) {
            return;
        }
        textView.setText((CharSequence) arrayList.get(i16));
    }

    public final void e(boolean z16) {
        String string;
        LinkedList list;
        Window window;
        View decorView;
        Window window2;
        View childAt;
        if (this.f333288g == null) {
            Context context = this.f333282a;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.b5y, (ViewGroup) null, false);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.ScrollView");
            ScrollView scrollView = (ScrollView) viewInflate;
            scrollView.setOnTouchListener(new e0(scrollView));
            TextView textView = (TextView) scrollView.findViewById(R.id.l19);
            oj.o0(textView.getPaint(), 0.8f);
            Button button = (Button) scrollView.findViewById(R.id.l1c);
            button.setEnabled(false);
            oj.o0(button.getPaint(), 0.8f);
            button.setOnClickListener(new n0(this, button));
            c(scrollView, "view_exp");
            TextView textView2 = (TextView) scrollView.findViewById(R.id.q9z);
            if (this.f333285d) {
                textView.setText(scrollView.getContext().getResources().getString(R.string.lke));
                button.setText(scrollView.getContext().getResources().getString(R.string.lkd));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
            View viewFindViewById = scrollView.findViewById(R.id.q9x);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new f0(this));
            }
            CheckBox checkBox = (CheckBox) scrollView.findViewById(R.id.f42688l14);
            checkBox.setOnCheckedChangeListener(new m0(this, button));
            NeatTextView neatTextView = (NeatTextView) scrollView.findViewById(R.id.l17);
            String string2 = scrollView.getContext().getResources().getString(R.string.f47871ew3);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = scrollView.getContext().getResources().getString(R.string.ew5);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String string4 = scrollView.getContext().getResources().getString(R.string.f47872ew4, string2, string3);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            SpannableString spannableString = new SpannableString(string4);
            int I = wk5.n0.I(string4, string2, 0, false, 6, null);
            spannableString.setSpan(new rj(string4, scrollView.getContext().getResources().getColor(R.color.Link_100), scrollView.getContext().getResources().getColor(R.color.a9e), false, false, new g0(this)), I, string2.length() + I, 17);
            int I2 = wk5.n0.I(string4, string3, 0, false, 6, null);
            spannableString.setSpan(new rj(string4, scrollView.getContext().getResources().getColor(R.color.Link_100), scrollView.getContext().getResources().getColor(R.color.a9e), false, false, new h0(this)), I2, string3.length() + I2, 17);
            FinderPostAnnounceItemsView finderPostAnnounceItemsView = (FinderPostAnnounceItemsView) scrollView.findViewById(R.id.f42687l13);
            boolean z17 = this.f333297p == 1;
            ArrayList arrayList = new ArrayList();
            String str = "";
            if (this.f333294m) {
                string = "";
            } else {
                string = finderPostAnnounceItemsView.getContext().getResources().getString(R.string.lk_);
                kotlin.jvm.internal.o.d(string);
            }
            arrayList.add(new oh5.o(finderPostAnnounceItemsView.getContext().getResources().getString(R.string.lka), string, new i0(finderPostAnnounceItemsView)));
            arrayList.add(new oh5.o(finderPostAnnounceItemsView.getContext().getResources().getString(R.string.lkc), "", null));
            arrayList.add(new oh5.o(finderPostAnnounceItemsView.getContext().getResources().getString(R.string.lkb), "", null));
            if (z17) {
                arrayList.add(new oh5.o(finderPostAnnounceItemsView.getContext().getResources().getString(R.string.mr6), finderPostAnnounceItemsView.getContext().getResources().getString(R.string.mr7), new j0(finderPostAnnounceItemsView)));
            }
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                oh5.o oVar = (oh5.o) next;
                Iterator it5 = it;
                String str2 = str;
                View viewInflate2 = ad.b(finderPostAnnounceItemsView.getContext()).inflate(R.layout.b5v, (ViewGroup) null, true);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                if (i16 != 0) {
                    layoutParams.topMargin = finderPostAnnounceItemsView.f123544d;
                }
                finderPostAnnounceItemsView.addView(viewInflate2, layoutParams);
                kotlin.jvm.internal.o.d(viewInflate2);
                ((TextView) viewInflate2.findViewById(R.id.l1g)).setText((CharSequence) oVar.f319915d);
                finderPostAnnounceItemsView.contentContainer = viewInflate2.findViewById(R.id.q9y);
                CharSequence charSequence = (CharSequence) oVar.f319916e;
                if (charSequence.length() > 0) {
                    View view = finderPostAnnounceItemsView.contentContainer;
                    if (view != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostAnnounceItemsView", "setAnnounceText", "(Landroid/view/View;Lkotlin/Triple;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderPostAnnounceItemsView", "setAnnounceText", "(Landroid/view/View;Lkotlin/Triple;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view2 = finderPostAnnounceItemsView.contentContainer;
                    if (view2 != null) {
                        view2.setOnClickListener((View.OnClickListener) oVar.f319917f);
                    }
                    ((TextView) viewInflate2.findViewById(R.id.l1e)).setText(charSequence);
                } else {
                    View view3 = finderPostAnnounceItemsView.contentContainer;
                    if (view3 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostAnnounceItemsView", "setAnnounceText", "(Landroid/view/View;Lkotlin/Triple;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/finder/view/FinderPostAnnounceItemsView", "setAnnounceText", "(Landroid/view/View;Lkotlin/Triple;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    it = it5;
                    str = str2;
                    i16 = i17;
                }
                it = it5;
                str = str2;
                i16 = i17;
            }
            String str3 = str;
            if (z17) {
                String string5 = finderPostAnnounceItemsView.getContext().getResources().getString(R.string.mr6);
                kotlin.jvm.internal.o.f(string5, "getString(...)");
                int childCount = finderPostAnnounceItemsView.getChildCount();
                int i18 = 0;
                while (true) {
                    if (i18 >= childCount) {
                        childAt = null;
                        break;
                    }
                    childAt = finderPostAnnounceItemsView.getChildAt(i18);
                    if (kotlin.jvm.internal.o.b(((TextView) childAt.findViewById(R.id.l1g)).getText(), string5)) {
                        break;
                    } else {
                        i18++;
                    }
                }
                if (childAt != null) {
                    kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                    aVar.pe(childAt, "set_original_statement_half_screen");
                    aVar.ae(childAt, 32, 25496);
                    oh5.l[] lVarArr = new oh5.l[5];
                    ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                    String strD = fx1.b.d();
                    if (strD == null) {
                        strD = str3;
                    }
                    lVarArr[0] = new oh5.l("finder_tab_context_id", strD);
                    ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                    String strC = fx1.b.c();
                    if (strC == null) {
                        strC = str3;
                    }
                    lVarArr[1] = new oh5.l("finder_context_id", strC);
                    Context context2 = finderPostAnnounceItemsView.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
                    lVarArr[2] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.J3().getInteger(5)) : null);
                    lVarArr[3] = new oh5.l("original_statement_source_page", Integer.valueOf(this.f333286e));
                    lVarArr[4] = new oh5.l("feed_id", Long.valueOf(this.f333284c));
                    aVar.Xd(childAt, c1.j(lVarArr));
                }
            }
            neatTextView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(scrollView.getContext()));
            neatTextView.b(spannableString);
            neatTextView.setOnClickListener(new k0(checkBox));
            ((FrameLayout) scrollView.findViewById(R.id.f42689l15)).setOnClickListener(new l0(checkBox));
            a20 a20Var = a20.f118939a;
            int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.T6).getValue()).p()).intValue();
            ArrayList arrayList4 = this.f333292k;
            if (iIntValue == 0) {
                m2.j("FinderOriginSheetHelper", "[initOriginData] switch is off", null);
            } else {
                arrayList4.clear();
                q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
                rf2 rf2Var = bVarT != null ? (rf2) bVarT.D0().getCustom(28) : null;
                if (rf2Var != null && (list = rf2Var.getList(0)) != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj : list) {
                        if (((vf2) obj).getList(2).contains(Integer.valueOf(this.f333283b))) {
                            arrayList5.add(obj);
                        }
                    }
                    Iterator it6 = arrayList5.iterator();
                    while (it6.hasNext()) {
                        String string6 = ((vf2) it6.next()).getString(1);
                        if (string6 == null) {
                            string6 = str3;
                        }
                        arrayList4.add(string6);
                    }
                }
            }
            a20 a20Var2 = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.T6).getValue()).p()).intValue() == 0) {
                m2.j("FinderOriginSheetHelper", "[initOriginType] switch is off", null);
            } else if (arrayList4.isEmpty()) {
                m2.j("FinderOriginSheetHelper", "[initOriginType] list is empty", null);
            } else {
                View viewFindViewById2 = scrollView.findViewById(R.id.l1_);
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper", "initOriginType", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper", "initOriginType", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setOnClickListener(new o0(this));
                this.f333287f = (TextView) viewFindViewById2.findViewById(R.id.l1a);
                d();
            }
            if (z16) {
                checkBox.setChecked(true);
                button.setEnabled(true);
            }
            o9.i iVar = new o9.i(context, R.style.do_res_0x7f1100fe);
            this.f333288g = iVar;
            iVar.setContentView(scrollView);
            Object parent = scrollView.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
            this.f333289h = BottomSheetBehavior.y((View) parent);
            o9.i iVar2 = this.f333288g;
            if (iVar2 != null && (window2 = iVar2.getWindow()) != null) {
                window2.setDimAmount(0.5f);
            }
            o9.i iVar3 = this.f333288g;
            if (iVar3 != null && (window = iVar3.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                decorView.setBackgroundResource(R.drawable.ayr);
            }
            o9.i iVar4 = this.f333288g;
            if (iVar4 != null) {
                iVar4.setOnDismissListener(new r0(this));
            }
            o9.i iVar5 = this.f333288g;
            if (iVar5 != null) {
                iVar5.setOnShowListener(new s0(this));
            }
        }
        o9.i iVar6 = this.f333288g;
        if (iVar6 != null) {
            iVar6.show();
        }
    }

    public /* synthetic */ u0(Context context, int i16, long j16, String str, boolean z16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(context, i16, (i18 & 4) != 0 ? 0L : j16, (i18 & 8) != 0 ? "" : str, (i18 & 16) != 0 ? false : z16, (i18 & 32) != 0 ? 0 : i17);
    }
}

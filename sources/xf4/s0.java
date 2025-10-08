package xf4;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletMaxHeightLinearLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.picker.CustomDatePickerNew;
import com.tencent.wcdb.FileUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes14.dex */
public final class s0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public TextView A;
    public RecyclerView B;
    public FrameLayout C;
    public TextView D;
    public final List E;
    public final Map F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public a1 f423154J;
    public o9.i K;
    public y L;
    public int M;
    public int N;
    public int P;
    public int Q;
    public long R;
    public long S;
    public final n0 T;
    public final com.tencent.mm.ui.widget.picker.n U;

    /* renamed from: d */
    public final Context f423155d;

    /* renamed from: e */
    public View f423156e;

    /* renamed from: f */
    public BottomSheetBehavior f423157f;

    /* renamed from: g */
    public LinearLayout f423158g;

    /* renamed from: h */
    public Button f423159h;

    /* renamed from: i */
    public Button f423160i;

    /* renamed from: m */
    public Button f423161m;

    /* renamed from: n */
    public CustomDatePickerNew f423162n;

    /* renamed from: o */
    public LinearLayout f423163o;

    /* renamed from: p */
    public LinearLayout f423164p;

    /* renamed from: q */
    public WalletMaxHeightLinearLayout f423165q;

    /* renamed from: r */
    public TextView f423166r;

    /* renamed from: s */
    public TextView f423167s;

    /* renamed from: t */
    public LinearLayout f423168t;

    /* renamed from: u */
    public Button f423169u;

    /* renamed from: v */
    public Button f423170v;

    /* renamed from: w */
    public Button f423171w;

    /* renamed from: x */
    public int f423172x;

    /* renamed from: y */
    public View f423173y;

    /* renamed from: z */
    public TextView f423174z;

    public s0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f423155d = context;
        this.E = new ArrayList();
        this.F = new LinkedHashMap();
        this.T = new n0(this);
        this.K = new o9.i(context, 0);
        View viewInflate = View.inflate(context, R.layout.ddu, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f423156e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.cqo);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f423158g = (LinearLayout) viewFindViewById;
        View view = this.f423156e;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.q2c);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f423163o = (LinearLayout) viewFindViewById2;
        View view2 = this.f423156e;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.q2e);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f423166r = (TextView) viewFindViewById3;
        View view3 = this.f423156e;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(R.id.q2f);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f423167s = (TextView) viewFindViewById4;
        View view4 = this.f423156e;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById5 = view4.findViewById(R.id.q2b);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f423164p = (LinearLayout) viewFindViewById5;
        View view5 = this.f423156e;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById6 = view5.findViewById(R.id.q2d);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f423165q = (WalletMaxHeightLinearLayout) viewFindViewById6;
        View view6 = this.f423156e;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById7 = view6.findViewById(R.id.q27);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f423168t = (LinearLayout) viewFindViewById7;
        this.f423162n = new CustomDatePickerNew(context);
        LinearLayout linearLayout = this.f423158g;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("dateView");
            throw null;
        }
        linearLayout.removeAllViews();
        LinearLayout linearLayout2 = this.f423158g;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("dateView");
            throw null;
        }
        linearLayout2.setGravity(17);
        LinearLayout linearLayout3 = this.f423158g;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.o.o("dateView");
            throw null;
        }
        CustomDatePickerNew customDatePickerNew = this.f423162n;
        if (customDatePickerNew == null) {
            kotlin.jvm.internal.o.o("datePicker");
            throw null;
        }
        linearLayout3.addView(customDatePickerNew.getView(), new LinearLayout.LayoutParams(-1, -1));
        this.N = com.tencent.mm.wallet_core.ui.r1.u(0L, "yyyyMM");
        View viewInflate2 = View.inflate(context, R.layout.ddv, null);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        this.f423173y = viewInflate2;
        View viewFindViewById8 = viewInflate2.findViewById(R.id.u5v);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        View view7 = this.f423173y;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("sectionRoot");
            throw null;
        }
        View viewFindViewById9 = view7.findViewById(R.id.u5u);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        Button button = (Button) viewFindViewById9;
        this.f423169u = button;
        button.setOnClickListener(new c0(this));
        View view8 = this.f423173y;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("sectionRoot");
            throw null;
        }
        View viewFindViewById10 = view8.findViewById(R.id.u5t);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        Button button2 = (Button) viewFindViewById10;
        this.f423170v = button2;
        button2.setOnClickListener(new d0(this));
        View view9 = this.f423173y;
        if (view9 == null) {
            kotlin.jvm.internal.o.o("sectionRoot");
            throw null;
        }
        View viewFindViewById11 = view9.findViewById(R.id.u5w);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        Button button3 = (Button) viewFindViewById11;
        this.f423171w = button3;
        button3.setOnClickListener(new e0(this));
        View view10 = this.f423173y;
        if (view10 == null) {
            kotlin.jvm.internal.o.o("sectionRoot");
            throw null;
        }
        View viewFindViewById12 = view10.findViewById(R.id.q31);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f423174z = (TextView) viewFindViewById12;
        View view11 = this.f423173y;
        if (view11 == null) {
            kotlin.jvm.internal.o.o("sectionRoot");
            throw null;
        }
        View viewFindViewById13 = view11.findViewById(R.id.q2x);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.A = (TextView) viewFindViewById13;
        View view12 = this.f423173y;
        if (view12 == null) {
            kotlin.jvm.internal.o.o("sectionRoot");
            throw null;
        }
        View viewFindViewById14 = view12.findViewById(R.id.q2y);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.B = (RecyclerView) viewFindViewById14;
        View view13 = this.f423173y;
        if (view13 == null) {
            kotlin.jvm.internal.o.o("sectionRoot");
            throw null;
        }
        View viewFindViewById15 = view13.findViewById(R.id.qc7);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById15;
        this.C = frameLayout;
        frameLayout.setOnClickListener(new f0(this));
        FrameLayout frameLayout2 = this.C;
        if (frameLayout2 == null) {
            kotlin.jvm.internal.o.o("headerLayout");
            throw null;
        }
        View viewFindViewById16 = frameLayout2.findViewById(R.id.q30);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById16;
        this.D = textView;
        textView.setTextSize(1, 22.0f);
        View view14 = this.f423156e;
        if (view14 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById17 = view14.findViewById(R.id.khs);
        kotlin.jvm.internal.o.e(viewFindViewById17, "null cannot be cast to non-null type android.widget.Button");
        Button button4 = (Button) viewFindViewById17;
        this.f423159h = button4;
        button4.setOnClickListener(new g0(this));
        View view15 = this.f423156e;
        if (view15 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById18 = view15.findViewById(R.id.b5i);
        kotlin.jvm.internal.o.e(viewFindViewById18, "null cannot be cast to non-null type android.widget.Button");
        Button button5 = (Button) viewFindViewById18;
        this.f423160i = button5;
        button5.setOnClickListener(new h0(this));
        View view16 = this.f423156e;
        if (view16 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById19 = view16.findViewById(R.id.b1e);
        kotlin.jvm.internal.o.e(viewFindViewById19, "null cannot be cast to non-null type android.widget.Button");
        Button button6 = (Button) viewFindViewById19;
        this.f423161m = button6;
        button6.setOnClickListener(new i0(this));
        o9.i iVar = this.K;
        kotlin.jvm.internal.o.d(iVar);
        View view17 = this.f423156e;
        if (view17 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        iVar.setContentView(view17);
        o9.i iVar2 = this.K;
        kotlin.jvm.internal.o.d(iVar2);
        iVar2.setOnCancelListener(new j0(this));
        this.M = lk.a(context, FileUtils.S_IRWXU);
        View view18 = this.f423156e;
        if (view18 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        Object parent = view18.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) parent);
        kotlin.jvm.internal.o.f(bottomSheetBehaviorY, "from(...)");
        this.f423157f = bottomSheetBehaviorY;
        bottomSheetBehaviorY.f26074p = false;
        bottomSheetBehaviorY.A(this.M);
        o9.i iVar3 = this.K;
        kotlin.jvm.internal.o.d(iVar3);
        iVar3.setOnDismissListener(new k0(this));
        j(true);
        TextView textView2 = this.f423166r;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("monthView");
            throw null;
        }
        textView2.setOnClickListener(new a0(this));
        TextView textView3 = this.f423167s;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("sectionView");
            throw null;
        }
        textView3.setOnClickListener(new b0(this));
        TextView textView4 = this.f423174z;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("startText");
            throw null;
        }
        textView4.post(new ba5.b(textView4));
        View view19 = this.f423173y;
        if (view19 == null) {
            kotlin.jvm.internal.o.o("sectionRoot");
            throw null;
        }
        TextView textView5 = (TextView) view19.findViewById(R.id.q32);
        textView5.post(new ba5.b(textView5));
        TextView textView6 = this.A;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("endText");
            throw null;
        }
        textView6.post(new ba5.b(textView6));
        Button button7 = this.f423160i;
        if (button7 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        oj.o0(button7.getPaint(), 0.8f);
        Button button8 = this.f423159h;
        if (button8 == null) {
            kotlin.jvm.internal.o.o("okBtn");
            throw null;
        }
        oj.o0(button8.getPaint(), 0.8f);
        Button button9 = this.f423161m;
        if (button9 == null) {
            kotlin.jvm.internal.o.o("singleBtn");
            throw null;
        }
        oj.o0(button9.getPaint(), 0.8f);
        n();
        l0 l0Var = new l0(this);
        View view20 = this.f423156e;
        if (view20 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        view20.getViewTreeObserver().addOnGlobalLayoutListener(l0Var);
        this.U = new m0(this);
    }

    public static final void a(s0 s0Var, boolean z16, int i16, int i17, int i18) {
        if (!z16) {
            s0Var.getClass();
            return;
        }
        WalletMaxHeightLinearLayout walletMaxHeightLinearLayout = s0Var.f423165q;
        if (walletMaxHeightLinearLayout == null) {
            kotlin.jvm.internal.o.o("sectionLayout");
            throw null;
        }
        if (walletMaxHeightLinearLayout.getVisibility() != 0) {
            y yVar = s0Var.L;
            if (yVar != null) {
                yVar.b((i16 * 100) + i17);
            }
            s0Var.g(i16, i17, i18);
            return;
        }
        y yVar2 = s0Var.L;
        if (yVar2 != null) {
            yVar2.c(s0Var.P, s0Var.Q, s0Var.f423172x);
        }
        s0Var.P = 0;
        s0Var.Q = 0;
        a1 a1Var = s0Var.f423154J;
        if (a1Var != null) {
            a1Var.f423009f = 0;
        }
        if (a1Var != null) {
            a1Var.f423010g = 0;
        }
        s0Var.f();
    }

    public static final void b(s0 s0Var) {
        s0Var.o();
        a1 a1Var = s0Var.f423154J;
        if (a1Var != null) {
            a1Var.f423009f = s0Var.P;
        }
        if (a1Var != null) {
            a1Var.f423010g = s0Var.Q;
        }
        if (a1Var != null) {
            a1Var.notifyDataSetChanged();
        }
    }

    public static final void c(s0 s0Var, z zVar) {
        s0Var.getClass();
        Calendar calendar = Calendar.getInstance();
        Date time = calendar.getTime();
        s0Var.f423172x = zVar.ordinal();
        int iOrdinal = zVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                calendar.add(6, -6);
            } else if (iOrdinal == 2) {
                calendar.add(2, -1);
            } else if (iOrdinal == 3) {
                calendar.add(2, -3);
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
            String str = simpleDateFormat.format(calendar.getTime());
            kotlin.jvm.internal.o.f(str, "format(...)");
            s0Var.P = Integer.parseInt(str);
            String str2 = simpleDateFormat.format(time);
            kotlin.jvm.internal.o.f(str2, "format(...)");
            s0Var.Q = Integer.parseInt(str2);
        }
    }

    public static final void d(s0 s0Var) throws Resources.NotFoundException {
        s0Var.getClass();
        m2.j("MicroMsg.WalletComplexDatePicker", "showInnerDatePicker", null);
        com.tencent.mm.ui.widget.picker.o oVar = new com.tencent.mm.ui.widget.picker.o(s0Var.f423155d);
        oVar.g(true, true, false);
        int i16 = s0Var.N;
        oVar.d(i16 / 100, i16 % 100, 1);
        long j16 = s0Var.R;
        if (j16 > 0) {
            oVar.f198900n.setMaxDate(Long.valueOf(j16));
        }
        long j17 = s0Var.S;
        if (j17 > 0) {
            oVar.f198900n.setMinDate(Long.valueOf(j17));
        }
        oVar.f198901o = s0Var.U;
        oVar.h();
    }

    public final void e() {
        o9.i iVar = this.K;
        if (iVar != null) {
            kotlin.jvm.internal.o.d(iVar);
            iVar.dismiss();
        }
    }

    public final void f() {
        Button button = this.f423169u;
        if (button == null) {
            kotlin.jvm.internal.o.o("oneWeekBtn");
            throw null;
        }
        button.setSelected(false);
        Button button2 = this.f423170v;
        if (button2 == null) {
            kotlin.jvm.internal.o.o("oneMonthBtn");
            throw null;
        }
        button2.setSelected(false);
        Button button3 = this.f423171w;
        if (button3 == null) {
            kotlin.jvm.internal.o.o("threeMonthsBtn");
            throw null;
        }
        button3.setSelected(false);
        this.f423172x = 0;
    }

    public final void g(int i16, int i17, int i18) {
        if (i16 < 0 || i17 < 0 || i18 < 0) {
            return;
        }
        CustomDatePickerNew customDatePickerNew = this.f423162n;
        if (customDatePickerNew == null) {
            kotlin.jvm.internal.o.o("datePicker");
            throw null;
        }
        customDatePickerNew.f198795r = i16;
        customDatePickerNew.f198796s = i17;
        customDatePickerNew.f198797t = i18;
        if (customDatePickerNew.f198784d == null) {
            customDatePickerNew.f198784d = customDatePickerNew.f198785e.d();
        }
    }

    public final void h(int i16, int i17, int i18) {
        if (i16 < 0 || i17 < 0 || i18 < 0) {
            return;
        }
        Calendar calendar = Calendar.getInstance(Locale.US);
        calendar.set(i16, i17 - 1, i18);
        CustomDatePickerNew customDatePickerNew = this.f423162n;
        if (customDatePickerNew == null) {
            kotlin.jvm.internal.o.o("datePicker");
            throw null;
        }
        customDatePickerNew.setMaxDate(Long.valueOf(calendar.getTimeInMillis()));
        this.R = calendar.getTimeInMillis();
    }

    public final void i(int i16, int i17, int i18) {
        Map map;
        if (i16 < 0 || i17 < 0 || i18 < 0) {
            return;
        }
        Calendar calendar = Calendar.getInstance(Locale.US);
        calendar.set(i16, i17 - 1, i18);
        CustomDatePickerNew customDatePickerNew = this.f423162n;
        if (customDatePickerNew == null) {
            kotlin.jvm.internal.o.o("datePicker");
            throw null;
        }
        customDatePickerNew.setMinDate(Long.valueOf(calendar.getTimeInMillis()));
        a1 a1Var = this.f423154J;
        if (a1Var != null && (map = a1Var.f423012i) != null) {
            ((LinkedHashMap) map).clear();
        }
        a1 a1Var2 = this.f423154J;
        if (a1Var2 != null) {
            a1Var2.f423011h = 0;
        }
        this.S = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(5, calendar2.getActualMaximum(5));
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTimeInMillis(this.S);
        this.G = com.tencent.mm.wallet_core.ui.r1.t(calendar2.getTimeInMillis());
        List list = this.E;
        list.clear();
        int i19 = calendar3.get(2);
        int i26 = calendar3.get(1);
        j1 j1Var = new j1();
        j1Var.f423077a = 1;
        j1Var.f423078b = 0;
        int i27 = (i26 * 100) + i19 + 1;
        j1Var.f423080d = i27;
        Integer numValueOf = Integer.valueOf(i27);
        Map map2 = this.F;
        map2.put(numValueOf, 0);
        list.add(j1Var);
        j1 j1Var2 = new j1();
        j1Var2.f423077a = 2;
        j1Var2.f423078b = 0;
        j1Var2.f423080d = j1Var.f423080d;
        list.add(j1Var2);
        ArrayList arrayList = new ArrayList();
        while (calendar3.compareTo(calendar2) <= 0) {
            if (calendar3.get(2) != i19) {
                while (arrayList.size() < 7) {
                    k1 k1Var = new k1();
                    k1Var.f423085a = 0;
                    arrayList.add(k1Var);
                }
                j1 j1Var3 = new j1();
                j1Var3.f423077a = 3;
                j1Var3.f423078b = j1Var.f423078b;
                j1Var3.f423079c = j1Var.f423079c;
                j1Var3.f423080d = j1Var.f423080d;
                j1Var3.f423081e = arrayList;
                list.add(j1Var3);
                arrayList = new ArrayList();
                i19 = calendar3.get(2);
                int i28 = calendar3.get(1);
                j1Var.f423079c = list.size();
                j1Var = new j1();
                j1Var.f423077a = 1;
                j1Var.f423078b = list.size();
                int i29 = (i28 * 100) + i19 + 1;
                j1Var.f423080d = i29;
                map2.put(Integer.valueOf(i29), Integer.valueOf(j1Var.f423078b));
                list.add(j1Var);
                j1 j1Var4 = new j1();
                j1Var4.f423077a = 2;
                j1Var4.f423078b = j1Var.f423078b;
                j1Var4.f423080d = j1Var.f423080d;
                list.add(j1Var4);
            }
            int i36 = calendar3.get(7) - 1;
            int i37 = calendar3.get(5);
            if (i37 == 1) {
                while (arrayList.size() < i36) {
                    k1 k1Var2 = new k1();
                    k1Var2.f423085a = 0;
                    arrayList.add(k1Var2);
                }
            }
            if (i36 == 0 && (!arrayList.isEmpty())) {
                j1 j1Var5 = new j1();
                j1Var5.f423077a = 3;
                j1Var5.f423078b = j1Var.f423078b;
                j1Var5.f423079c = j1Var.f423079c;
                j1Var5.f423080d = j1Var.f423080d;
                j1Var5.f423081e = arrayList;
                list.add(j1Var5);
                arrayList = new ArrayList();
            }
            k1 k1Var3 = new k1();
            k1Var3.f423085a = i37 + (j1Var.f423080d * 100);
            arrayList.add(k1Var3);
            calendar3.add(5, 1);
        }
        while (arrayList.size() < 7) {
            k1 k1Var4 = new k1();
            k1Var4.f423085a = 0;
            arrayList.add(k1Var4);
        }
        j1 j1Var6 = new j1();
        j1Var6.f423077a = 3;
        j1Var6.f423078b = j1Var.f423078b;
        j1Var6.f423079c = j1Var.f423079c;
        j1Var6.f423080d = j1Var.f423080d;
        j1Var6.f423081e = arrayList;
        list.add(j1Var6);
        this.H = (calendar2.get(1) * 100) + calendar2.get(2) + 1;
        m();
    }

    public final void j(boolean z16) {
        if (z16) {
            TextView textView = this.f423166r;
            if (textView == null) {
                kotlin.jvm.internal.o.o("monthView");
                throw null;
            }
            TextView textView2 = this.f423167s;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("sectionView");
                throw null;
            }
            k(textView, textView2);
            LinearLayout linearLayout = this.f423164p;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("monthLayout");
                throw null;
            }
            linearLayout.setVisibility(0);
            WalletMaxHeightLinearLayout walletMaxHeightLinearLayout = this.f423165q;
            if (walletMaxHeightLinearLayout == null) {
                kotlin.jvm.internal.o.o("sectionLayout");
                throw null;
            }
            walletMaxHeightLinearLayout.setVisibility(8);
            WalletMaxHeightLinearLayout walletMaxHeightLinearLayout2 = this.f423165q;
            if (walletMaxHeightLinearLayout2 == null) {
                kotlin.jvm.internal.o.o("sectionLayout");
                throw null;
            }
            walletMaxHeightLinearLayout2.removeAllViews();
            o();
            return;
        }
        TextView textView3 = this.f423167s;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("sectionView");
            throw null;
        }
        TextView textView4 = this.f423166r;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("monthView");
            throw null;
        }
        k(textView3, textView4);
        LinearLayout linearLayout2 = this.f423164p;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("monthLayout");
            throw null;
        }
        linearLayout2.setVisibility(8);
        WalletMaxHeightLinearLayout walletMaxHeightLinearLayout3 = this.f423165q;
        if (walletMaxHeightLinearLayout3 == null) {
            kotlin.jvm.internal.o.o("sectionLayout");
            throw null;
        }
        walletMaxHeightLinearLayout3.setVisibility(0);
        WalletMaxHeightLinearLayout walletMaxHeightLinearLayout4 = this.f423165q;
        if (walletMaxHeightLinearLayout4 == null) {
            kotlin.jvm.internal.o.o("sectionLayout");
            throw null;
        }
        if (walletMaxHeightLinearLayout4.getChildCount() <= 0) {
            WalletMaxHeightLinearLayout walletMaxHeightLinearLayout5 = this.f423165q;
            if (walletMaxHeightLinearLayout5 == null) {
                kotlin.jvm.internal.o.o("sectionLayout");
                throw null;
            }
            View view = this.f423173y;
            if (view == null) {
                kotlin.jvm.internal.o.o("sectionRoot");
                throw null;
            }
            walletMaxHeightLinearLayout5.addView(view);
        }
        n();
    }

    public final void k(TextView textView, TextView textView2) {
        textView2.setSelected(false);
        oj.q0(textView2.getPaint());
        textView2.setTextColor(this.f423155d.getResources().getColor(R.color.FG_1));
        View view = this.f423156e;
        if (view != null) {
            view.post(new o0(textView, this));
        } else {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
    }

    public final void l() {
        if (this.K != null) {
            CustomDatePickerNew customDatePickerNew = this.f423162n;
            if (customDatePickerNew == null) {
                kotlin.jvm.internal.o.o("datePicker");
                throw null;
            }
            customDatePickerNew.a();
            o9.i iVar = this.K;
            kotlin.jvm.internal.o.d(iVar);
            iVar.show();
        }
        n();
    }

    public final void m() {
        Calendar calendar = Calendar.getInstance();
        int i16 = this.H;
        calendar.set(i16 / 100, (i16 % 100) - 1, 1);
        String str = new SimpleDateFormat(this.f423155d.getString(R.string.lgo)).format(new Date(calendar.getTimeInMillis()));
        TextView textView = this.D;
        if (textView == null) {
            kotlin.jvm.internal.o.o("headerText");
            throw null;
        }
        kotlin.jvm.internal.o.d(str);
        textView.setText(wk5.i0.r(str, " ", "  ", false));
    }

    public final void n() {
        a1 a1Var = this.f423154J;
        List list = this.E;
        if (a1Var == null) {
            Context context = this.f423155d;
            a1 a1Var2 = new a1(context, list);
            this.f423154J = a1Var2;
            RecyclerView recyclerView = this.B;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("dayListView");
                throw null;
            }
            recyclerView.setAdapter(a1Var2);
            RecyclerView recyclerView2 = this.B;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("dayListView");
                throw null;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(context));
            RecyclerView recyclerView3 = this.B;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.o.o("dayListView");
                throw null;
            }
            recyclerView3.f(this.T);
            a1 a1Var3 = this.f423154J;
            kotlin.jvm.internal.o.d(a1Var3);
            a1Var3.f423016p = new p0(this);
        } else if (a1Var != null) {
            kotlin.jvm.internal.o.g(list, "<set-?>");
            a1Var.f423008e = list;
        }
        a1 a1Var4 = this.f423154J;
        if ((a1Var4 != null && a1Var4.f423011h == 0) && a1Var4 != null) {
            a1Var4.f423011h = this.G;
        }
        if (a1Var4 != null) {
            a1Var4.notifyDataSetChanged();
        }
        Integer num = (Integer) this.F.get(Integer.valueOf(this.N));
        if (num != null) {
            int iIntValue = num.intValue();
            RecyclerView recyclerView4 = this.B;
            if (recyclerView4 == null) {
                kotlin.jvm.internal.o.o("dayListView");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView4.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker", "updateSectionView", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/wallet_core/ui/view/WalletComplexDatePicker", "updateSectionView", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        o();
        FrameLayout frameLayout = this.C;
        if (frameLayout != null) {
            frameLayout.post(new q0(this));
        } else {
            kotlin.jvm.internal.o.o("headerLayout");
            throw null;
        }
    }

    public final void o() {
        WalletMaxHeightLinearLayout walletMaxHeightLinearLayout = this.f423165q;
        if (walletMaxHeightLinearLayout == null) {
            kotlin.jvm.internal.o.o("sectionLayout");
            throw null;
        }
        if (walletMaxHeightLinearLayout.getVisibility() == 0) {
            int i16 = this.P;
            Context context = this.f423155d;
            if (i16 > 0) {
                TextView textView = this.f423174z;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("startText");
                    throw null;
                }
                textView.setText(com.tencent.mm.wallet_core.ui.r1.q((int) (com.tencent.mm.wallet_core.ui.r1.f(i16) / 1000), new SimpleDateFormat(context.getString(R.string.fc2)), new SimpleDateFormat(context.getString(R.string.fcl))));
                TextView textView2 = this.f423174z;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("startText");
                    throw null;
                }
                textView2.setTextColor(context.getResources().getColor(R.color.FG_0));
                int i17 = this.Q;
                if (i17 > 0) {
                    if (i17 / 10000 == this.P / 10000) {
                        TextView textView3 = this.A;
                        if (textView3 == null) {
                            kotlin.jvm.internal.o.o("endText");
                            throw null;
                        }
                        textView3.setText(com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.fc2), com.tencent.mm.wallet_core.ui.r1.f(this.Q)));
                    } else {
                        TextView textView4 = this.A;
                        if (textView4 == null) {
                            kotlin.jvm.internal.o.o("endText");
                            throw null;
                        }
                        textView4.setText(com.tencent.mm.wallet_core.ui.r1.r(context.getString(R.string.fcl), com.tencent.mm.wallet_core.ui.r1.f(this.Q)));
                    }
                    TextView textView5 = this.A;
                    if (textView5 == null) {
                        kotlin.jvm.internal.o.o("endText");
                        throw null;
                    }
                    textView5.setTextColor(context.getResources().getColor(R.color.FG_0));
                } else {
                    TextView textView6 = this.A;
                    if (textView6 == null) {
                        kotlin.jvm.internal.o.o("endText");
                        throw null;
                    }
                    textView6.setText(context.getString(R.string.lgn));
                    TextView textView7 = this.A;
                    if (textView7 == null) {
                        kotlin.jvm.internal.o.o("endText");
                        throw null;
                    }
                    textView7.setTextColor(context.getResources().getColor(R.color.FG_1));
                }
            } else {
                TextView textView8 = this.f423174z;
                if (textView8 == null) {
                    kotlin.jvm.internal.o.o("startText");
                    throw null;
                }
                textView8.setText(context.getString(R.string.lgr));
                TextView textView9 = this.f423174z;
                if (textView9 == null) {
                    kotlin.jvm.internal.o.o("startText");
                    throw null;
                }
                textView9.setTextColor(context.getResources().getColor(R.color.FG_1));
                TextView textView10 = this.A;
                if (textView10 == null) {
                    kotlin.jvm.internal.o.o("endText");
                    throw null;
                }
                textView10.setText(context.getString(R.string.lgn));
                TextView textView11 = this.A;
                if (textView11 == null) {
                    kotlin.jvm.internal.o.o("endText");
                    throw null;
                }
                textView11.setTextColor(context.getResources().getColor(R.color.FG_1));
            }
            Button button = this.f423159h;
            if (button == null) {
                kotlin.jvm.internal.o.o("okBtn");
                throw null;
            }
            button.setEnabled(this.P > 0 && this.Q > 0);
        } else {
            Button button2 = this.f423159h;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("okBtn");
                throw null;
            }
            button2.setEnabled(true);
        }
        View view = this.f423156e;
        if (view != null) {
            view.post(new r0(this));
        } else {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
    }
}

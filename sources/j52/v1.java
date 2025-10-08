package j52;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import dz0.qa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import tw4.u7;
import wq4.e51;
import wq4.gw3;
import wq4.q00;
import wq4.zk1;

/* loaded from: classes.dex */
public final class v1 extends UIComponent {
    public static int N = 0;
    public static byte[] P = null;
    public static long Q = 0;
    public static long R = 0;
    public static int S = 2;
    public static String T = "";
    public final oh5.g A;
    public final oh5.g B;
    public final ArrayList C;
    public LinkedList D;
    public final LinkedHashMap E;
    public long F;
    public String G;
    public long H;
    public LinkedList I;

    /* renamed from: J */
    public long f277248J;
    public long K;
    public int L;
    public com.tencent.mm.ui.tools.z3 M;

    /* renamed from: d */
    public final String f277249d;

    /* renamed from: e */
    public final oh5.g f277250e;

    /* renamed from: f */
    public final oh5.g f277251f;

    /* renamed from: g */
    public final oh5.g f277252g;

    /* renamed from: h */
    public final oh5.g f277253h;

    /* renamed from: i */
    public final oh5.g f277254i;

    /* renamed from: m */
    public final oh5.g f277255m;

    /* renamed from: n */
    public final oh5.g f277256n;

    /* renamed from: o */
    public final oh5.g f277257o;

    /* renamed from: p */
    public final oh5.g f277258p;

    /* renamed from: q */
    public final oh5.g f277259q;

    /* renamed from: r */
    public final oh5.g f277260r;

    /* renamed from: s */
    public final oh5.g f277261s;

    /* renamed from: t */
    public final oh5.g f277262t;

    /* renamed from: u */
    public final oh5.g f277263u;

    /* renamed from: v */
    public final oh5.g f277264v;

    /* renamed from: w */
    public final oh5.g f277265w;

    /* renamed from: x */
    public final int f277266x;

    /* renamed from: y */
    public final oh5.g f277267y;

    /* renamed from: z */
    public final oh5.g f277268z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f277249d = "FinderLiveGiftPkgUIC";
        this.f277250e = oh5.h.a(new w(this));
        this.f277251f = oh5.h.a(new n0(this));
        this.f277252g = oh5.h.a(new b0(this));
        this.f277253h = oh5.h.a(new c0(this));
        this.f277254i = oh5.h.a(new a0(this));
        this.f277255m = oh5.h.a(new l0(this));
        this.f277256n = oh5.h.a(new m0(this));
        this.f277257o = oh5.h.a(new j0(this));
        this.f277258p = oh5.h.a(new r(this));
        this.f277259q = oh5.h.a(new k0(this));
        this.f277260r = oh5.h.a(new d1(this));
        this.f277261s = oh5.h.a(new i1(this));
        this.f277262t = oh5.h.a(new u1(this));
        this.f277263u = oh5.h.a(new j1(this));
        this.f277264v = oh5.h.a(new c1(this));
        this.f277265w = oh5.h.a(new z(this));
        this.f277266x = 4;
        this.f277267y = oh5.h.a(new t(this));
        this.f277268z = oh5.h.a(new v(this));
        this.A = oh5.h.a(new u(this));
        this.B = oh5.h.a(new h1(this));
        this.C = new ArrayList();
        this.D = new LinkedList();
        this.E = new LinkedHashMap();
        this.G = "";
        this.I = new LinkedList();
        this.L = 40;
    }

    public static final int B3(v1 v1Var) {
        return ((Number) ((oh5.n) v1Var.f277268z).getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C3(j52.v1 r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.v1.C3(j52.v1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void D3(v1 v1Var) {
        v1Var.getClass();
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.x(v1Var.getContext(), "FinderLiveLegalPromot1", new w0(v1Var))) {
            return;
        }
        if (v1Var.H > v1Var.f277248J) {
            AppCompatActivity activity = v1Var.getActivity();
            AppCompatActivity activity2 = v1Var.getActivity();
            qa qaVar = (qa) bv4.n0.c(qa.class);
            long j16 = v1Var.f277248J / 10;
            ((f12.a1) qaVar).getClass();
            u7.m(activity, activity2.getString(R.string.dif, k4Var.T(j16, 4)));
            return;
        }
        LinkedList linkedList = v1Var.D;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (((q00) obj).getInteger(1) > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > v1Var.K) {
            u7.m(v1Var.getActivity(), v1Var.getActivity().getString(R.string.dij, Long.valueOf(v1Var.K)));
            return;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        h0Var2.f292782d = kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new z0(v1Var, h0Var, null), 3, null);
        ma5.g gVarJ = new zk1().d().j();
        gVarJ.K(new x0(h0Var, h0Var2, v1Var));
        AppCompatActivity activity3 = v1Var.getActivity();
        MMActivity mMActivity = activity3 instanceof MMActivity ? (MMActivity) activity3 : null;
        if (mMActivity != null) {
            gVarJ.m(mMActivity);
        }
    }

    public static final void E3(v1 v1Var, String str) {
        com.tencent.mm.sdk.platformtools.m2.j(v1Var.f277249d, "refreshGiftPkg, target_level:" + v1Var.L + ", scene:" + str, null);
        v1Var.D.clear();
        View view = (View) ((oh5.n) v1Var.f277261s).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "refreshGiftPkg", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "refreshGiftPkg", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        v1Var.G3().setVisibility(8);
        View view2 = (View) ((oh5.n) v1Var.f277262t).getValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "refreshGiftPkg", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "refreshGiftPkg", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = (View) ((oh5.n) v1Var.f277264v).getValue();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "refreshGiftPkg", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "refreshGiftPkg", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) ((oh5.n) v1Var.f277254i).getValue()).setEnabled(false);
        v1Var.J3(false);
        e51 e51Var = new e51();
        e51Var.set(1, g32.i4.f235504a.a(8970));
        e51Var.set(2, Integer.valueOf(v1Var.L));
        ma5.g gVarJ = e51Var.d().j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        e65.d dVarS = ah0.v.S(gVarJ, new f1(v1Var, str));
        AppCompatActivity activity = v1Var.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            dVarS.m(mMActivity);
        }
    }

    public final View F3() {
        return (View) ((oh5.n) this.f277250e).getValue();
    }

    public final MaxHeightWxRecyclerView G3() {
        return (MaxHeightWxRecyclerView) ((oh5.n) this.f277252g).getValue();
    }

    public final LinkedHashMap I3() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int integer = ((gw3) ph5.n0.V(this.I)).getInteger(0);
        int integer2 = ((gw3) ph5.n0.g0(this.I)).getInteger(0);
        int i16 = N + 1;
        if (i16 > integer) {
            integer = i16;
        }
        ArrayList arrayList = this.C;
        arrayList.clear();
        if (integer <= integer2) {
            while (true) {
                String string = getActivity().getString(R.string.e4p, Integer.valueOf(integer));
                kotlin.jvm.internal.o.f(string, "getString(...)");
                linkedHashMap.put(string, Integer.valueOf(integer));
                arrayList.add(Integer.valueOf(integer));
                if (integer == integer2) {
                    break;
                }
                integer++;
            }
        }
        return linkedHashMap;
    }

    public final void J3(boolean z16) {
        if (z16) {
            View viewF3 = F3();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "refreshEditLevelView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "refreshEditLevelView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            F3().setOnClickListener(new e1(this));
            return;
        }
        View viewF32 = F3();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewF32, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "refreshEditLevelView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewF32.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewF32, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC", "refreshEditLevelView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        F3().setOnClickListener(null);
    }

    public final void K3(Integer num) {
        int iIntValue = num != null ? num.intValue() : this.L;
        ((TextView) ((oh5.n) this.f277251f).getValue()).setText(String.valueOf(iIntValue));
        ((View) ((oh5.n) this.f277257o).getValue()).setBackground(getActivity().getResources().getDrawable(new ud2.x1(ud2.g2.f372232g, ud2.i2.f372285h).i(iIntValue)));
        ImageView imageView = (ImageView) ((oh5.n) this.f277256n).getValue();
        Resources resources = getActivity().getResources();
        ud2.v1 v1Var = ud2.x1.f372384c;
        imageView.setImageDrawable(resources.getDrawable(v1Var.b(iIntValue)));
        ((ImageView) ((oh5.n) this.f277255m).getValue()).setImageDrawable(getActivity().getResources().getDrawable(v1Var.b(iIntValue)));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.as2;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (getIntent().hasExtra("KEY_CUR_LEVEL")) {
            N = getIntent().getIntExtra("KEY_CUR_LEVEL", N);
            com.tencent.mm.sdk.platformtools.m2.j(this.f277249d, "initData currentLevel:" + N, null);
        }
        this.L = N + 1;
        K3(null);
        oh5.g gVar = this.f277253h;
        TextView textView = (TextView) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(textView, "<get-giftTotalPrice>(...)");
        sj.a(textView);
        ((TextView) ((oh5.n) gVar).getValue()).setText("");
        oh5.g gVar2 = this.f277254i;
        ((TextView) ((oh5.n) gVar2).getValue()).post(new d0(this));
        MaxHeightWxRecyclerView maxHeightWxRecyclerViewG3 = G3();
        maxHeightWxRecyclerViewG3.setLayoutManager(new GridLayoutManager(getActivity(), this.f277266x));
        maxHeightWxRecyclerViewG3.N(new e0(this));
        maxHeightWxRecyclerViewG3.setAdapter((q) ((oh5.n) this.B).getValue());
        ((View) ((oh5.n) this.f277258p).getValue()).setOnClickListener(new f0(this));
        ((View) ((oh5.n) this.f277260r).getValue()).setOnClickListener(new h0(this));
        ((TextView) ((oh5.n) gVar2).getValue()).setOnClickListener(new i0(this));
        K3(null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        com.tencent.mm.ui.tools.z3 z3Var = this.M;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        View decorView;
        md2.k4.f304092a.S2(1);
        Window window = getActivity().getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new b1(this));
    }
}

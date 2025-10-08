package p62;

import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class b3 implements c2 {
    public final TextView A;
    public final m2 B;
    public int C;

    /* renamed from: d, reason: collision with root package name */
    public final View f324631d;

    /* renamed from: e, reason: collision with root package name */
    public final aj0.c f324632e;

    /* renamed from: f, reason: collision with root package name */
    public final MMActivity f324633f;

    /* renamed from: g, reason: collision with root package name */
    public final b2 f324634g;

    /* renamed from: h, reason: collision with root package name */
    public final String f324635h;

    /* renamed from: i, reason: collision with root package name */
    public final int f324636i;

    /* renamed from: m, reason: collision with root package name */
    public final int f324637m;

    /* renamed from: n, reason: collision with root package name */
    public final int f324638n;

    /* renamed from: o, reason: collision with root package name */
    public final int f324639o;

    /* renamed from: p, reason: collision with root package name */
    public final LiveBottomSheetPanel f324640p;

    /* renamed from: q, reason: collision with root package name */
    public final View f324641q;

    /* renamed from: r, reason: collision with root package name */
    public final View f324642r;

    /* renamed from: s, reason: collision with root package name */
    public final View f324643s;

    /* renamed from: t, reason: collision with root package name */
    public final View f324644t;

    /* renamed from: u, reason: collision with root package name */
    public final View f324645u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f324646v;

    /* renamed from: w, reason: collision with root package name */
    public final View f324647w;

    /* renamed from: x, reason: collision with root package name */
    public final RecyclerView f324648x;

    /* renamed from: y, reason: collision with root package name */
    public final View f324649y;

    /* renamed from: z, reason: collision with root package name */
    public final TextView f324650z;

    public b3(View root, aj0.c statusMonitor, MMActivity activity, b2 b2Var) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f324631d = root;
        this.f324632e = statusMonitor;
        this.f324633f = activity;
        this.f324634g = b2Var;
        this.f324635h = "Finder.FinderLiveCastScreenViewCallback";
        this.f324636i = -1;
        this.f324637m = 1;
        this.f324638n = 2;
        this.f324639o = 3;
        this.f324640p = (LiveBottomSheetPanel) root.findViewById(R.id.ets);
        this.f324641q = root.findViewById(R.id.eu5);
        this.f324642r = root.findViewById(R.id.etq);
        View viewFindViewById = root.findViewById(R.id.etu);
        viewFindViewById.setContentDescription(root.getContext().getString(R.string.dkw));
        this.f324643s = viewFindViewById;
        this.f324644t = root.findViewById(R.id.f41154eu4);
        this.f324645u = root.findViewById(R.id.f41152eu2);
        this.f324646v = (TextView) root.findViewById(R.id.f41153eu3);
        this.f324647w = root.findViewById(R.id.f41150eu0);
        this.f324648x = (RecyclerView) root.findViewById(R.id.f41151eu1);
        this.f324649y = root.findViewById(R.id.etx);
        this.f324650z = (TextView) root.findViewById(R.id.etw);
        this.A = (TextView) root.findViewById(R.id.etv);
        this.B = new m2(this);
        this.C = -1;
    }

    public final int a() {
        return this.f324631d.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 2;
    }

    public final void e(int i16) {
        tb2.e eVar;
        t21.h hVar;
        t21.c cVar;
        if (i16 != this.C) {
            this.C = i16;
            b2 b2Var = this.f324634g;
            if (i16 == 0) {
                View view = this.f324641q;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f324644t;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = this.f324645u;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f324647w;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = this.f324649y;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (b2Var != null) {
                    com.tencent.mm.sdk.platformtools.e4 e4Var = ((k2) b2Var).f324885o;
                    e4Var.d();
                    e4Var.c(0L, 3000L);
                    return;
                }
                return;
            }
            int i17 = this.f324637m;
            View view6 = this.f324631d;
            if (i16 == i17) {
                View view7 = this.f324641q;
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view8 = this.f324644t;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view9 = this.f324645u;
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(view9, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view10 = this.f324647w;
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(8);
                Collections.reverse(arrayList9);
                ie0.a.d(view10, arrayList9.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view10.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(view10, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view11 = this.f324649y;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(8);
                Collections.reverse(arrayList10);
                ie0.a.d(view11, arrayList10.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view11.setVisibility(((Integer) arrayList10.get(0)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SpannableString spannableString = new SpannableString(view6.getContext().getResources().getString(R.string.d8e));
                int I = wk5.n0.I(spannableString, "\uff0c", 0, false, 6, null);
                if (I != -1 && I > 0 && I < spannableString.length() - 1) {
                    spannableString.setSpan(new a3(), I + 1, spannableString.length(), 33);
                    TextView textView = this.f324646v;
                    textView.setText(spannableString);
                    textView.setOnClickListener(new z2(this));
                }
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Db(yc2.j1.f434044n, a());
                return;
            }
            if (i16 == this.f324638n) {
                View view12 = this.f324641q;
                ArrayList arrayList11 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList11.add(0);
                Collections.reverse(arrayList11);
                ie0.a.d(view12, arrayList11.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view12.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(view12, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view13 = this.f324644t;
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(8);
                Collections.reverse(arrayList12);
                ie0.a.d(view13, arrayList12.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view13.setVisibility(((Integer) arrayList12.get(0)).intValue());
                ie0.a.f(view13, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view14 = this.f324645u;
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(8);
                Collections.reverse(arrayList13);
                ie0.a.d(view14, arrayList13.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view14.setVisibility(((Integer) arrayList13.get(0)).intValue());
                ie0.a.f(view14, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view15 = this.f324647w;
                ArrayList arrayList14 = new ArrayList();
                arrayList14.add(0);
                Collections.reverse(arrayList14);
                ie0.a.d(view15, arrayList14.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view15.setVisibility(((Integer) arrayList14.get(0)).intValue());
                ie0.a.f(view15, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view16 = this.f324649y;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(8);
                Collections.reverse(arrayList15);
                ie0.a.d(view16, arrayList15.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view16.setVisibility(((Integer) arrayList15.get(0)).intValue());
                ie0.a.f(view16, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 == this.f324639o) {
                View view17 = this.f324641q;
                ArrayList arrayList16 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList16.add(8);
                Collections.reverse(arrayList16);
                ie0.a.d(view17, arrayList16.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view17.setVisibility(((Integer) arrayList16.get(0)).intValue());
                ie0.a.f(view17, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view18 = this.f324644t;
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(8);
                Collections.reverse(arrayList17);
                ie0.a.d(view18, arrayList17.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view18.setVisibility(((Integer) arrayList17.get(0)).intValue());
                ie0.a.f(view18, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view19 = this.f324645u;
                ArrayList arrayList18 = new ArrayList();
                arrayList18.add(8);
                Collections.reverse(arrayList18);
                ie0.a.d(view19, arrayList18.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view19.setVisibility(((Integer) arrayList18.get(0)).intValue());
                ie0.a.f(view19, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view20 = this.f324647w;
                ArrayList arrayList19 = new ArrayList();
                arrayList19.add(8);
                Collections.reverse(arrayList19);
                ie0.a.d(view20, arrayList19.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view20.setVisibility(((Integer) arrayList19.get(0)).intValue());
                ie0.a.f(view20, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view21 = this.f324649y;
                ArrayList arrayList20 = new ArrayList();
                arrayList20.add(0);
                Collections.reverse(arrayList20);
                ie0.a.d(view21, arrayList20.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view21.setVisibility(((Integer) arrayList20.get(0)).intValue());
                ie0.a.f(view21, "com/tencent/mm/plugin/finder/live/component/FinderLiveCastScreenViewCallback", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                Resources resources = view6.getContext().getResources();
                Object[] objArr = new Object[1];
                objArr[0] = (b2Var == null || (eVar = ((k2) b2Var).f324877d) == null || (hVar = ((h62.i) eVar.a(h62.i.class)).f259273f) == null || (cVar = hVar.f360317a) == null) ? null : cVar.f360309g;
                this.f324650z.setText(resources.getString(R.string.d8c, objArr));
            }
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f324633f;
    }
}

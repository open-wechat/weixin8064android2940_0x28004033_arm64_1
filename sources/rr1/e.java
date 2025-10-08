package rr1;

import android.util.Pair;
import android.view.View;
import android.view.ViewConfiguration;
import bv4.w;
import com.tencent.mm.R;
import iw1.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import lq1.a0;
import lq1.b0;
import w71.m;
import zr1.i;

@cv4.b
/* loaded from: classes14.dex */
public class e extends w implements b0 {

    /* renamed from: n, reason: collision with root package name */
    public static final Map f348700n;

    /* renamed from: o, reason: collision with root package name */
    public static Boolean f348701o;

    /* renamed from: p, reason: collision with root package name */
    public static volatile e f348702p;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference f348706g;

    /* renamed from: d, reason: collision with root package name */
    public final bs1.a f348703d = new bs1.a();

    /* renamed from: e, reason: collision with root package name */
    public final List f348704e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final bs1.b f348705f = new bs1.b(R.id.phb);

    /* renamed from: h, reason: collision with root package name */
    public long f348707h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f348708i = 0;

    /* renamed from: m, reason: collision with root package name */
    public final ie0.d f348709m = new f(this);

    static {
        ViewConfiguration.getDoubleTapTimeout();
        ViewConfiguration.getLongPressTimeout();
        HashMap map = new HashMap();
        f348700n = map;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("onClick", "(Landroid/view/View;)V"));
        map.put("android/view/View$OnClickListener", arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Pair.create("onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z"));
        map.put("android/view/View$OnDragListener", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Pair.create("onLongClick", "(Landroid/view/View;)Z"));
        map.put("android/view/View$OnLongClickListener", arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Pair.create("onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z"));
        map.put("android/view/View$OnKeyListener", arrayList4);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Pair.create("onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z"));
        map.put("android/view/View$OnTouchListener", arrayList5);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(Pair.create("onHover", "(Landroid/view/View;Landroid/view/MotionEvent;)Z"));
        map.put("android/view/View$OnHoverListener", arrayList6);
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(Pair.create("onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V"));
        map.put("android/widget/AdapterView$OnItemClickListener", arrayList7);
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(Pair.create("onItemLongClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V"));
        map.put("android/widget/AdapterView$OnItemLongClickListener", arrayList8);
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(Pair.create("onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V"));
        map.put("android/widget/AdapterView$OnItemSelectedListener", arrayList9);
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(Pair.create("onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V"));
        map.put("androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", arrayList10);
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(Pair.create("onClick", "(Landroid/view/View;)V"));
        map.put("android/text/style/ClickableSpan", arrayList11);
        ArrayList arrayList12 = new ArrayList();
        arrayList12.add(Pair.create("onClick", "(Landroid/view/View;)V"));
        map.put("com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", arrayList12);
        ArrayList arrayList13 = new ArrayList();
        arrayList13.add(Pair.create("onTouchEvent", "(Landroid/view/MotionEvent;)Z"));
        map.put("com/davemorrissey/labs/subscaleview/view/SubsamplingScaleImageView", arrayList13);
        ArrayList arrayList14 = new ArrayList();
        arrayList14.add(Pair.create("onSingleTapUp", "(Landroid/view/MotionEvent;)Z"));
        arrayList14.add(Pair.create(m.NAME, "(Landroid/view/MotionEvent;)V"));
        map.put("android/view/GestureDetector$OnGestureListener", arrayList14);
        ArrayList arrayList15 = new ArrayList();
        arrayList15.add(Pair.create("onDoubleTap", "(Landroid/view/MotionEvent;)Z"));
        map.put("android/view/GestureDetector$OnDoubleTapListener", arrayList15);
        ArrayList arrayList16 = new ArrayList();
        arrayList16.add(Pair.create("onContextClick", "(Landroid/view/MotionEvent;)Z"));
        map.put("android/view/GestureDetector$OnContextClickListener", arrayList16);
        ArrayList arrayList17 = new ArrayList();
        arrayList17.add(Pair.create("onSingleTapUp", "(Landroid/view/MotionEvent;)Z"));
        arrayList17.add(Pair.create(m.NAME, "(Landroid/view/MotionEvent;)V"));
        arrayList17.add(Pair.create("onDoubleTap", "(Landroid/view/MotionEvent;)Z"));
        arrayList17.add(Pair.create("onContextClick", "(Landroid/view/MotionEvent;)Z"));
        map.put("android/view/GestureDetector$SimpleOnGestureListener", arrayList17);
        f348701o = null;
    }

    private e() {
    }

    public static void aa(e eVar, View view) {
        eVar.getClass();
        if (view == null) {
            return;
        }
        int iHashCode = view.hashCode();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = iHashCode;
        if (j16 != eVar.f348707h || jCurrentTimeMillis - eVar.f348708i >= 500) {
            eVar.f348707h = j16;
            eVar.f348708i = jCurrentTimeMillis;
            Iterator it = ((ArrayList) eVar.f348704e).iterator();
            while (it.hasNext()) {
                ((pr1.a) ((a0) it.next())).m(view);
            }
            a0 a0Var = (a0) eVar.f348705f.c(view);
            if (a0Var != null) {
                ((pr1.a) a0Var).m(view);
            }
        }
    }

    public static void da(e eVar, View view) {
        if (view == null) {
            eVar.getClass();
            return;
        }
        Iterator it = ((ArrayList) eVar.f348704e).iterator();
        while (it.hasNext()) {
            ((pr1.a) ((a0) it.next())).o(view);
        }
        a0 a0Var = (a0) eVar.f348705f.c(view);
        if (a0Var != null) {
            ((pr1.a) a0Var).o(view);
        }
    }

    public static e fa() {
        if (f348702p == null) {
            synchronized (e.class) {
                if (f348702p == null) {
                    f348702p = new e();
                }
            }
        }
        return f348702p;
    }

    public static boolean ga() {
        if (f348701o == null) {
            f348701o = Boolean.valueOf(oy1.e.Hb().Na(d0.clicfg_data_report_view_operate_monitor_switch, false));
        }
        return f348701o.booleanValue();
    }

    public void ma(final View view) {
        if (view == null || !ga()) {
            return;
        }
        i.c(new Runnable() { // from class: rr1.e$$a
            @Override // java.lang.Runnable
            public final void run() {
                bs1.a aVar = this.f348710d.f348703d;
                View view2 = view;
                if (aVar.contains(view2)) {
                    aVar.e(view2);
                }
            }
        });
    }
}

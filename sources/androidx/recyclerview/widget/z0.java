package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.w5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public abstract class z0 {

    /* renamed from: b */
    public static final Interpolator f7997b = new y0();

    /* renamed from: a */
    public int f7998a = -1;

    public static int g(int i16, int i17) {
        int i18 = (i17 | i16) << 0;
        return (i16 << 16) | (i17 << 8) | i18;
    }

    public void a(RecyclerView recyclerView, h3 h3Var) {
        View view = h3Var.itemView;
        Object tag = view.getTag(R.id.hjr);
        if (tag != null && (tag instanceof Float)) {
            float fFloatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.d1.s(view, fFloatValue);
        }
        view.setTag(R.id.hjr, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public float b(h3 h3Var) {
        return 0.5f;
    }

    public abstract int c(RecyclerView recyclerView, h3 h3Var);

    public int d(RecyclerView recyclerView, int i16, int i17, int i18, long j16) {
        if (this.f7998a == -1) {
            this.f7998a = recyclerView.getResources().getDimensionPixelSize(R.dimen.a3b);
        }
        int iSignum = (int) (((int) Math.signum(i17)) * this.f7998a * ((y0) f7997b).getInterpolation(Math.min(1.0f, (Math.abs(i17) * 1.0f) / i16)));
        float f16 = j16 <= 2000 ? j16 / 2000.0f : 1.0f;
        int i19 = (int) (iSignum * f16 * f16 * f16 * f16 * f16);
        return i19 == 0 ? i17 > 0 ? 1 : -1 : i19;
    }

    public boolean e() {
        return !(this instanceof w5);
    }

    public boolean f() {
        return !(this instanceof com.tencent.mm.chatroom.ui.v2);
    }

    public void h(Canvas canvas, RecyclerView recyclerView, h3 h3Var, float f16, float f17, int i16, boolean z16) {
        View view = h3Var.itemView;
        if (z16 && view.getTag(R.id.hjr) == null) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            Float fValueOf = Float.valueOf(g4.d1.i(view));
            int childCount = recyclerView.getChildCount();
            float f18 = 0.0f;
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = recyclerView.getChildAt(i17);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = g4.o1.f235921a;
                    float fI = g4.d1.i(childAt);
                    if (fI > f18) {
                        f18 = fI;
                    }
                }
            }
            g4.d1.s(view, f18 + 1.0f);
            view.setTag(R.id.hjr, fValueOf);
        }
        view.setTranslationX(f16);
        view.setTranslationY(f17);
    }

    public abstract boolean i(RecyclerView recyclerView, h3 h3Var, h3 h3Var2);

    /* JADX WARN: Multi-variable type inference failed */
    public void j(RecyclerView recyclerView, h3 h3Var, int i16, h3 h3Var2, int i17, int i18, int i19) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof e1)) {
            if (layoutManager.getF92972n()) {
                if (layoutManager.getDecoratedLeft(h3Var2.itemView) <= recyclerView.getPaddingLeft()) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList);
                    ie0.a.d(recyclerView, arrayList.toArray(), "androidx/recyclerview/widget/ItemTouchHelper$Callback", "onMoved", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;III)V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(recyclerView, "androidx/recyclerview/widget/ItemTouchHelper$Callback", "onMoved", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;III)V", "Undefined", "scrollToPosition", "(I)V");
                }
                if (layoutManager.getDecoratedRight(h3Var2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList2);
                    ie0.a.d(recyclerView, arrayList2.toArray(), "androidx/recyclerview/widget/ItemTouchHelper$Callback", "onMoved", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;III)V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(recyclerView, "androidx/recyclerview/widget/ItemTouchHelper$Callback", "onMoved", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;III)V", "Undefined", "scrollToPosition", "(I)V");
                }
            }
            if (layoutManager.getF116385r()) {
                if (layoutManager.getDecoratedTop(h3Var2.itemView) <= recyclerView.getPaddingTop()) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList3);
                    ie0.a.d(recyclerView, arrayList3.toArray(), "androidx/recyclerview/widget/ItemTouchHelper$Callback", "onMoved", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;III)V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView.Z0(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(recyclerView, "androidx/recyclerview/widget/ItemTouchHelper$Callback", "onMoved", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;III)V", "Undefined", "scrollToPosition", "(I)V");
                }
                if (layoutManager.getDecoratedBottom(h3Var2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList4);
                    ie0.a.d(recyclerView, arrayList4.toArray(), "androidx/recyclerview/widget/ItemTouchHelper$Callback", "onMoved", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;III)V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView.Z0(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(recyclerView, "androidx/recyclerview/widget/ItemTouchHelper$Callback", "onMoved", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;III)V", "Undefined", "scrollToPosition", "(I)V");
                    return;
                }
                return;
            }
            return;
        }
        View view = h3Var.itemView;
        View view2 = h3Var2.itemView;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((e1) layoutManager);
        linearLayoutManager.assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        linearLayoutManager.r();
        linearLayoutManager.N();
        int position = linearLayoutManager.getPosition(view);
        int position2 = linearLayoutManager.getPosition(view2);
        char c16 = position < position2 ? (char) 1 : '\uffff';
        if (linearLayoutManager.f7548i) {
            if (c16 == 1) {
                int iG = linearLayoutManager.f7545f.g() - (linearLayoutManager.f7545f.e(view2) + linearLayoutManager.f7545f.c(view));
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(Integer.valueOf(iG));
                arrayList5.add(Integer.valueOf(position2));
                Collections.reverse(arrayList5);
                ie0.a.d(linearLayoutManager, arrayList5.toArray(), "androidx/recyclerview/widget/LinearLayoutManager", "prepareForDrop", "(Landroid/view/View;Landroid/view/View;II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                linearLayoutManager.P(((Integer) arrayList5.get(0)).intValue(), ((Integer) arrayList5.get(1)).intValue());
                ie0.a.f(linearLayoutManager, "androidx/recyclerview/widget/LinearLayoutManager", "prepareForDrop", "(Landroid/view/View;Landroid/view/View;II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                return;
            }
            int iG2 = linearLayoutManager.f7545f.g() - linearLayoutManager.f7545f.b(view2);
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(Integer.valueOf(iG2));
            arrayList6.add(Integer.valueOf(position2));
            Collections.reverse(arrayList6);
            ie0.a.d(linearLayoutManager, arrayList6.toArray(), "androidx/recyclerview/widget/LinearLayoutManager", "prepareForDrop", "(Landroid/view/View;Landroid/view/View;II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList6.get(0)).intValue(), ((Integer) arrayList6.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "androidx/recyclerview/widget/LinearLayoutManager", "prepareForDrop", "(Landroid/view/View;Landroid/view/View;II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            return;
        }
        if (c16 == '\uffff') {
            int iE = linearLayoutManager.f7545f.e(view2);
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(Integer.valueOf(iE));
            arrayList7.add(Integer.valueOf(position2));
            Collections.reverse(arrayList7);
            ie0.a.d(linearLayoutManager, arrayList7.toArray(), "androidx/recyclerview/widget/LinearLayoutManager", "prepareForDrop", "(Landroid/view/View;Landroid/view/View;II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList7.get(0)).intValue(), ((Integer) arrayList7.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "androidx/recyclerview/widget/LinearLayoutManager", "prepareForDrop", "(Landroid/view/View;Landroid/view/View;II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            return;
        }
        int iB = linearLayoutManager.f7545f.b(view2) - linearLayoutManager.f7545f.c(view);
        ArrayList arrayList8 = new ArrayList();
        ThreadLocal threadLocal8 = je0.c.f279565a;
        arrayList8.add(Integer.valueOf(iB));
        arrayList8.add(Integer.valueOf(position2));
        Collections.reverse(arrayList8);
        ie0.a.d(linearLayoutManager, arrayList8.toArray(), "androidx/recyclerview/widget/LinearLayoutManager", "prepareForDrop", "(Landroid/view/View;Landroid/view/View;II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList8.get(0)).intValue(), ((Integer) arrayList8.get(1)).intValue());
        ie0.a.f(linearLayoutManager, "androidx/recyclerview/widget/LinearLayoutManager", "prepareForDrop", "(Landroid/view/View;Landroid/view/View;II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }

    public void k(h3 h3Var, int i16) {
    }

    public abstract void l(h3 h3Var, int i16);
}

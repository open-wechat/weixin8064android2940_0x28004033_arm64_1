package n55;

import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import com.tencent.mm.ui.widget.listview.AnimatedExpandableListView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class d extends BaseExpandableListAdapter {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f309042c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f309043a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public AnimatedExpandableListView f309044b;

    public final g a(int i16) {
        SparseArray sparseArray = this.f309043a;
        g gVar = (g) sparseArray.get(i16);
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(null);
        sparseArray.put(i16, gVar2);
        return gVar2;
    }

    public abstract View b(int i16, int i17, boolean z16, View view, ViewGroup viewGroup);

    public abstract int c(int i16);

    @Override // android.widget.BaseExpandableListAdapter, android.widget.HeterogeneousExpandableList
    public final int getChildType(int i16, int i17) {
        return a(i16).f309053a ? 0 : 1;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.HeterogeneousExpandableList
    public final int getChildTypeCount() {
        return 2;
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getChildView(int i16, int i17, boolean z16, View view, ViewGroup viewGroup) {
        int i18;
        int i19;
        g gVarA = a(i16);
        if (!gVarA.f309053a) {
            return b(i16, i17, z16, view, viewGroup);
        }
        View eVar = view;
        if (!(eVar instanceof e)) {
            eVar = new e(viewGroup.getContext(), null);
            eVar.setLayoutParams(new AbsListView.LayoutParams(-1, 0));
        }
        View view2 = eVar;
        if (i17 < gVarA.f309055c) {
            view2.getLayoutParams().height = 0;
            return view2;
        }
        ExpandableListView expandableListView = (ExpandableListView) viewGroup;
        e eVar2 = (e) view2;
        ((ArrayList) eVar2.f309045d).clear();
        Drawable divider = expandableListView.getDivider();
        int measuredWidth = viewGroup.getMeasuredWidth();
        int dividerHeight = expandableListView.getDividerHeight();
        if (divider != null) {
            eVar2.f309046e = divider;
            eVar2.f309047f = measuredWidth;
            eVar2.f309048g = dividerHeight;
            divider.setBounds(0, 0, measuredWidth, dividerHeight);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int height = viewGroup.getHeight();
        int iC = c(i16);
        int i26 = gVarA.f309055c;
        int i27 = 0;
        while (true) {
            if (i26 >= iC) {
                i18 = 1;
                i19 = i27;
                break;
            }
            i18 = 1;
            int i28 = i26;
            int i29 = iC;
            View viewB = b(i16, i26, i26 == iC + (-1), null, viewGroup);
            viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredHeight = i27 + viewB.getMeasuredHeight();
            List list = eVar2.f309045d;
            if (measuredHeight >= height) {
                viewB.layout(0, 0, eVar2.getWidth(), eVar2.getHeight());
                ((ArrayList) list).add(viewB);
                i19 = measuredHeight + (((i29 - i28) - 1) * (measuredHeight / (i28 + 1)));
                break;
            }
            viewB.layout(0, 0, eVar2.getWidth(), eVar2.getHeight());
            ((ArrayList) list).add(viewB);
            i26 = i28 + 1;
            i27 = measuredHeight;
            iC = i29;
        }
        Object tag = eVar2.getTag();
        int iIntValue = tag != null ? ((Integer) tag).intValue() : 0;
        boolean z17 = gVarA.f309054b;
        if (z17 && iIntValue != i18) {
            f fVar = new f(eVar2, 0, i19, gVarA, null);
            fVar.setDuration(this.f309044b.getAnimationDuration());
            fVar.setAnimationListener(new b(this, i16, eVar2));
            eVar2.startAnimation(fVar);
            eVar2.setTag(Integer.valueOf(i18));
        } else if (!z17 && iIntValue != 2) {
            if (gVarA.f309056d == -1) {
                gVarA.f309056d = i19;
            }
            f fVar2 = new f(eVar2, gVarA.f309056d, 0, gVarA, null);
            fVar2.setDuration(this.f309044b.getAnimationDuration());
            fVar2.setAnimationListener(new c(this, i16, expandableListView, gVarA, eVar2));
            eVar2.startAnimation(fVar2);
            eVar2.setTag(2);
        }
        return view2;
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getChildrenCount(int i16) {
        g gVarA = a(i16);
        return gVarA.f309053a ? gVarA.f309055c + 1 : c(i16);
    }
}

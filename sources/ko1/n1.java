package ko1;

import android.view.View;
import android.widget.ExpandableListView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;
import com.tencent.mm.ui.widget.listview.AnimatedExpandableListView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class n1 implements ExpandableListView.OnGroupClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f292265a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f292266b;

    public n1(f0 f0Var, CleanCacheUI cleanCacheUI) {
        this.f292265a = f0Var;
        this.f292266b = cleanCacheUI;
    }

    @Override // android.widget.ExpandableListView.OnGroupClickListener
    public final boolean onGroupClick(ExpandableListView expandableListView, View view, int i16, long j16) {
        f0 f0Var = this.f292265a;
        ArrayList arrayList = f0Var.f291982h;
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            int i17 = i16 - 1;
            CleanCacheUI cleanCacheUI = f0Var.f291978d;
            AnimatedExpandableListView animatedExpandableListView = cleanCacheUI.f90296e;
            kotlin.jvm.internal.o.d(animatedExpandableListView);
            if (animatedExpandableListView.isGroupExpanded(i17)) {
                AnimatedExpandableListView animatedExpandableListView2 = cleanCacheUI.f90296e;
                kotlin.jvm.internal.o.d(animatedExpandableListView2);
                animatedExpandableListView2.c(i17);
            } else {
                Object obj2 = arrayList.get(i17);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                int iIntValue2 = ((Number) obj2).intValue();
                if (f0Var.f291984j[iIntValue2] != null) {
                    AnimatedExpandableListView animatedExpandableListView3 = cleanCacheUI.f90296e;
                    kotlin.jvm.internal.o.d(animatedExpandableListView3);
                    animatedExpandableListView3.d(i17);
                } else {
                    f0Var.f291981g[iIntValue2] = true;
                }
            }
            f0Var.notifyDataSetChanged();
        } else {
            boolean[] zArr = f0Var.f291980f;
            boolean z16 = !zArr[iIntValue];
            zArr[iIntValue] = z16;
            boolean[] zArr2 = f0Var.f291983i[iIntValue];
            if (zArr2 != null) {
                ph5.v.u(zArr2, z16, 0, 0, 6, null);
            }
            f0Var.notifyDataSetChanged();
        }
        return ((Boolean) this.f292266b.f90301m.invoke()).booleanValue();
    }
}

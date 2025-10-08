package ko1;

import android.view.View;
import android.widget.ExpandableListView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;

/* loaded from: classes10.dex */
public final class o1 implements ExpandableListView.OnChildClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f292328a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f292329b;

    public o1(f0 f0Var, CleanCacheUI cleanCacheUI) {
        this.f292328a = f0Var;
        this.f292329b = cleanCacheUI;
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public final boolean onChildClick(ExpandableListView expandableListView, View view, int i16, int i17, long j16) {
        f0 f0Var = this.f292328a;
        Object obj = f0Var.f291982h.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        int iIntValue = ((Number) obj).intValue();
        boolean[] zArr = f0Var.f291983i[iIntValue];
        kotlin.jvm.internal.o.d(zArr);
        boolean z16 = true;
        boolean z17 = !zArr[i17];
        zArr[i17] = z17;
        boolean z18 = false;
        if (z17) {
            int length = zArr.length;
            int i18 = 0;
            while (true) {
                if (i18 >= length) {
                    break;
                }
                if (!zArr[i18]) {
                    z16 = false;
                    break;
                }
                i18++;
            }
            z18 = z16;
        }
        f0Var.f291980f[iIntValue] = z18;
        f0Var.notifyDataSetChanged();
        return ((Boolean) this.f292329b.f90301m.invoke()).booleanValue();
    }
}

package ko1;

import android.widget.ExpandableListView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;

/* loaded from: classes10.dex */
public final class u1 implements ExpandableListView.OnGroupExpandListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f292478a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f292479b;

    public u1(f0 f0Var, CleanCacheUI cleanCacheUI) {
        this.f292478a = f0Var;
        this.f292479b = cleanCacheUI;
    }

    @Override // android.widget.ExpandableListView.OnGroupExpandListener
    public final void onGroupExpand(int i16) {
        Object obj = this.f292478a.f291982h.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        if (((Number) obj).intValue() == 3) {
            CleanCacheUI cleanCacheUI = this.f292479b;
            long j16 = cleanCacheUI.f90302n;
            if (j16 >= 0) {
                vl1.x.q(12, j16, Long.valueOf(cleanCacheUI.f90304p), Long.valueOf(cleanCacheUI.f90303o));
                cleanCacheUI.f90302n = -2L;
            }
        }
    }
}

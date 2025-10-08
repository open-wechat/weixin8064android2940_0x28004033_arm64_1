package rz3;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class f0 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f351178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f351179e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f351180f;

    public f0(LinearLayoutManager linearLayoutManager, int i16, int i17) {
        this.f351178d = linearLayoutManager;
        this.f351179e = i16;
        this.f351180f = i17;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        SnsMethodCalculate.markStartTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView$safeForceScrollToPosition$$inlined$doOnNextLayout$1");
        view.removeOnLayoutChangeListener(this);
        LinearLayoutManager linearLayoutManager = this.f351178d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f351180f));
        arrayList.add(Integer.valueOf(this.f351179e));
        Collections.reverse(arrayList);
        ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/ImproveRecyclerView$safeForceScrollToPosition$$inlined$doOnNextLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveRecyclerView$safeForceScrollToPosition$$inlined$doOnNextLayout$1", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView$safeForceScrollToPosition$$inlined$doOnNextLayout$1");
    }
}

package si1;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import ch.u;
import com.tencent.matrix.batterycanary.stats.k;
import com.tencent.mm.plugin.battery.stats.MMBatteryStatsActivity;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class c extends t2 {

    /* renamed from: d */
    public final /* synthetic */ LinearLayoutManager f356512d;

    /* renamed from: e */
    public final /* synthetic */ MMBatteryStatsActivity f356513e;

    public c(MMBatteryStatsActivity mMBatteryStatsActivity, LinearLayoutManager linearLayoutManager) {
        this.f356513e = mMBatteryStatsActivity;
        this.f356512d = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/battery/stats/MMBatteryStatsActivity$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        a.h(this, "com/tencent/mm/plugin/battery/stats/MMBatteryStatsActivity$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/battery/stats/MMBatteryStatsActivity$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        LinearLayoutManager linearLayoutManager = this.f356512d;
        int iW = linearLayoutManager.w();
        int i18 = MMBatteryStatsActivity.f88408n;
        MMBatteryStatsActivity mMBatteryStatsActivity = this.f356513e;
        mMBatteryStatsActivity.L6(iW);
        if (linearLayoutManager.y() == ((ArrayList) mMBatteryStatsActivity.f88409e.f23766a.f23760d).size() - 1) {
            e eVar = mMBatteryStatsActivity.f88409e;
            if (Math.abs(eVar.f23769d) >= eVar.f23767b) {
                z16 = false;
            } else {
                int i19 = eVar.f23769d - 1;
                eVar.f23769d = i19;
                wg.a.b(k.class, new u(eVar, i19));
                z16 = true;
            }
            if (!z16 && !mMBatteryStatsActivity.f88414m) {
                mMBatteryStatsActivity.f88414m = true;
            }
        }
        a.h(this, "com/tencent/mm/plugin/battery/stats/MMBatteryStatsActivity$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}

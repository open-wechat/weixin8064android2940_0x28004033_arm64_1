package fy3;

import android.widget.ListView;
import com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI;
import com.tencent.mm.plugin.sns.ui.aw;
import com.tencent.mm.plugin.sns.ui.bw;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f234145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f234146e;

    public g0(h0 h0Var, List list) {
        this.f234146e = h0Var;
        this.f234145d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter$1$1");
        h0 h0Var = this.f234146e;
        SnsWsFoldDetailUI snsWsFoldDetailUI = h0Var.f234158d;
        snsWsFoldDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("showList", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        snsWsFoldDetailUI.f157899f.setVisibility(8);
        snsWsFoldDetailUI.f157898e.setVisibility(0);
        ListView listView = snsWsFoldDetailUI.f157898e;
        bw bwVar = snsWsFoldDetailUI.C;
        bwVar.getClass();
        SnsMethodCalculate.markStartTimeMs("startAutoPlayWithDelay", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        kotlin.jvm.internal.o.g(listView, "listView");
        listView.postDelayed(new aw(bwVar, listView), 15L);
        SnsMethodCalculate.markEndTimeMs("startAutoPlayWithDelay", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        SnsMethodCalculate.markEndTimeMs("showList", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        i0 i0Var = h0Var.f234159e;
        i0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("updateData", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        ArrayList arrayList = (ArrayList) i0Var.f234171e;
        arrayList.clear();
        arrayList.addAll(this.f234145d);
        SnsMethodCalculate.markEndTimeMs("updateData", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        i0Var.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter$1$1");
    }
}

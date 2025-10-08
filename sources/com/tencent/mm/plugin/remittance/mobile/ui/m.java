package com.tencent.mm.plugin.remittance.mobile.ui;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class m extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemitHistoryRecodUI f147382d;

    public m(MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI) {
        this.f147382d = mobileRemitHistoryRecodUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI = this.f147382d;
        int i17 = mobileRemitHistoryRecodUI.f147263p;
        v vVar = mobileRemitHistoryRecodUI.f147262o;
        boolean z16 = vVar.f147415d;
        vVar.getItemCount();
        if (i16 == 0) {
            v vVar2 = mobileRemitHistoryRecodUI.f147262o;
            if (!vVar2.f147415d && mobileRemitHistoryRecodUI.f147263p + 1 == vVar2.getItemCount()) {
                m2.j("MicroMsg.mobileRemit.MobileRemitHistoryRecodUI", "doFetchHistoryRecord() mLastId:%s", mobileRemitHistoryRecodUI.f147258h);
                mobileRemitHistoryRecodUI.doSceneProgress(new zk3.f(mobileRemitHistoryRecodUI.f147258h, mobileRemitHistoryRecodUI.f147257g), false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        MobileRemitHistoryRecodUI mobileRemitHistoryRecodUI = this.f147382d;
        mobileRemitHistoryRecodUI.f147263p = mobileRemitHistoryRecodUI.f147261n.y();
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}

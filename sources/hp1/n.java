package hp1;

import android.widget.AbsListView;
import com.tencent.mm.plugin.collect.ui.CollectBillUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class n implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ CollectBillUI f264017d;

    public n(CollectBillUI collectBillUI) {
        this.f264017d = collectBillUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/collect/ui/CollectBillUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        CollectBillUI collectBillUI = this.f264017d;
        if (collectBillUI.f90941e.getLastVisiblePosition() == collectBillUI.f90942f.getCount() && collectBillUI.f90942f.getCount() > 0 && !collectBillUI.f90954u && !collectBillUI.f90953t) {
            if (!collectBillUI.f90952s) {
                collectBillUI.f90941e.addFooterView(collectBillUI.f90943g, null, false);
                collectBillUI.f90952s = true;
            }
            if (!collectBillUI.f90954u) {
                collectBillUI.doSceneForceProgress(new ep1.y1(collectBillUI.f90957x, collectBillUI.f90959z, collectBillUI.f90956w, collectBillUI.A));
                collectBillUI.f90953t = true;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/collect/ui/CollectBillUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/collect/ui/CollectBillUI$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/collect/ui/CollectBillUI$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}

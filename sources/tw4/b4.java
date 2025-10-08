package tw4;

import android.os.Handler;
import android.widget.AbsListView;
import com.tencent.mm.ui.base.MMListPopupWindow;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class b4 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMListPopupWindow f367581d;

    public b4(MMListPopupWindow mMListPopupWindow, w3 w3Var) {
        this.f367581d = mMListPopupWindow;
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
        ie0.a.b("com/tencent/mm/ui/base/MMListPopupWindow$PopupScrollListener", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        y3 y3Var = this.f367581d.f185881i;
        ie0.a.h(this, "com/tencent/mm/ui/base/MMListPopupWindow$PopupScrollListener", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMListPopupWindow$PopupScrollListener", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 1) {
            MMListPopupWindow mMListPopupWindow = this.f367581d;
            if (!(mMListPopupWindow.f185879g.getInputMethodMode() == 2) && mMListPopupWindow.f185879g.getContentView() != null) {
                Handler handler = mMListPopupWindow.f185891s;
                d4 d4Var = mMListPopupWindow.f185873a;
                handler.removeCallbacks(d4Var);
                d4Var.run();
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/MMListPopupWindow$PopupScrollListener", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}

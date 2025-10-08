package n55;

import android.view.View;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f309058d;

    /* renamed from: e */
    public final /* synthetic */ PullDownListView f309059e;

    public i(PullDownListView pullDownListView, View view) {
        this.f309059e = pullDownListView;
        this.f309058d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        PullDownListView pullDownListView = this.f309059e;
        if (pullDownListView.f198759v != null) {
            pullDownListView.f198750p = -r1.getWidth();
            pullDownListView.f198753q = pullDownListView.f198759v.getHeight();
            View view = pullDownListView.f198759v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/listview/PullDownListView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/widget/listview/PullDownListView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f309058d.bringToFront();
    }
}

package n55;

import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.widget.listview.PullDownListView;

/* loaded from: classes3.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PullDownListView f309060d;

    public j(PullDownListView pullDownListView) {
        this.f309060d = pullDownListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        PullDownListView pullDownListView = this.f309060d;
        kk.a("MicroMsg.PullDownListView", "mThis.getLeft()=%s, mThis.getTop()=%s, mThis.getRight()=%s, mThis.getBottom()=%s", Integer.valueOf(pullDownListView.f198757t.getLeft()), Integer.valueOf(pullDownListView.f198757t.getTop()), Integer.valueOf(pullDownListView.f198757t.getRight()), Integer.valueOf(pullDownListView.f198757t.getBottom()));
        pullDownListView.f198760w.set(pullDownListView.f198757t.getLeft(), pullDownListView.f198757t.getTop(), pullDownListView.f198757t.getRight(), pullDownListView.f198757t.getBottom());
    }
}

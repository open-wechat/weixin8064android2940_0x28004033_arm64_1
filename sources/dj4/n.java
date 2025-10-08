package dj4;

import android.view.View;
import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FtsWebVideoView f212008d;

    public n(FtsWebVideoView ftsWebVideoView) {
        this.f212008d = ftsWebVideoView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FtsWebVideoView ftsWebVideoView = this.f212008d;
        ftsWebVideoView.p(true);
        ftsWebVideoView.f172034g.A();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

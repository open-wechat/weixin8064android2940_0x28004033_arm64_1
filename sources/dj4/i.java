package dj4;

import android.view.View;
import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FtsWebVideoView f212003d;

    public i(FtsWebVideoView ftsWebVideoView) {
        this.f212003d = ftsWebVideoView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FtsWebVideoView ftsWebVideoView = this.f212003d;
        if (ftsWebVideoView.f172032e.isPlaying()) {
            e4 e4Var = ftsWebVideoView.f172034g.L;
            if (e4Var != null) {
                e4Var.d();
            }
            ftsWebVideoView.i();
        } else {
            ftsWebVideoView.f172034g.A();
            ftsWebVideoView.p(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

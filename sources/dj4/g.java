package dj4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FtsWebVideoView f212001d;

    public g(FtsWebVideoView ftsWebVideoView) {
        this.f212001d = ftsWebVideoView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FtsWebVideoView ftsWebVideoView = this.f212001d;
        boolean z16 = !ftsWebVideoView.f172030J;
        ftsWebVideoView.f172030J = z16;
        ftsWebVideoView.f172032e.setMute(z16);
        if (ftsWebVideoView.f172030J) {
            ftsWebVideoView.f172034g.F.setImageResource(R.drawable.c6f);
        } else {
            ftsWebVideoView.f172034g.F.setImageResource(R.drawable.c6c);
        }
        ftsWebVideoView.f172034g.A();
        ie0.a.h(this, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

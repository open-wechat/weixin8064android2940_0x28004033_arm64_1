package gq0;

import android.view.View;
import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetContentDescView;
import java.util.ArrayList;
import zp0.n0;
import zp0.v0;

/* loaded from: classes6.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SetContentDescView f255337d;

    public l(SetContentDescView setContentDescView) {
        this.f255337d = setContentDescView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetContentDescView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SetContentDescView setContentDescView = this.f255337d;
        MJID selectedClipSegmentID = setContentDescView.getSelectedClipSegmentID();
        if (selectedClipSegmentID == null) {
            ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetContentDescView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        cq0.b bVar = setContentDescView.f65250d;
        if (bVar != null) {
            v0 v0Var = ((n0) bVar).f446611a;
            v0.q4(v0Var, null, null, 3, null);
            v0.i4(v0Var, selectedClipSegmentID);
            v0Var.t4(selectedClipSegmentID);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetContentDescView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

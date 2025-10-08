package gq0;

import android.view.View;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ContentDescSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetContentDescView;
import java.util.ArrayList;
import zp0.n0;
import zp0.v0;

/* loaded from: classes6.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SetContentDescView f255338d;

    public m(SetContentDescView setContentDescView) {
        this.f255338d = setContentDescView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetContentDescView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SetContentDescView setContentDescView = this.f255338d;
        MJID selectedClipSegmentID = setContentDescView.getSelectedClipSegmentID();
        if (selectedClipSegmentID == null) {
            ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetContentDescView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        cq0.b bVar = setContentDescView.f65250d;
        if (bVar != null) {
            kotlin.jvm.internal.o.d(view);
            v0 v0Var = ((n0) bVar).f446611a;
            pq0.c cVarX3 = v0Var.L3().X3(selectedClipSegmentID);
            Segment segment = cVarX3 != null ? cVarX3.f329847a : null;
            ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            ContentDescSegment contentDescSegmentH0 = clipSegment != null ? clipSegment.h0() : null;
            if (contentDescSegmentH0 != null) {
                v0.g4(v0Var, contentDescSegmentH0);
                v0Var.t4(selectedClipSegmentID);
            }
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/SetContentDescView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

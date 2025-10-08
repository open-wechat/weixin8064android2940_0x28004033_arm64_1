package fq0;

import android.content.res.Resources;
import android.view.View;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import java.util.ArrayList;
import rq0.y8;

/* loaded from: classes6.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f232730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f232731e;

    public g(r rVar, a aVar) {
        this.f232730d = rVar;
        this.f232731e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ClipSegment clipSegmentS3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subpanels/ComposingAddContentDescPanelUIC$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVar = this.f232730d;
        ClipSegment clipSegment = rVar.H;
        if (clipSegment != null && (clipSegmentS3 = rVar.L3().S3(clipSegment)) != null) {
            rVar.w4();
            y8 y8VarG3 = rVar.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            MJTime mJTimeA = clipSegmentS3.A();
            kotlin.jvm.internal.o.f(mJTimeA, "getPresentationStartTime(...)");
            y8VarG3.h4(mJTimeA, true, 0L);
            rVar.u4(this.f232731e, clipSegmentS3);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subpanels/ComposingAddContentDescPanelUIC$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

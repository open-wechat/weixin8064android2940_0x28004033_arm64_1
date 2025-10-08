package ko2;

import android.view.View;
import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f292672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f292673e;

    public m0(NoticeStatusView noticeStatusView, di5.a aVar) {
        this.f292672d = noticeStatusView;
        this.f292673e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/notice/NoticeStatusView$render$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NoticeStatusView noticeStatusView = this.f292672d;
        noticeStatusView.f124695d = 0;
        kotlinx.coroutines.l.d(noticeStatusView.f124698g, null, null, new l0(noticeStatusView, this.f292673e, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/notice/NoticeStatusView$render$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

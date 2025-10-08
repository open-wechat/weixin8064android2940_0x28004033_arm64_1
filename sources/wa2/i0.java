package wa2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFloatContainer;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import i72.m3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f390134a;

    /* renamed from: b, reason: collision with root package name */
    public final m3 f390135b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderLiveFloatContainer f390136c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f390137d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f390138e;

    /* renamed from: f, reason: collision with root package name */
    public final View f390139f;

    /* renamed from: g, reason: collision with root package name */
    public int f390140g;

    public i0(View root, m3 controller) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f390134a = root;
        this.f390135b = controller;
        FinderLiveFloatContainer finderLiveFloatContainer = (FinderLiveFloatContainer) root.findViewById(R.id.rmw);
        this.f390136c = finderLiveFloatContainer;
        this.f390137d = (WeImageView) root.findViewById(R.id.kqr);
        this.f390138e = (TextView) root.findViewById(R.id.rzs);
        this.f390139f = root.findViewById(R.id.imn);
        finderLiveFloatContainer.setOnClick(new d0(this));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(root, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayMicLinkWidget", "<init>", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/controller/mic/FinderLivePayMicController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        root.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(root, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayMicLinkWidget", "<init>", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/controller/mic/FinderLivePayMicController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        finderLiveFloatContainer.f();
    }

    public final void a(int i16, int i17) {
        this.f390140g = i17;
        TextView textView = this.f390138e;
        View view = this.f390134a;
        WeImageView weImageView = this.f390137d;
        if (i17 != 2) {
            View view2 = this.f390139f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayMicLinkWidget", "changeToLoadingState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayMicLinkWidget", "changeToLoadingState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(8);
            textView.setText(view.getContext().getResources().getString(R.string.mkf));
            return;
        }
        int i18 = i16 == 2 ? R.raw.icons_filled_video_call : R.raw.icons_filled_call;
        View view3 = this.f390139f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayMicLinkWidget", "changeToWaitingState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLivePayMicLinkWidget", "changeToWaitingState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        weImageView.setVisibility(0);
        weImageView.setImageResource(i18);
        textView.setText(view.getContext().getResources().getString(R.string.dnt));
    }

    public final void b() {
        if (this.f390134a.getVisibility() == 0) {
            return;
        }
        ah0.v.V(new h0(this));
    }
}

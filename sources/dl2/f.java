package dl2;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.w2;
import java.util.ArrayList;
import java.util.Collections;
import pp2.f5;
import wq4.u92;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f214830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f214831e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f214832f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f214833g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w2 f214834h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f214835i;

    public f(BaseFinderFeed baseFinderFeed, View view, View view2, View view3, w2 w2Var, Context context) {
        this.f214830d = baseFinderFeed;
        this.f214831e = view;
        this.f214832f = view2;
        this.f214833g = view3;
        this.f214834h = w2Var;
        this.f214835i = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic$anchorModifyFeedComment$bottomSheet$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((f5) n0.c(f5.class)).getClass();
        k32.z zVar = k32.z.f286074e;
        BaseFinderFeed baseFinderFeed = this.f214830d;
        zVar.t(baseFinderFeed.getFeedObject().getId(), baseFinderFeed.getFeedObject().getFeedObject(), baseFinderFeed.getFeedObject().getObjectNonceId(), u92.CloseComment, new e(this.f214835i));
        View view2 = this.f214831e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic$anchorModifyFeedComment$bottomSheet$1$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic$anchorModifyFeedComment$bottomSheet$1$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f214832f;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic$anchorModifyFeedComment$bottomSheet$1$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic$anchorModifyFeedComment$bottomSheet$1$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f214833g;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic$anchorModifyFeedComment$bottomSheet$1$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic$anchorModifyFeedComment$bottomSheet$1$3", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f214834h.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/storage/logic/FinderCommentLogic$anchorModifyFeedComment$bottomSheet$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package i52;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f267031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f267032e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f267033f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f267034g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z16, ViewGroup viewGroup, View view, View view2) {
        super(0);
        this.f267031d = z16;
        this.f267032e = viewGroup;
        this.f267033f = view;
        this.f267034g = view2;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f267031d;
        ViewGroup viewGroup = this.f267032e;
        if (z16) {
            viewGroup.setVisibility(8);
        } else {
            viewGroup.setVisibility(0);
            View view = this.f267033f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f267034g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}

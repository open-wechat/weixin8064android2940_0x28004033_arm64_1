package u32;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import wq4.e30;

/* loaded from: classes2.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f369396d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f369397e;

    /* renamed from: f */
    public final /* synthetic */ View f369398f;

    /* renamed from: g */
    public final /* synthetic */ View f369399g;

    /* renamed from: h */
    public final /* synthetic */ View f369400h;

    /* renamed from: i */
    public final /* synthetic */ w2 f369401i;

    /* renamed from: m */
    public final /* synthetic */ c75.s0 f369402m;

    /* renamed from: n */
    public final /* synthetic */ long f369403n;

    /* renamed from: o */
    public final /* synthetic */ long f369404o;

    /* renamed from: p */
    public final /* synthetic */ e30 f369405p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(boolean z16, ViewGroup viewGroup, View view, View view2, View view3, w2 w2Var, c75.s0 s0Var, long j16, long j17, e30 e30Var) {
        super(0);
        this.f369396d = z16;
        this.f369397e = viewGroup;
        this.f369398f = view;
        this.f369399g = view2;
        this.f369400h = view3;
        this.f369401i = w2Var;
        this.f369402m = s0Var;
        this.f369403n = j16;
        this.f369404o = j17;
        this.f369405p = e30Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f369396d;
        ViewGroup viewGroup = this.f369397e;
        if (z16) {
            viewGroup.setVisibility(8);
        } else {
            viewGroup.setVisibility(0);
            View view = this.f369398f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f369399g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f369400h;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$handleImageLoadStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup.setOnClickListener(new l1(this.f369401i, this.f369402m, this.f369403n, this.f369404o, this.f369405p));
        }
        return oh5.f0.f319900a;
    }
}

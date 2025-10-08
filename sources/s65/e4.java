package s65;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class e4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f352402e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(RefreshLoadMoreLayout refreshLoadMoreLayout, int i16) {
        super(0);
        this.f352401d = refreshLoadMoreLayout;
        this.f352402e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        TextView textView;
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352401d;
        View view = refreshLoadMoreLayout.f200111x;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishLoadMore$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishLoadMore$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = refreshLoadMoreLayout.f200111x;
        if (view2 != null && (textView = (TextView) view2.findViewById(R.id.ili)) != null) {
            textView.setText(R.string.f46439vx);
        }
        View view3 = refreshLoadMoreLayout.f200111x;
        if (view3 != null && (viewFindViewById = view3.findViewById(R.id.ilg)) != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishLoadMore$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishLoadMore$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        q3 q3Var = new q3(-1);
        q3Var.f352595h = this.f352402e;
        o3 actionCallback = refreshLoadMoreLayout.getActionCallback();
        if (actionCallback != null) {
            actionCallback.c(q3Var);
        }
        return oh5.f0.f319900a;
    }
}

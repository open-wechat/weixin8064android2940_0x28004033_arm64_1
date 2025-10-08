package u32;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w2 f369453d;

    /* renamed from: e */
    public final /* synthetic */ TextView f369454e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f369455f;

    public q2(w2 w2Var, TextView textView, c75.s0 s0Var) {
        this.f369453d = w2Var;
        this.f369454e = textView;
        this.f369455f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshPostState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CommentDrawerContract.NPresenter nPresenter = this.f369453d.f369371e;
        TextView commentFailTV = this.f369454e;
        kotlin.jvm.internal.o.f(commentFailTV, "$commentFailTV");
        nPresenter.u(commentFailTV, this.f369455f.getAdapterPosition());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshPostState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

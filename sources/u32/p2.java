package u32;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w2 f369436d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f369437e;

    /* renamed from: f */
    public final /* synthetic */ sf2.y0 f369438f;

    public p2(w2 w2Var, c75.s0 s0Var, sf2.y0 y0Var) {
        this.f369436d = w2Var;
        this.f369437e = s0Var;
        this.f369438f = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshMoreIv$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CommentDrawerContract.NPresenter nPresenter = this.f369436d.f369371e;
        View itemView = this.f369437e.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        nPresenter.g0(itemView, this.f369438f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshMoreIv$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

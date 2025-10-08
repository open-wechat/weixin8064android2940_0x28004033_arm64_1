package u32;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class l2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CommentDrawerContract.NPresenter f369389d;

    /* renamed from: e */
    public final /* synthetic */ sf2.y0 f369390e;

    public l2(CommentDrawerContract.NPresenter nPresenter, sf2.y0 y0Var) {
        this.f369389d = nPresenter;
        this.f369390e = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshCommentImage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        a20 a20Var = a20.f118939a;
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) a20.f119275w6).getValue()).p()).booleanValue();
        sf2.y0 y0Var = this.f369390e;
        CommentDrawerContract.NPresenter nPresenter = this.f369389d;
        if (zBooleanValue) {
            kotlin.jvm.internal.o.d(view);
            nPresenter.Z(view, y0Var);
        } else {
            kotlin.jvm.internal.o.d(view);
            nPresenter.w(view, y0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshCommentImage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package u32;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class t2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CommentDrawerContract.NPresenter f369492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f369493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f369494f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeImageView f369495g;

    public t2(CommentDrawerContract.NPresenter nPresenter, sf2.y0 y0Var, boolean z16, WeImageView weImageView) {
        this.f369492d = nPresenter;
        this.f369493e = y0Var;
        this.f369494f = z16;
        this.f369495g = weImageView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WeImageView weImageView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshRecommendLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f369494f;
        this.f369492d.B(this.f369493e, !z16);
        if (!z16 && (weImageView = this.f369495g) != null) {
            j42.a1.d(weImageView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshRecommendLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

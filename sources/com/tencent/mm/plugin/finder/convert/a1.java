package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CommentDrawerContract.NPresenter f97329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f97330e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f97331f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeImageView f97332g;

    public a1(CommentDrawerContract.NPresenter nPresenter, sf2.y0 y0Var, boolean z16, WeImageView weImageView) {
        this.f97329d = nPresenter;
        this.f97330e = y0Var;
        this.f97331f = z16;
        this.f97332g = weImageView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WeImageView weImageView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderCommentConvert$refreshRecommendLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f97331f;
        this.f97329d.B(this.f97330e, !z16);
        if (!z16 && (weImageView = this.f97332g) != null) {
            j42.a1.d(weImageView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$refreshRecommendLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

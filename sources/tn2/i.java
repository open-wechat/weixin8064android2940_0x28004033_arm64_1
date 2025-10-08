package tn2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class i implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f366009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f366010e;

    public i(n nVar, View view) {
        this.f366009d = nVar;
        this.f366010e = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        n nVar = this.f366009d;
        nVar.k().getFooterLayout().removeOnLayoutChangeListener(this);
        View view2 = this.f366010e;
        view2.setPadding(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getPaddingRight(), nVar.n().getCommentEditTextLayout().getHeight());
        view2.requestLayout();
        m2.j("Finder.TimelineDrawerBuilder", "bottomMargin=" + nVar.n().getCommentEditTextLayout().getHeight() + " paddingBottom=" + view2.getPaddingBottom(), null);
    }
}

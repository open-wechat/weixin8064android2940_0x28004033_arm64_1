package ji4;

import android.view.View;

/* loaded from: classes9.dex */
public final class c0 implements View.OnScrollChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f280257a;

    public c0(j0 j0Var) {
        this.f280257a = j0Var;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i16, int i17, int i18, int i19) {
        je0.b bVar = new je0.b();
        bVar.c(view);
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/global/FTSGlobalTeachVerticalSearchEntryViewHolder$loadVerticalEntryItemView$5$2", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", this, bVar.a());
        j0 j0Var = this.f280257a;
        di5.l lVar = j0Var.f280285m;
        if (lVar != null) {
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/global/FTSGlobalTeachVerticalSearchEntryViewHolder$loadVerticalEntryItemView$5$2", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
    }
}

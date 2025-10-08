package y45;

import com.tencent.mm.ui.widget.InsectLinearLayout;

/* loaded from: classes3.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ InsectLinearLayout f429966d;

    /* renamed from: e */
    public final /* synthetic */ int f429967e;

    public y(InsectLinearLayout insectLinearLayout, int i16) {
        this.f429966d = insectLinearLayout;
        this.f429967e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InsectLinearLayout insectLinearLayout = this.f429966d;
        insectLinearLayout.setPadding(insectLinearLayout.getPaddingLeft(), insectLinearLayout.getPaddingTop(), insectLinearLayout.getPaddingRight(), this.f429967e);
        insectLinearLayout.requestLayout();
    }
}

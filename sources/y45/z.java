package y45;

import com.tencent.mm.ui.widget.InsectRelativeLayout;

/* loaded from: classes3.dex */
public final class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ InsectRelativeLayout f429972d;

    /* renamed from: e */
    public final /* synthetic */ int f429973e;

    public z(InsectRelativeLayout insectRelativeLayout, int i16) {
        this.f429972d = insectRelativeLayout;
        this.f429973e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InsectRelativeLayout insectRelativeLayout = this.f429972d;
        insectRelativeLayout.setPadding(insectRelativeLayout.getPaddingLeft(), insectRelativeLayout.getPaddingTop(), insectRelativeLayout.getPaddingRight(), this.f429973e);
        insectRelativeLayout.requestLayout();
    }
}

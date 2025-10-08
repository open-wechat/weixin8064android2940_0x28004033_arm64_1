package androidx.appcompat.widget;

/* loaded from: classes12.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ListPopupWindow f5461d;

    public h1(ListPopupWindow listPopupWindow) {
        this.f5461d = listPopupWindow;
    }

    @Override // java.lang.Runnable
    public void run() {
        b1 b1Var = this.f5461d.f5272f;
        if (b1Var != null) {
            b1Var.setListSelectionHidden(true);
            b1Var.requestLayout();
        }
    }
}

package androidx.appcompat.widget;

import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ListPopupWindow f5503d;

    public l1(ListPopupWindow listPopupWindow) {
        this.f5503d = listPopupWindow;
    }

    @Override // java.lang.Runnable
    public void run() {
        ListPopupWindow listPopupWindow = this.f5503d;
        b1 b1Var = listPopupWindow.f5272f;
        if (b1Var != null) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (!g4.a1.b(b1Var) || listPopupWindow.f5272f.getCount() <= listPopupWindow.f5272f.getChildCount() || listPopupWindow.f5272f.getChildCount() > listPopupWindow.f5282s) {
                return;
            }
            listPopupWindow.E.setInputMethodMode(2);
            listPopupWindow.show();
        }
    }
}

package v55;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class e1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f378912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f378913e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f378914f;

    public e1(View view, f1 f1Var, di5.l lVar) {
        this.f378912d = view;
        this.f378913e = f1Var;
        this.f378914f = lVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Rect rect = new Rect();
        this.f378912d.getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height();
        StringBuilder sb6 = new StringBuilder("visibleHeight: ");
        sb6.append(iHeight);
        sb6.append(", rootHeight: ");
        f1 f1Var = this.f378913e;
        sb6.append(f1Var.f378923c);
        m2.j("MicroMsg.SoftKeyboardListener", sb6.toString(), null);
        int i16 = f1Var.f378923c;
        if (i16 == 0) {
            f1Var.f378923c = iHeight;
            return;
        }
        if (i16 == iHeight) {
            return;
        }
        int i17 = i16 - iHeight;
        di5.l lVar = this.f378914f;
        if (i17 > 200) {
            f1Var.f378923c = iHeight;
            lVar.invoke(Boolean.TRUE);
        } else if (iHeight - i16 > 200) {
            f1Var.f378923c = iHeight;
            lVar.invoke(Boolean.FALSE);
        }
    }
}

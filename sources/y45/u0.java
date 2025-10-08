package y45;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.tencent.mm.ui.widget.MMCollapsibleTextView;

/* loaded from: classes10.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f429928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMCollapsibleTextView f429929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f429930f;

    public u0(int i16, MMCollapsibleTextView mMCollapsibleTextView, View view) {
        this.f429928d = i16;
        this.f429929e = mMCollapsibleTextView;
        this.f429930f = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        int i16 = (int) (this.f429928d * 1.5f);
        MMCollapsibleTextView mMCollapsibleTextView = this.f429929e;
        mMCollapsibleTextView.get_collapseImage().getHitRect(rect);
        rect.top -= i16;
        rect.left -= i16;
        rect.bottom += i16;
        rect.right += i16;
        this.f429930f.setTouchDelegate(new TouchDelegate(rect, mMCollapsibleTextView.get_collapseImage()));
    }
}

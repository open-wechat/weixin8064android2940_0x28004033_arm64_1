package se2;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f355077d;

    public n1(u1 u1Var) {
        this.f355077d = u1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        u1 u1Var = this.f355077d;
        WeImageView weImageView = u1Var.f355123f;
        if (weImageView != null) {
            weImageView.getHitRect(rect);
        }
        int i16 = -a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36506cn);
        rect.inset(i16, i16);
        WeImageView weImageView2 = u1Var.f355123f;
        Object parent = weImageView2 != null ? weImageView2.getParent() : null;
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, u1Var.f355123f));
    }
}

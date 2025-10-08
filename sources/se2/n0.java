package se2;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f355076d;

    public n0(v0 v0Var) {
        this.f355076d = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        v0 v0Var = this.f355076d;
        View view = v0Var.f355150s;
        if (view != null) {
            view.getHitRect(rect);
        }
        int i16 = -a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36550dv);
        rect.inset(i16, i16);
        View view2 = v0Var.f355150s;
        Object parent = view2 != null ? view2.getParent() : null;
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, v0Var.f355150s));
    }
}

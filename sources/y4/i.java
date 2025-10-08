package y4;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.tencent.mm.R;
import java.util.concurrent.Executor;

/* loaded from: classes14.dex */
public final class i {

    /* renamed from: a */
    public final Executor f429426a;

    /* renamed from: b */
    public final g f429427b;

    /* renamed from: c */
    public final q f429428c;

    /* renamed from: d */
    public final float f429429d;

    public i(Window window, Executor executor, g gVar, kotlin.jvm.internal.i iVar) {
        this.f429426a = executor;
        this.f429427b = gVar;
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            throw new IllegalStateException("window.peekDecorView() is null: JankStats can only be created with a Window that has a non-null DecorView");
        }
        ViewParent parent = viewPeekDecorView.getParent();
        View view = viewPeekDecorView;
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        Object tag = view.getTag(R.id.jid);
        if (tag == null) {
            tag = new s();
            view.setTag(R.id.jid, tag);
        }
        s sVar = (s) tag;
        if (sVar.f429442a == null) {
            sVar.f429442a = new u(null);
        }
        int i16 = Build.VERSION.SDK_INT;
        q pVar = i16 >= 31 ? new p(this, viewPeekDecorView, window) : i16 >= 26 ? new o(this, viewPeekDecorView, window) : new n(this, viewPeekDecorView, window);
        this.f429428c = pVar;
        pVar.a(true);
        this.f429429d = 2.0f;
    }

    public final void a(boolean z16) {
        this.f429428c.a(z16);
    }
}

package ax0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.o;
import yw0.n;
import yw0.p;

/* loaded from: classes7.dex */
public final class g implements n {

    /* renamed from: a, reason: collision with root package name */
    public FrameLayout f10225a;

    /* renamed from: b, reason: collision with root package name */
    public h f10226b;

    @Override // yw0.n
    public View a(Context context) {
        o.g(context, "context");
        if (this.f10225a == null) {
            this.f10225a = new FrameLayout(context);
        }
        FrameLayout frameLayout = this.f10225a;
        o.d(frameLayout);
        return frameLayout;
    }

    @Override // yw0.n
    public void b(p pVar) {
        this.f10226b = (h) pVar;
    }

    @Override // yw0.n
    public p getViewModel() {
        return this.f10226b;
    }
}

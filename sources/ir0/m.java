package ir0;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes6.dex */
public final class m implements fj3.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj3.h f272126a;

    public m(gj3.h hVar) {
        this.f272126a = hVar;
    }

    @Override // fj3.g
    public Rect a(fj3.u drawer) {
        kotlin.jvm.internal.o.g(drawer, "drawer");
        Rect rect = new Rect();
        View viewA = this.f272126a.a();
        if (viewA != null) {
            viewA.getGlobalVisibleRect(rect);
        }
        return rect;
    }
}

package nj3;

import android.graphics.Rect;
import android.view.View;
import fj3.u;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a implements fj3.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj3.h f311864a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f311865b;

    public a(gj3.h hVar, c cVar) {
        this.f311864a = hVar;
        this.f311865b = cVar;
    }

    @Override // fj3.g
    public Rect a(u drawer) {
        o.g(drawer, "drawer");
        Rect rect = new Rect();
        View viewA = this.f311864a.a();
        if (viewA != null) {
            viewA.getGlobalVisibleRect(rect);
        }
        String str = this.f311865b.f311870g;
        rect.toString();
        return rect;
    }
}

package c1;

import android.graphics.Rect;
import android.view.View;
import kotlin.coroutines.Continuation;
import o2.a0;
import o2.z;
import oh5.f0;

/* loaded from: classes12.dex */
public final class a implements e {

    /* renamed from: d, reason: collision with root package name */
    public final View f18978d;

    public a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f18978d = view;
    }

    @Override // c1.e
    public Object a(z1.g gVar, z zVar, Continuation continuation) {
        z1.g gVarD = gVar.d(a0.d(zVar));
        this.f18978d.requestRectangleOnScreen(new Rect((int) gVarD.f441013a, (int) gVarD.f441014b, (int) gVarD.f441015c, (int) gVarD.f441016d), false);
        return f0.f319900a;
    }
}

package cb5;

import android.view.GestureDetector;
import android.view.View;

/* loaded from: classes10.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f21944a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f21945b;

    /* renamed from: c, reason: collision with root package name */
    public final b f21946c;

    /* renamed from: d, reason: collision with root package name */
    public final GestureDetector f21947d;

    /* renamed from: e, reason: collision with root package name */
    public final m f21948e;

    public j0(View view, di5.l lVar, di5.l lVar2, di5.l lVar3, di5.l onSingleTapConfirmedCallback, di5.l onLongPressCallback, di5.l onDoubleTapPressCallback, di5.l onDoubleTapUpCallback, di5.p canDrag, di5.r onGestureCallback, di5.l onEndCallback, int i16, kotlin.jvm.internal.i iVar) {
        di5.l lVar4 = (i16 & 2) != 0 ? null : lVar;
        di5.l lVar5 = (i16 & 4) != 0 ? null : lVar2;
        di5.l lVar6 = (i16 & 8) != 0 ? null : lVar3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(onSingleTapConfirmedCallback, "onSingleTapConfirmedCallback");
        kotlin.jvm.internal.o.g(onLongPressCallback, "onLongPressCallback");
        kotlin.jvm.internal.o.g(onDoubleTapPressCallback, "onDoubleTapPressCallback");
        kotlin.jvm.internal.o.g(onDoubleTapUpCallback, "onDoubleTapUpCallback");
        kotlin.jvm.internal.o.g(canDrag, "canDrag");
        kotlin.jvm.internal.o.g(onGestureCallback, "onGestureCallback");
        kotlin.jvm.internal.o.g(onEndCallback, "onEndCallback");
        this.f21946c = new b(new g0(this, lVar4, onDoubleTapUpCallback, lVar5, lVar6));
        this.f21947d = new GestureDetector(view.getContext(), new i0(onSingleTapConfirmedCallback, onLongPressCallback, this, onDoubleTapPressCallback));
        this.f21948e = new m(view, canDrag, new h0(this, onGestureCallback, onEndCallback));
    }
}

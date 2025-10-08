package w65;

import com.tencent.mm.view.drawer.RecyclerViewDrawerSquares;
import oh5.f0;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerViewDrawerSquares f389468d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f389469e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(RecyclerViewDrawerSquares recyclerViewDrawerSquares, int i16) {
        super(0);
        this.f389468d = recyclerViewDrawerSquares;
        this.f389469e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerViewDrawerSquares recyclerViewDrawerSquares = this.f389468d;
        recyclerViewDrawerSquares.setOpening(false);
        d onOpenDrawerListener = recyclerViewDrawerSquares.getOnOpenDrawerListener();
        if (onOpenDrawerListener != null) {
            onOpenDrawerListener.c(true, false, this.f389469e);
        }
        return f0.f319900a;
    }
}

package w65;

import com.tencent.mm.view.drawer.TextStatusRecyclerViewDrawerSquares;
import oh5.f0;

/* loaded from: classes2.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusRecyclerViewDrawerSquares f389483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f389484e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares, int i16) {
        super(0);
        this.f389483d = textStatusRecyclerViewDrawerSquares;
        this.f389484e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares = this.f389483d;
        textStatusRecyclerViewDrawerSquares.setOpening(false);
        r onOpenDrawerListener = textStatusRecyclerViewDrawerSquares.getOnOpenDrawerListener();
        if (onOpenDrawerListener != null) {
            onOpenDrawerListener.c(true, false, this.f389484e);
        }
        return f0.f319900a;
    }
}

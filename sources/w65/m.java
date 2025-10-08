package w65;

import com.tencent.mm.view.drawer.RecyclerViewDrawerSquares;

/* loaded from: classes2.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerViewDrawerSquares f389470d;

    /* renamed from: e */
    public final /* synthetic */ int f389471e;

    public m(RecyclerViewDrawerSquares recyclerViewDrawerSquares, int i16) {
        this.f389470d = recyclerViewDrawerSquares;
        this.f389471e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerViewDrawerSquares recyclerViewDrawerSquares = this.f389470d;
        recyclerViewDrawerSquares.f200207r.invoke(new l(recyclerViewDrawerSquares, this.f389471e));
    }
}

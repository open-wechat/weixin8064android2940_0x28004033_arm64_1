package w65;

import com.tencent.mm.view.drawer.TextStatusRecyclerViewDrawerSquares;

/* loaded from: classes2.dex */
public final class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextStatusRecyclerViewDrawerSquares f389455d;

    /* renamed from: e */
    public final /* synthetic */ int f389456e;

    public a0(TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares, int i16) {
        this.f389455d = textStatusRecyclerViewDrawerSquares;
        this.f389456e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextStatusRecyclerViewDrawerSquares textStatusRecyclerViewDrawerSquares = this.f389455d;
        textStatusRecyclerViewDrawerSquares.f200236r.invoke(new z(textStatusRecyclerViewDrawerSquares, this.f389456e));
    }
}

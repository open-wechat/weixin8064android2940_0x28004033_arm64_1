package od2;

import android.widget.EditText;

/* loaded from: classes3.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f318706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f318707e;

    public y0(EditText editText, g1 g1Var) {
        this.f318706d = editText;
        this.f318707e = g1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f318706d.clearFocus();
        g1 g1Var = this.f318707e;
        int i16 = g1Var.f318180r;
        g1Var.notifyItemChanged(i16, Integer.valueOf(i16));
    }
}

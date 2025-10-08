package s65;

import android.graphics.Rect;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class e6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f6 f352405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f352406e;

    public e6(f6 f6Var, int i16) {
        this.f352405d = f6Var;
        this.f352406e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        f6 f6Var = this.f352405d;
        f6Var.getWindowVisibleDisplayFrame(rect);
        f6Var.findViewById(R.id.auj).setPadding(0, 0, 0, this.f352406e);
    }
}

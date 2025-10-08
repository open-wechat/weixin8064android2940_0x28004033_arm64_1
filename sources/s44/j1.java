package s44;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;

/* loaded from: classes.dex */
public final class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f351834d;

    public j1(Context context) {
        this.f351834d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b4 b4Var = new b4(this.f351834d);
        b4Var.d(R.string.n2f);
        b4Var.c();
    }
}

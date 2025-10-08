package a15;

import android.content.Context;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes6.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f644e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WindowManager f645f;

    public p0(a1 a1Var, Context context, WindowManager windowManager) {
        this.f643d = a1Var;
        this.f644e = context;
        this.f645f = windowManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1 a1Var = this.f643d;
        Context context = this.f644e;
        a1Var.da(context, this.f645f);
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.d(R.string.nvt);
        b4Var.b(R.raw.icons_filled_info);
        b4Var.c();
    }
}

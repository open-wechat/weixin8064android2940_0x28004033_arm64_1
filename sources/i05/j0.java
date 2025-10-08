package i05;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.e1;

/* loaded from: classes7.dex */
public class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f266030a;

    /* renamed from: b, reason: collision with root package name */
    public r3 f266031b = null;

    public j0(Context context) {
        this.f266030a = context;
    }

    public void a(Runnable runnable) {
        Context context = this.f266030a;
        this.f266031b = e1.P(context, context.getResources().getString(R.string.f46545yv), this.f266030a.getResources().getString(R.string.e_), true, false, new e0(this, runnable));
    }

    public void b(Runnable runnable, Runnable runnable2) {
        runnable.run();
        Context context = this.f266030a;
        this.f266031b = e1.P(context, context.getResources().getString(R.string.f46545yv), this.f266030a.getResources().getString(R.string.f45855ed), true, false, new f0(this, runnable2));
    }

    public void c() {
        r3 r3Var = this.f266031b;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f266031b = null;
        }
    }
}

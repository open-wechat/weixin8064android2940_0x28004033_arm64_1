package da1;

import android.content.DialogInterface;
import android.os.Looper;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x3;
import wd1.a2;
import wd1.g1;

/* loaded from: classes8.dex */
public final class k implements DialogInterface {

    /* renamed from: d */
    public o0.a f209391d;

    /* renamed from: e */
    public e4 f209392e;

    /* renamed from: f */
    public a2 f209393f;

    /* renamed from: g */
    public DialogInterface.OnCancelListener f209394g;

    /* renamed from: h */
    public int f209395h;

    /* renamed from: i */
    public boolean f209396i = false;

    /* renamed from: m */
    public boolean f209397m = false;

    public void b(AppBrandRuntime appBrandRuntime) {
        if (!x3.e()) {
            x3.h(new i(this, appBrandRuntime));
            return;
        }
        e4 e4Var = new e4(Looper.getMainLooper(), (d4) new j(this, appBrandRuntime), false);
        this.f209392e = e4Var;
        e4Var.c(500L, 500L);
    }

    @Override // android.content.DialogInterface
    public void cancel() {
        this.f209396i = true;
        a2 a2Var = this.f209393f;
        if (a2Var != null) {
            a2Var.cancel();
            return;
        }
        DialogInterface.OnCancelListener onCancelListener = this.f209394g;
        if (onCancelListener != null) {
            onCancelListener.onCancel(this);
        }
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        this.f209397m = true;
        a2 a2Var = this.f209393f;
        if (a2Var != null) {
            ((g1) a2Var).dismiss();
        }
    }
}

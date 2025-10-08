package wd1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.k6;
import wq4.r37;

/* loaded from: classes7.dex */
public class e0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ k6 f390631d;

    /* renamed from: e */
    public final /* synthetic */ r37 f390632e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f390633f;

    /* renamed from: g */
    public final /* synthetic */ c1 f390634g;

    public e0(c1 c1Var, k6 k6Var, r37 r37Var, Runnable runnable) {
        this.f390634g = c1Var;
        this.f390631d = k6Var;
        this.f390632e = r37Var;
        this.f390633f = runnable;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f390634g.i(this.f390631d, true, null, this.f390632e);
        this.f390633f.run();
    }
}

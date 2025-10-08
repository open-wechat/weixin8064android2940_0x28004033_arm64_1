package bf;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class z1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f15016d;

    public z1(c2 c2Var) {
        this.f15016d = c2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        c2 c2Var = this.f15016d;
        c2.b(c2Var, null, 0);
        AppBrandRuntime appBrandRuntime = c2Var.f14877d;
        if (appBrandRuntime != null) {
            appBrandRuntime.Y0(c2Var.f14895y);
        }
    }
}

package tc1;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f363492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f363493e;

    public d(k0 k0Var, LinearLayoutManager linearLayoutManager) {
        this.f363492d = k0Var;
        this.f363493e = linearLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iX = this.f363493e.x();
        k0 k0Var = this.f363492d;
        boolean z16 = iX >= k0Var.getItemCount() - 1;
        k0Var.getClass();
        m2.j("MicroMsg.AppBrandUserInfoRevokePage", "configManageArea, fixAtScreenBottom: " + z16, null);
        if (k0Var.f363520e == null) {
            m2.j("MicroMsg.AppBrandUserInfoRevokePage", "configManageArea, curUsageInfo is null", null);
        } else {
            k0Var.f363522g = Boolean.valueOf(z16);
            k0Var.notifyItemChanged(r0.f363541a - 1);
        }
    }
}

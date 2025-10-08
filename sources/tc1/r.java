package tc1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.k37;

/* loaded from: classes4.dex */
public final class r implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ k0 f363549d;

    public r(k0 k0Var) {
        this.f363549d = k0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        k37 k37Var = (k37) obj;
        m2.j("MicroMsg.AppBrandUserInfoRevokePage", "onChanged#usageInfoObservable", null);
        if (!n0.f363535a.e(k37Var)) {
            m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onChanged#usageInfoObservable, rawUsageInfo is null or invalid", null);
            return;
        }
        kotlin.jvm.internal.o.d(k37Var);
        p pVar = new p(k37Var);
        k0 k0Var = this.f363549d;
        k0Var.f363520e = pVar;
        k0Var.notifyDataSetChanged();
    }
}

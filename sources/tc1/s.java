package tc1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class s implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ k0 f363553d;

    public s(k0 k0Var) {
        this.f363553d = k0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        l0 l0Var = (l0) obj;
        m2.j("MicroMsg.AppBrandUserInfoRevokePage", "onChanged#pageModeObservable, pageMode: " + l0Var, null);
        if (l0Var == null) {
            m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onChanged#pageModeObservable, pageMode is null", null);
        } else {
            this.f363553d.notifyDataSetChanged();
        }
    }
}

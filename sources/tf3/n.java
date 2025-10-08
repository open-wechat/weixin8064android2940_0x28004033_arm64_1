package tf3;

import com.tencent.mm.sdk.platformtools.m2;
import i40.f0;

/* loaded from: classes7.dex */
public class n implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f364276a;

    public n(a0 a0Var) {
        this.f364276a = a0Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.ProfileMenuManager", "OpenLiteApp fail", null);
        this.f364276a.h();
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.ProfileMenuManager", "OpenLiteApp success", null);
    }
}

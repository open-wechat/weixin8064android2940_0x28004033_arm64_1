package b32;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class m0 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f11575a;

    public m0(di5.l lVar) {
        this.f11575a = lVar;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("FinderRouterApi", "OpenLiteApp fail", null);
        di5.l lVar = this.f11575a;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }

    @Override // i40.f0
    public void success() {
        m2.j("FinderRouterApi", "OpenLiteApp success", null);
        di5.l lVar = this.f11575a;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }
}

package d33;

import com.tencent.mm.sdk.platformtools.m2;
import i40.f0;

/* loaded from: classes6.dex */
public final class j implements f0 {

    /* renamed from: a */
    public final /* synthetic */ k f207793a;

    public j(k kVar) {
        this.f207793a = kVar;
    }

    @Override // i40.f0
    public void fail() {
        k kVar = this.f207793a;
        m2.j(kVar.f207794e, "openLiteApp fail!", null);
        kVar.r().invoke(kVar.h(1, "openLiteApp fail"));
    }

    @Override // i40.f0
    public void success() {
        k kVar = this.f207793a;
        m2.j(kVar.f207794e, "openLiteApp success!", null);
        kVar.r().invoke(kVar.k());
    }
}

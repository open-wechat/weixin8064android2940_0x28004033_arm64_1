package to4;

import com.tencent.mm.sdk.platformtools.m2;
import i40.d0;
import i40.f0;
import qo4.x$$a;

/* loaded from: classes8.dex */
public final class a implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f366430a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p70.h f366431b;

    public a(d0 d0Var, p70.h hVar) {
        this.f366430a = d0Var;
        this.f366431b = hVar;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.DeepLinkLiteAppHandler", "handleLiteApp, startLiteApp failed, appId: " + this.f366430a.f266620a, null);
        p70.h hVar = this.f366431b;
        if (hVar != null) {
            ((x$$a) hVar).a(false, null);
        }
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.DeepLinkLiteAppHandler", "handleLiteApp, startLiteApp success, appId: " + this.f366430a.f266620a, null);
        p70.h hVar = this.f366431b;
        if (hVar != null) {
            ((x$$a) hVar).a(true, null);
        }
    }
}

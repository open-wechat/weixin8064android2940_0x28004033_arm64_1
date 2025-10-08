package dj;

import com.tencent.mm.pluginsdk.model.app.t4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class o implements t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ej.l f211855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f211856b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f211857c;

    public o(ej.l lVar, w wVar, String str) {
        this.f211855a = lVar;
        this.f211856b = wVar;
        this.f211857c = str;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public final void a(boolean z16, boolean z17) {
        m2.j("MagicAdCommonFeatureService", "handleAdOpen, launchAppByWeChat, launchSuccess: " + z16 + ", launchCancel: " + z17, null);
        ej.l lVar = this.f211855a;
        if (z16) {
            if (lVar != null) {
                lVar.onJumpAppCheckExpose();
            }
            if (lVar != null) {
                lVar.onJumpAppSuccess();
            }
            ej.i.Bg(this.f211856b, this.f211857c, e0.f211828m, null, 4, null);
            return;
        }
        if (!z17) {
            if (lVar != null) {
                lVar.onJumpAppFail();
            }
        } else {
            if (lVar != null) {
                lVar.onJumpAppCheckExpose();
            }
            if (lVar != null) {
                lVar.onJumpAppCancel();
            }
            ej.i.Bg(this.f211856b, this.f211857c, e0.f211829n, null, 4, null);
        }
    }
}

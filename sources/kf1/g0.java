package kf1;

import com.tencent.mm.pluginsdk.model.app.t4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class g0 implements t4 {

    /* renamed from: a */
    public final /* synthetic */ boolean f289031a;

    /* renamed from: b */
    public final /* synthetic */ u0 f289032b;

    /* renamed from: c */
    public final /* synthetic */ String f289033c;

    /* renamed from: d */
    public final /* synthetic */ String f289034d;

    public g0(boolean z16, u0 u0Var, String str, String str2) {
        this.f289031a = z16;
        this.f289032b = u0Var;
        this.f289033c = str;
        this.f289034d = str2;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        m2.j("FlutterBizAudioInteractPlugin", "launchApplicationWithUrl onLaunchApp launchSuccess: " + z16 + ", launchCancel: " + z17, null);
        if (z17 || z16) {
            return;
        }
        boolean z18 = this.f289031a;
        u0 u0Var = this.f289032b;
        if (z18) {
            u0Var.gotoAppInstallPage(this.f289033c);
        } else {
            u0Var.goToWebPage(this.f289034d, -1L);
        }
    }
}

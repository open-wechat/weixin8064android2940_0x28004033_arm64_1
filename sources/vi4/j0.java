package vi4;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes6.dex */
public final class j0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f382853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f382854e;

    public j0(m0 m0Var, String str) {
        this.f382853d = m0Var;
        this.f382854e = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        m0 m0Var = this.f382853d;
        m0Var.f382874t++;
        String str = this.f382854e;
        m0Var.f382861d.evaluateJavascript(str, new h0(m0Var, str));
        return false;
    }
}

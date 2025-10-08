package qe2;

import android.webkit.ValueCallback;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f336101a;

    public c0(v0 v0Var) {
        this.f336101a = v0Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        try {
            boolean z16 = true;
            if (new JSONObject((String) obj).optInt("accept") != 1) {
                z16 = false;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryAudienceUIC", "accepted", null);
                v0.B3(this.f336101a);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryAudienceUIC", "not accepted", null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderLiveLotteryAudienceUIC", e16, "parse back value failed", new Object[0]);
        }
    }
}

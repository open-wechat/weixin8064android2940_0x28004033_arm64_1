package o80;

import com.tencent.mm.feature.revoke.RevokeChattingLandingPageUIC;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RevokeChattingLandingPageUIC f317294d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(RevokeChattingLandingPageUIC revokeChattingLandingPageUIC) {
        super(0);
        this.f317294d = revokeChattingLandingPageUIC;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            return this.f317294d.getIntent().getStringExtra("KEY_HOME_PAGE_CLS");
        } catch (Throwable th6) {
            m2.n("MRevokeChat.LandingPageUIC", th6, "parse homePageCls err", new Object[0]);
            return null;
        }
    }
}

package jr;

import com.tencent.mm.autogen.events.WeChatFrontBackEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import dl.e20;

/* loaded from: classes8.dex */
public class b0 extends com.tencent.mm.sdk.event.n {
    public b0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        e20 e20Var;
        WeChatFrontBackEvent weChatFrontBackEvent = (WeChatFrontBackEvent) iEvent;
        x01.m mVarAa = x01.m.aa();
        mVarAa.getClass();
        if (weChatFrontBackEvent != null && (e20Var = weChatFrontBackEvent.f52319g) != null) {
            mVarAa.f419139e = false;
            if (e20Var.f212678a == 7) {
                long j16 = mVarAa.f419138d;
                boolean z16 = x8.f182599a;
                if (System.currentTimeMillis() - j16 <= 10000) {
                    mVarAa.f419139e = true;
                }
                mVarAa.f419138d = 0L;
            }
            if (e20Var.f212678a == 7) {
                long j17 = e20Var.f212679b;
                a11.b bVarAa = a11.b.aa();
                bVarAa.requireAccountInitialized();
                r4 r4VarA = bVarAa.f426d.a();
                long j18 = r4VarA == null ? 0L : r4VarA.getLong("calendar_first_enter_app_time", 0L);
                int iA = y01.a.a(j18);
                boolean z17 = x8.f182599a;
                if (iA != y01.a.a(System.currentTimeMillis())) {
                    j18 = 0;
                }
                if (j18 <= 0) {
                    a11.b bVarAa2 = a11.b.aa();
                    bVarAa2.requireAccountInitialized();
                    bVarAa2.f426d.c("calendar_first_enter_app_time", j17);
                }
            }
        }
        return false;
    }
}

package f03;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tenpay.android.wechat.TenpaySecureEditText;
import v55.c1;

/* loaded from: classes10.dex */
public final class w0 implements TenpaySecureEditText.I993EnvListener {

    /* renamed from: a, reason: collision with root package name */
    public static final w0 f224907a = new w0();

    @Override // com.tenpay.android.wechat.TenpaySecureEditText.I993EnvListener
    public final boolean is993Env() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_sm2_993_abtest, false);
        boolean z16 = c1.f378898a.i(v55.y.RepairerConfig_Pay_993TEST_Int, 0) == 1;
        boolean zA = vs4.c.a();
        boolean z17 = v9.f182562d;
        m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "[is993Env] isSvrOpen: " + zNa + ", isLocalOpen: " + z16 + " , hasDebugger: " + zA + ", is993WXPayUsed: " + z17, null);
        if (zA && z17) {
            m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "[is993Env] true\uff1ahasDebugger && is993WXPayUsed", null);
        } else {
            if (!zA || !z16) {
                return zNa;
            }
            m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "[is993Env] true\uff1ahasDebugger && isLocalOpen", null);
        }
        return true;
    }
}

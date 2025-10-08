package c94;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.TingADErrorCode;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class i implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ di5.l f21059a;

    /* renamed from: b */
    public final /* synthetic */ c0 f21060b;

    /* renamed from: c */
    public final /* synthetic */ h0 f21061c;

    public i(di5.l lVar, c0 c0Var, h0 h0Var) {
        this.f21059a = lVar;
        this.f21060b = c0Var;
        this.f21061c = h0Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        h0 h0Var = this.f21061c;
        c0 c0Var = this.f21060b;
        di5.l lVar = this.f21059a;
        try {
            boolean zOptBoolean = new JSONObject(str).optBoolean("isEnded");
            m2.j("MicroMsg.TingAdHelper", "openAD result = " + str + ", isEnded = " + zOptBoolean, null);
            if (zOptBoolean) {
                l.f21068a.a(3, null);
                l.c(lVar, c0Var, h0Var, TingADErrorCode.FULL_WATCHED);
            } else {
                l.f21068a.a(4, null);
                l.c(lVar, c0Var, h0Var, TingADErrorCode.ABORT);
            }
        } catch (Exception e16) {
            l.f21068a.a(11, null);
            m2.n("MicroMsg.TingAdHelper", e16, "parse back value failed", new Object[0]);
            l.c(lVar, c0Var, h0Var, TingADErrorCode.OPEN_FAIL);
        }
    }
}

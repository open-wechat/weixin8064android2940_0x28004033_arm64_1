package th0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.trtc.TRTCCloud;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class b implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f364374d;

    public b(q qVar) {
        this.f364374d = qVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() throws JSONException {
        q qVar = this.f364374d;
        TRTCCloud tRTCCloudR = qVar.R();
        lf0.g gVarT0 = qVar.T0();
        qVar.U0(gVarT0, qVar.S().f289602u, qVar.S().f289601t);
        String string = gVarT0.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        byte[] bytes = string.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        tRTCCloudR.sendSEIMsg(bytes, 1);
        return true;
    }
}

package xh4;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import org.json.JSONException;
import ph5.c1;
import yt4.i0;
import yt4.m0;

/* loaded from: classes8.dex */
public final class w implements m0 {

    /* renamed from: a */
    public final /* synthetic */ Activity f423922a;

    /* renamed from: b */
    public final /* synthetic */ String f423923b;

    /* renamed from: c */
    public final /* synthetic */ x f423924c;

    public w(Activity activity, String str, x xVar) {
        this.f423922a = activity;
        this.f423923b = str;
        this.f423924c = xVar;
    }

    @Override // yt4.m0
    public final void a(i0 i0Var) throws JSONException {
        int i16 = i0Var == null ? -1 : v.f423921a[i0Var.ordinal()];
        x xVar = this.f423924c;
        int i17 = 2;
        if (i16 != 1) {
            if (i16 != 2) {
                m2.e("MicroMsg.LiteAppJsApiRequestSystemCapabilityAuthorization", "requestPermission error: " + i0Var.f439641d, null);
                xVar.f134946e.b("requestPermission error");
                return;
            }
            i17 = 1;
        } else if (!s3.h.e(this.f423922a, this.f423923b)) {
            i17 = 6;
        }
        xVar.f134946e.e(c1.j(new oh5.l("retCode", 0), new oh5.l("status", Integer.valueOf(i17)), new oh5.l(StateEvent.ProcessResult.SUCCEED, Boolean.valueOf(i0Var == i0.GRANTED))));
    }
}

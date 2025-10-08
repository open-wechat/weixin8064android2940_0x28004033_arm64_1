package vh4;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import gj4.y2;
import java.util.Map;
import ph5.c1;
import yt4.m0;

/* loaded from: classes8.dex */
public final class a0 implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f381812a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f381813b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.j f381814c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f381815d;

    public a0(Activity activity, String str, gj4.j jVar, y2 y2Var) {
        this.f381812a = activity;
        this.f381813b = str;
        this.f381814c = jVar;
        this.f381815d = y2Var;
    }

    @Override // yt4.m0
    public final void a(yt4.i0 i0Var) {
        int i16 = i0Var == null ? -1 : z.f381882a[i0Var.ordinal()];
        int i17 = 2;
        if (i16 != 1) {
            if (i16 == 2) {
                i17 = 3;
            } else {
                if (i16 != 3) {
                    m2.e("MicorMsg.RequestSystemCapabilityAuthorizationJsApi", "requestPermission error: " + i0Var.f439641d, null);
                    return;
                }
                i17 = 1;
            }
        } else if (!s3.h.e(this.f381812a, this.f381813b)) {
            i17 = 6;
        }
        Map mapJ = c1.j(new oh5.l("retCode", 0), new oh5.l("status", Integer.valueOf(i17)), new oh5.l(StateEvent.ProcessResult.SUCCEED, Boolean.valueOf(i0Var == yt4.i0.GRANTED)));
        gj4.g gVar = this.f381814c.f247399d;
        y2 y2Var = this.f381815d;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", mapJ);
    }
}

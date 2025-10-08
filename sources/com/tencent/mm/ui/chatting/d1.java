package com.tencent.mm.ui.chatting;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class d1 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f188430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f188431e;

    public d1(w0 w0Var, boolean z16) {
        this.f188431e = w0Var;
        this.f188430d = z16;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws Throwable {
        boolean z16 = this.f188430d;
        w0 w0Var = this.f188431e;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "speaker true", null);
            Context context = w0Var.f193247r;
            if (context != null) {
                w0Var.f193246q.V(R.raw.icons_outlined_speaker, R.color.f35342m, context.getString(R.string.fdp), 2000L);
            }
            w0Var.G(true);
            w0Var.K();
            if (w0Var.f193235J) {
                w0Var.B(Math.max(w0Var.f193253x - 2000, 0L));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "speaker off", null);
            w0Var.G(false);
            if (w0Var.f193235J) {
                w0Var.K();
                w0Var.B(Math.max(w0Var.f193253x - 2000, 0L));
            } else if (((vk.j) w0Var.f193240h).b()) {
                ((vk.j) w0Var.f193240h).f383669j = false;
                w0Var.t(false, true);
            }
        }
        return false;
    }
}

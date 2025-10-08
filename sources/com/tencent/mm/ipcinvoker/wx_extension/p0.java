package com.tencent.mm.ipcinvoker.wx_extension;

import android.content.Context;
import com.tencent.mm.ipcinvoker.wx_extension.service.MainProcessIPCService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.TimeUnit;
import rd5.t0;

@cv4.b
/* loaded from: classes6.dex */
public class p0 extends bv4.w implements i0, com.tencent.mm.ipcinvoker.c0 {

    /* renamed from: d */
    public static final long f64440d = TimeUnit.DAYS.toMillis(1);

    /* renamed from: e */
    public static final /* synthetic */ int f64441e = 0;

    @Override // bv4.w
    public void onCreate(Context context) {
        m2.j("MicroMsg.PluginIPC", "execute(%s)", com.tencent.mm.app.z.f51272c);
        if (a3.q()) {
            ((t0) t0.f344539d).p(new n0(this));
        }
        com.tencent.mm.ipcinvoker.q.f64386h = this;
        com.tencent.mm.ipcinvoker.i0.b();
        if (a3.v()) {
            com.tencent.mm.ipcinvoker.i0.a(MainProcessIPCService.f64459e);
        }
    }
}

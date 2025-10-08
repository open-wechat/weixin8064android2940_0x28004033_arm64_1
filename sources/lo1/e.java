package lo1;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.g0;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import lz.h;

@cv4.b
/* loaded from: classes6.dex */
public class e extends w {
    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("MicroMsg.OpenVoice.PluginCloudVoice", "hy: account release. uninit openvoice so", null);
        ((kz.a) ((h) n0.c(h.class))).da("appbrand");
        o2.INSTANCE.getClass();
        m2.j("MicroMsg.OpenVoice.OpenVoiceNativeEngine", "unInit ret:" + g0.f90470c.UnInit(), null);
    }
}

package com.tencent.mars.smc;

import bv4.n0;
import com.tencent.mars.Mars2;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;
import kotlin.Metadata;
import rd5.t0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\u0006\u0010\u0007\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mars/smc/SmcConfig;", "", "Loh5/f0;", "setFreqLimit", "updateConfig", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class SmcConfig {
    public static final SmcConfig INSTANCE = new SmcConfig();
    private static final String TAG = "MicroMsg.SmcConfig";

    private SmcConfig() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFreqLimit() {
        WxUdrResource wxUdrResourceMa = ((r0) ((e0) n0.c(e0.class))).ma("ilinkres_6eea8388", "kv_idkey_config");
        boolean z16 = false;
        if (wxUdrResourceMa != null) {
            if (wxUdrResourceMa.getPath().length() > 0) {
                z16 = true;
            }
        }
        if (z16) {
            wxUdrResourceMa.getPath();
            ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).updateFreqLimitConfig(wxUdrResourceMa.getPath());
        }
    }

    public final void updateConfig() {
        String str = TAG;
        m2.j(str, "updateConfig process name: " + z.f51272c, null);
        if (a3.q()) {
            setFreqLimit();
        } else {
            if (!a3.s()) {
                m2.j(str, "FreqLimit ignore", null);
                return;
            }
            ((t0) t0.f344539d).j(new Runnable() { // from class: com.tencent.mars.smc.SmcConfig.updateConfig.1
                @Override // java.lang.Runnable
                public final void run() {
                    SmcConfig.INSTANCE.setFreqLimit();
                }
            }, 5000L);
        }
    }
}

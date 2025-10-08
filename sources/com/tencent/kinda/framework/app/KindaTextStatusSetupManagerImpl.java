package com.tencent.kinda.framework.app;

import android.content.DialogInterface;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KindaTextStatusSetupManager;
import com.tencent.kinda.gen.VoidBoolStringCallback;
import com.tencent.mm.R;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import e64.q;
import e64.r0;
import s44.g1;
import s44.i1;
import tw4.e1;

/* loaded from: classes8.dex */
public class KindaTextStatusSetupManagerImpl implements KindaTextStatusSetupManager {
    private final String TAG = "MicorMsg.KindaTextStatusSetupManagerImpl";

    @Override // com.tencent.kinda.gen.KindaTextStatusSetupManager
    public void setupTextStatusImpl(String str, final String str2, String str3, int i16, final VoidBoolStringCallback voidBoolStringCallback) {
        m2.j("MicorMsg.KindaTextStatusSetupManagerImpl", "leadViewInfo click jump status", null);
        q qVar = new q();
        qVar.f219305d = str2;
        qVar.f219306e = str3;
        i1 i1Var = new i1(null);
        i1Var.f219005d = str;
        i1Var.f219006e = qVar;
        i1Var.f219013o = String.valueOf(i16);
        g0.INSTANCE.c(24498, 1, str2);
        ((StatusThirdShareFeatureService) ((ja0.g0) n0.c(ja0.g0.class))).ya(KindaContext.get(), i1Var, new g1() { // from class: com.tencent.kinda.framework.app.KindaTextStatusSetupManagerImpl.1
            @Override // s44.g1
            public void onFinishAction(int i17, String str4, r0 r0Var) {
                m2.j("MicorMsg.KindaTextStatusSetupManagerImpl", "onFinishAction result :%s", Integer.valueOf(i17));
                if (i17 == 0) {
                    m2.j("MicorMsg.KindaTextStatusSetupManagerImpl", "onFinishAction click ok", null);
                    g0.INSTANCE.c(24498, 3, str2);
                    if (voidBoolStringCallback == null || r0Var == null || r0Var.f219322d != 2) {
                        return;
                    }
                    m2.j("MicorMsg.KindaTextStatusSetupManagerImpl", "desc :%s", r0Var.f219323e.f219361d);
                    voidBoolStringCallback.call(true, KindaContext.get().getString(R.string.ksi, r0Var.f219323e.f219361d));
                    return;
                }
                if (i17 == 1) {
                    m2.j("MicorMsg.KindaTextStatusSetupManagerImpl", "onFinishAction click error", null);
                    g0.INSTANCE.c(24498, 4, str2);
                    e1.x(KindaContext.get(), KindaContext.get().getString(R.string.ksj), "", KindaContext.get().getString(R.string.ke6), new DialogInterface.OnClickListener() { // from class: com.tencent.kinda.framework.app.KindaTextStatusSetupManagerImpl.1.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i18) {
                            m2.j("MicorMsg.KindaTextStatusSetupManagerImpl", "click AlertDialog", null);
                        }
                    });
                } else {
                    if (i17 != 2) {
                        m2.j("MicorMsg.KindaTextStatusSetupManagerImpl", "onFinishAction default", null);
                        return;
                    }
                    m2.j("MicorMsg.KindaTextStatusSetupManagerImpl", "onFinishAction click cancel", null);
                    g0.INSTANCE.c(24498, 2, str2);
                    VoidBoolStringCallback voidBoolStringCallback2 = voidBoolStringCallback;
                    if (voidBoolStringCallback2 != null) {
                        voidBoolStringCallback2.call(false, "");
                    }
                }
            }
        });
    }
}

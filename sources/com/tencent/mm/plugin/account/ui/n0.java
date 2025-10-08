package com.tencent.mm.plugin.account.ui;

import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public class n0 implements tw4.o4 {
    public n0(BaseLoginVoiceUI baseLoginVoiceUI) {
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.size() == 0) {
            g4Var.a(TXLiteAVCode.WARNING_MICROPHONE_HOWLING_DETECTED, R.string.ghr);
            if (((sg1.t) ((tt.u) bv4.n0.c(tt.u.class))).sa()) {
                g4Var.a(7011, R.string.o2y);
            }
            if (!oj.A()) {
                g4Var.a(7003, R.string.nyf);
            }
            g4Var.a(7004, R.string.l8m);
            if (!com.tencent.mm.sdk.platformtools.k2.l()) {
                g4Var.a(7009, R.string.l8j);
            }
            g4Var.a(7010, R.string.lsd);
        }
    }
}

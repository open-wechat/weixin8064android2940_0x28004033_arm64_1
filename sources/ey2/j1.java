package ey2;

import android.os.Bundle;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayReceiveCardUI;
import xp4.l3;

/* loaded from: classes4.dex */
public class j1 implements com.tencent.mm.pluginsdk.ui.span.x {
    public j1(HoneyPayReceiveCardUI honeyPayReceiveCardUI) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x
    public Object a(l3 l3Var) {
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x
    public Object b(l3 l3Var) {
        Object obj;
        if (l3Var.f426039d != 1 || (obj = l3Var.f426040e) == null || !(obj instanceof Bundle) || !((Bundle) obj).getBoolean("click_help", false)) {
            return null;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15191, 0, 1, 0, 0, 0, 0);
        return null;
    }
}

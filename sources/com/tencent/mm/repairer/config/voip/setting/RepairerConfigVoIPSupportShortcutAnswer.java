package com.tencent.mm.repairer.config.voip.setting;

import com.tencent.mm.repairer.group.voip.RepairerGroupVoIP;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/voip/setting/RepairerConfigVoIPSupportShortcutAnswer;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigVoIPSupportShortcutAnswer extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VOIP_SupportShortcutAnswer_Int";
    }

    @Override // ur4.g
    public String c() {
        return "VoIP \u652f\u6301\u4f7f\u7528\u5916\u7f6e\u8bbe\u5907\u5feb\u6377\u63a5\u901a";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupVoIP.class;
    }

    @Override // ur4.d
    public Object h() {
        return -1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_xsetting_shortcut_voip_answer_support";
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u5173", "\u5b9e\u9a8c\u914d\u7f6e", "\u5f00");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("-1", "0", "1");
    }
}

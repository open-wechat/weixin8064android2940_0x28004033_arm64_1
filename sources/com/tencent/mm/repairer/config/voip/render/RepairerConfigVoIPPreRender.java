package com.tencent.mm.repairer.config.voip.render;

import com.tencent.mm.repairer.group.voip.RepairerGroupVoIP;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/voip/render/RepairerConfigVoIPPreRender;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigVoIPPreRender extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VOIP_VoIPPreRender_Int";
    }

    @Override // ur4.g
    public String c() {
        return "VoIP\u9884\u6e32\u67d3";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupVoIP.class;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u8ddf\u968f", "\u542f\u7528", "\u5173\u95ed");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}

package com.tencent.mm.repairer.config.voip.encode;

import com.tencent.mm.repairer.group.voip.RepairerGroupVoIPEncode;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/voip/encode/RepairerConfigVoIPUseVcodecMix;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerConfigVoIPUseVcodecMix extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VOIP_UseVCodecMixRes_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u4f7f\u7528Vcodec\u6df7\u5206\u8f6f\u7f16";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupVoIPEncode.class;
    }
}

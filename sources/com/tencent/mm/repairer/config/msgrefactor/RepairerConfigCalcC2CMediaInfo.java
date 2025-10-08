package com.tencent.mm.repairer.config.msgrefactor;

import com.tencent.mm.repairer.group.RepairerGroupMsgRefactor;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgrefactor/RepairerConfigCalcC2CMediaInfo;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigCalcC2CMediaInfo extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_CalcC2CMediaInfo";
    }

    @Override // ur4.g
    public String c() {
        return "\u8ba1\u7b97C2C\u7c7b\u578b\u5a92\u4f53\u4fe1\u606f\uff08\u5305\u62ec\u6587\u4ef6\u6570\uff09";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMsgRefactor.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        int i17 = 1;
        if (!((i16 == 788529167 || i16 == 788529166) || c.a()) && !y8.b(z.f182623h)) {
            i17 = 0;
        }
        return Integer.valueOf(i17);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_msg_refactor_calc_c2c_mediainfo";
    }
}

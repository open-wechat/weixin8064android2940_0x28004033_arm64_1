package com.tencent.mm.repairer.config.msgsync;

import com.tencent.mm.repairer.group.RepairerGroupMsgSync;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgsync/RepairerConfigDistinctAtMeOrAtAllToNotify;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigDistinctAtMeOrAtAllToNotify extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_DistinctAtMeOrAtAllToNotify";
    }

    @Override // ur4.g
    public String c() {
        return "\u804a\u5929\u6458\u8981\u662f\u5426\u533a\u5206[@\u6211]\u4e0e[@all]";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMsgSync.class;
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
        return "clicfg_distinct_at_me_or_all_to_notify";
    }
}

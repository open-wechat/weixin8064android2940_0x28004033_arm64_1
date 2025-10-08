package com.tencent.mm.repairer.config.msgsync;

import com.tencent.mm.repairer.group.RepairerGroupMsgSync;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/msgsync/RepairerConfigNewInitSupportInitContact;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigNewInitSupportInitContact extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_NewInitNewBatch";
    }

    @Override // ur4.g
    public String c() {
        return "newInit\u652f\u6301initContact";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMsgSync.class;
    }

    @Override // ur4.g
    public int f() {
        return 1;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return Integer.valueOf(((i16 == 788529167 || i16 == 788529166) || c.a()) ? 1 : 0);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_new_init_support_init_contact";
    }
}

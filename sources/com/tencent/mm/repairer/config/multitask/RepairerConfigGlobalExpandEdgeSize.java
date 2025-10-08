package com.tencent.mm.repairer.config.multitask;

import com.tencent.mm.repairer.group.RepairerGroupMultiTask;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.e;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/multitask/RepairerConfigGlobalExpandEdgeSize;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigGlobalExpandEdgeSize extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_GlobalExpandEdgeSize";
    }

    @Override // ur4.g
    public String c() {
        return "\u4fa7\u6ed1\u6269\u5927\u70ed\u533a\u8fdb\u8d1f\u4e00\u5c4f";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMultiTask.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        return (((i16 == 788529167 || i16 == 788529166) || c.a()) || y8.a(z.f182623h) || y8.b(z.f182623h)) ? "2,3,25,26" : "";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_multitask_enable_expand_edge_size";
    }
}

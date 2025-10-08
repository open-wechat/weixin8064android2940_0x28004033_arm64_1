package com.tencent.mm.repairer.config.ad;

import com.tencent.mm.repairer.group.RepairerGroupAd;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ad/RepairerConfigEnableAvifFallback;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RepairerConfigEnableAvifFallback extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Enable_Ad_Avif_Fallback_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u5e7f\u544a\u542f\u7528\u56fe\u7247\u52a0\u8f7dAVIF\u5931\u8d25\u56de\u6eda\u7b56\u7565";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupAd.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u9ed8\u8ba4", "\u6253\u5f00", "\u5173\u95ed");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}

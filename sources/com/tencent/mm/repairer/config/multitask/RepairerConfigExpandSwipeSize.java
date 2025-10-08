package com.tencent.mm.repairer.config.multitask;

import com.tencent.mm.repairer.group.RepairerGroupMultiTask;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;
import vs4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/multitask/RepairerConfigExpandSwipeSize;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigExpandSwipeSize extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ExpandSwipeSize";
    }

    @Override // ur4.g
    public String c() {
        return "\u70ed\u533a\u6269\u5927\u5927\u5c0f";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMultiTask.class;
    }

    @Override // ur4.d
    public Object h() {
        int i16 = z.f182623h;
        boolean z16 = true;
        if (!(i16 == 788529167 || i16 == 788529166) && !c.a()) {
            z16 = false;
        }
        return Integer.valueOf((z16 || y8.a(z.f182623h) || y8.b(z.f182623h)) ? 40 : 0);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_expand_swipe_size";
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("1", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "20", "40", "60");
    }
}

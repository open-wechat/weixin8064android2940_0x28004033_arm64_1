package com.tencent.mm.repairer.config.ting;

import com.tencent.mm.repairer.group.RepairerGroupTing;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/ting/RepairerConfigTingCenterRecommendRequestLimit;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigTingCenterRecommendRequestLimit extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_TingCenterRecommendRequestLimit";
    }

    @Override // ur4.g
    public String c() {
        return "\u4e0b\u62c9\u4e2d\u63a7\u4e2a\u6027\u6b4c\u5355\u8bf7\u6c42\u6570\u636e\u95f4\u9694";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTing.class;
    }

    @Override // ur4.d
    public Object h() {
        return 240;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("1min", "30min", "6h");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("1", PayuSecureEncrypt.ENCRYPT_VERSION_HASH, "240");
    }
}

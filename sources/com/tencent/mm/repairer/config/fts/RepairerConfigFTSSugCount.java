package com.tencent.mm.repairer.config.fts;

import com.tencent.mm.repairer.group.RepairerGroupFTSSugg;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/fts/RepairerConfigFTSSugCount;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigFTSSugCount extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FTSSugCount_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u5f3a\u63d2\u6761\u6570";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupFTSSugg.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("0\uff08\u4f7f\u7528\u540e\u53f0\u6761\u6570\uff09", "1", "2", "3", "4", "5", "6", "7", "8", "9", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2", "3", "4", "5", "6", "7", "8", "9", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
    }
}

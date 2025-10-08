package com.tencent.mm.repairer.config.newlife;

import com.tencent.mm.repairer.group.RepairerGroupNewLife;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/newlife/RepairerConfigNewLifePostUseWxamThreadCount;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigNewLifePostUseWxamThreadCount extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_WxamThreadCount";
    }

    @Override // ur4.g
    public String c() {
        return "\u56fe\u6587\u53d1\u8868\u4e0a\u4f20Wxam\uff0c\u5e76\u53d1\u7ebf\u7a0b\u6570";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupNewLife.class;
    }

    @Override // ur4.d
    public String g() {
        return "String";
    }

    @Override // ur4.d
    public Object h() {
        return "1";
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_newlife_uploadcdn_wxam_thread_count_and";
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("1", "2", "3", "5", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
    }
}

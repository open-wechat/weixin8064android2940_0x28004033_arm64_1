package com.tencent.mm.repairer.config.textstatus.affdb;

import com.tenpay.android.wechat.PayuSecureEncrypt;
import cs4.a;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/textstatus/affdb/RepairerConfigTextStatusTransferMaxTryCount;", "Lcs4/a;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class RepairerConfigTextStatusTransferMaxTryCount extends a {
    @Override // ur4.g
    public String c() {
        return "DB\u8fc1\u79fb\u6700\u591a\u53ef\u89e6\u53d1\u7684\u6b21\u6570";
    }

    @Override // ur4.d
    public Object h() {
        return PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_textstatus_aff_db_transfer_max_try_count";
    }
}

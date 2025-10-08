package com.tencent.mm.repairer.config.matrix;

import com.tencent.mm.repairer.group.RepairerGroupMatrix;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/matrix/RepairerConfigProcLife;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigProcLife extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Matrix_Proc_Recycle_Bg_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u6a21\u62df\u4e3b\u8fdb\u7a0b\u56de\u6536\uff08\u9000\u540e\u53f0\uff09";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMatrix.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "1 min", "5 min", "10 min", "30 min", "60 min", "\u7acb\u5373\u56de\u6536");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "5", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, PayuSecureEncrypt.ENCRYPT_VERSION_HASH, "60", "3357");
    }
}

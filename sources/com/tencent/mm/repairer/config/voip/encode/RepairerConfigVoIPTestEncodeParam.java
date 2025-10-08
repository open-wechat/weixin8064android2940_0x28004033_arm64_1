package com.tencent.mm.repairer.config.voip.encode;

import com.tencent.mm.repairer.group.voip.RepairerGroupVoIPEncode;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/voip/encode/RepairerConfigVoIPTestEncodeParam;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigVoIPTestEncodeParam extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VOIP_TestEncodeParam_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u6307\u5b9aQoS\u53c2\u6570\u914d\u7f6e";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupVoIPEncode.class;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u5173\u95ed", "\u56fa\u5b9a\u914d\u7f6e", "\u751f\u6210\u6570\u7ec4", "\u81ea\u5b9a\u4e49\u7f16\u7801\u5e8f\u5217");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2", "3");
    }
}

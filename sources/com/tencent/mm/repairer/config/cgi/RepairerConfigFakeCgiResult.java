package com.tencent.mm.repairer.config.cgi;

import com.tencent.mm.repairer.group.RepairerGroupCgi;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/cgi/RepairerConfigFakeCgiResult;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerConfigFakeCgiResult extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FakeCgiResult";
    }

    @Override // ur4.g
    public String c() {
        return "\u6784\u9020Cgi\u7684\u7ed3\u679c(Json)";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupCgi.class;
    }

    @Override // ur4.d
    public Object h() {
        return "";
    }
}

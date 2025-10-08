package com.tencent.mm.repairer.config.openim;

import com.tencent.mm.repairer.group.RepairerGroupOpenIM;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/openim/RepairerConfigOpenIMSearchStrategy;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RepairerConfigOpenIMSearchStrategy extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_OpenIMSearchStrategy";
    }

    @Override // ur4.g
    public String c() {
        return "OpenIMSearch\u56de\u5305";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupOpenIM.class;
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return c0.i("\u9ed8\u8ba4", "\u62e6\u622a", "\u534a\u5c4f\u98ce\u9669\u63d0\u793a");
    }

    @Override // ur4.h, ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}

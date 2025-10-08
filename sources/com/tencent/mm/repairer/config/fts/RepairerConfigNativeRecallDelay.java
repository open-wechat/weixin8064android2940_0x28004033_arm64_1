package com.tencent.mm.repairer.config.fts;

import com.tencent.mm.repairer.group.RepairerGroupFTSSugg;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/fts/RepairerConfigNativeRecallDelay;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class RepairerConfigNativeRecallDelay extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FTS_NativeRecallDelay_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u6559\u80b2\u9875\u641c\u7d22\u7f51\u641c\u5ef6\u8fdf";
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
        return c0.i("0", "0.1s", "0.2s", "0.3s", "0.4s", "0.5ms", "2s");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "100", "200", "300", "400", "500", "2000");
    }
}

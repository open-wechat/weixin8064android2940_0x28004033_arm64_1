package com.tencent.mm.repairer.config.fts;

import com.tencent.mm.repairer.group.RepairerGroupFTSSugg;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/fts/RepairerConfigNativeRecallCheck;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigNativeRecallCheck extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_FTS_NativeRecallCheck_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u6559\u80b2\u9875\u641c\u7d22\u7f51\u641csug\u5f3a\u63d2";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupFTSSugg.class;
    }

    @Override // ur4.d
    public Object h() {
        return 2;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_fts_native_recall_check";
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u65e0\u5f3a\u63d2", "\u5f3a\u63d2\u6709\u66f4\u591a", "\u5f3a\u63d2\u65e0\u66f4\u591a");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}

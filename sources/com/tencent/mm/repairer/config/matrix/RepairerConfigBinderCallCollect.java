package com.tencent.mm.repairer.config.matrix;

import com.tencent.mm.repairer.group.RepairerGroupMatrix;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/matrix/RepairerConfigBinderCallCollect;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigBinderCallCollect extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_Matrix_Binder_Calls_Collect_Int";
    }

    @Override // ur4.g
    public String c() {
        return "Matrix BinderCallsStats\uff08\u91cd\u542f\u751f\u6548\uff09";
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
        return c0.i("\u5173\u95ed", "\u542f\u7528 Binder Hook \u6a21\u5f0f", "\u542f\u7528 SystemService Hook \u6a21\u5f0f");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}

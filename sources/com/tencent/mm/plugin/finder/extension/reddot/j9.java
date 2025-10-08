package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class j9 extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(boolean z16, kr2 kr2Var, ra raVar, String finderUserName) {
        super(z16, kr2Var, raVar, finderUserName);
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
    }

    public String toString() {
        lk2 lk2Var;
        StringBuilder sb6 = new StringBuilder("tipId=");
        ra raVar = this.f99559c;
        sb6.append(raVar != null ? raVar.field_tipsId : null);
        sb6.append(" type=");
        sb6.append((raVar == null || (lk2Var = raVar.field_ctrInfo) == null) ? null : Integer.valueOf(lk2Var.f404135e));
        sb6.append(" isShow=");
        sb6.append(this.f99557a);
        sb6.append(" path=");
        kr2 kr2Var = this.f99558b;
        sb6.append(kr2Var != null ? kr2Var.f403377i : null);
        sb6.append(" showType=");
        sb6.append(kr2Var != null ? Integer.valueOf(kr2Var.f403372d) : null);
        sb6.append(" title=");
        sb6.append(kr2Var != null ? kr2Var.f403374f : null);
        sb6.append(" path:");
        sb6.append(this.f99561e);
        sb6.append(" count:");
        sb6.append(kr2Var != null ? Integer.valueOf(kr2Var.f403373e) : null);
        return sb6.toString();
    }
}

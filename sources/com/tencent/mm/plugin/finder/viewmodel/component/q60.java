package com.tencent.mm.plugin.finder.viewmodel.component;

import wq4.fp2;
import wq4.v41;

/* loaded from: classes2.dex */
public final class q60 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r60 f127483a;

    public q60(r60 r60Var) {
        this.f127483a = r60Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        r60 r60Var = this.f127483a;
        if (i16 == 0 && fVar.f66521b == 0) {
            v41 v41Var = (v41) fVar.f66523d;
            r60Var.f127627d = v41Var.getLong(4);
            r60Var.f127625b = v41Var.getByteString(1);
            fp2 fp2Var = (fp2) v41Var.getCustom(3);
            if (fp2Var != null) {
                r60Var.g(fp2Var);
                r60Var.f127628e = fp2Var.getInteger(0);
            }
        }
        r60Var.f127626c = false;
        return oh5.f0.f319900a;
    }
}

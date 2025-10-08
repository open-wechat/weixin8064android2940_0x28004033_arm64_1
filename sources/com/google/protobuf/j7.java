package com.google.protobuf;

import java.util.List;

/* loaded from: classes14.dex */
public final class j7 extends k7 {
    public j7(h7 h7Var) {
        super(null);
    }

    @Override // com.google.protobuf.k7
    public void a(Object obj, long j16) {
        ((h) ((v6) ib.o(obj, j16))).f26761d = false;
    }

    @Override // com.google.protobuf.k7
    public void b(Object obj, Object obj2, long j16) {
        v6 v6VarC = (v6) ib.o(obj, j16);
        v6 v6Var = (v6) ib.o(obj2, j16);
        int size = v6VarC.size();
        int size2 = v6Var.size();
        if (size > 0 && size2 > 0) {
            if (!((h) v6VarC).f26761d) {
                v6VarC = v6VarC.C(size2 + size);
            }
            v6VarC.addAll(v6Var);
        }
        if (size > 0) {
            v6Var = v6VarC;
        }
        ib.w(obj, j16, v6Var);
    }

    @Override // com.google.protobuf.k7
    public List c(Object obj, long j16) {
        v6 v6Var = (v6) ib.o(obj, j16);
        if (((h) v6Var).f26761d) {
            return v6Var;
        }
        int size = v6Var.size();
        v6 v6VarC = v6Var.C(size == 0 ? 10 : size * 2);
        ib.w(obj, j16, v6VarC);
        return v6VarC;
    }
}

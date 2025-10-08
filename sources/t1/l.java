package t1;

/* loaded from: classes12.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public final Object a(di5.l lVar, di5.l lVar2, di5.a block) {
        m d1Var;
        kotlin.jvm.internal.o.g(block, "block");
        if (lVar == null && lVar2 == null) {
            return block.invoke();
        }
        m mVar = (m) z.f360213a.a();
        if (mVar == null || (mVar instanceof e)) {
            d1Var = new d1(mVar instanceof e ? (e) mVar : null, lVar, lVar2, true);
        } else {
            if (lVar == null) {
                return block.invoke();
            }
            d1Var = mVar.r(lVar);
        }
        try {
            m mVarI = d1Var.i();
            try {
                return block.invoke();
            } finally {
                d1Var.o(mVarI);
            }
        } finally {
            d1Var.c();
        }
    }
}

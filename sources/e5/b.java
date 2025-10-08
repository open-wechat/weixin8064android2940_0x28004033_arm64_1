package e5;

/* loaded from: classes11.dex */
public abstract class b extends w {
    public abstract void d(i5.i iVar, Object obj);

    public final void e(Object obj) {
        i5.i iVarA = a();
        try {
            d(iVarA, obj);
            ((j5.i) iVarA).f276869e.executeInsert();
        } finally {
            c(iVarA);
        }
    }
}

package pb3;

/* loaded from: classes4.dex */
public abstract class a implements d, Cloneable {
    public Object clone() {
        return super.clone();
    }

    public boolean equals(Object obj) {
        d dVar = obj instanceof d ? (d) obj : null;
        return dVar != null && getItemId() == dVar.getItemId();
    }

    @Override // c75.c
    public final long getItemId() {
        return v().hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    @Override // pb3.d
    /* renamed from: j */
    public d F0() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type T of com.tencent.mm.plugin.mvvmlist.BaseMvvmListItem");
        return (d) objClone;
    }

    @Override // pb3.d
    public boolean q0(Object obj) {
        d other = (d) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return getItemId() == other.getItemId();
    }
}

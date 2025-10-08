package tb;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes11.dex */
public class o extends m implements List {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r f362934i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, Object obj, List list, m mVar) {
        super(rVar, obj, list, mVar);
        this.f362934i = rVar;
    }

    @Override // java.util.List
    public void add(int i16, Object obj) {
        e();
        boolean zIsEmpty = this.f362929e.isEmpty();
        ((List) this.f362929e).add(i16, obj);
        this.f362934i.f362938h++;
        if (zIsEmpty) {
            d();
        }
    }

    @Override // java.util.List
    public boolean addAll(int i16, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f362929e).addAll(i16, collection);
        if (zAddAll) {
            this.f362934i.f362938h += this.f362929e.size() - size;
            if (size == 0) {
                d();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public Object get(int i16) {
        e();
        return ((List) this.f362929e).get(i16);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        e();
        return ((List) this.f362929e).indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        e();
        return ((List) this.f362929e).lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        e();
        return new n(this);
    }

    @Override // java.util.List
    public Object remove(int i16) {
        e();
        Object objRemove = ((List) this.f362929e).remove(i16);
        r rVar = this.f362934i;
        rVar.f362938h--;
        g();
        return objRemove;
    }

    @Override // java.util.List
    public Object set(int i16, Object obj) {
        e();
        return ((List) this.f362929e).set(i16, obj);
    }

    @Override // java.util.List
    public List subList(int i16, int i17) {
        e();
        List listSubList = ((List) this.f362929e).subList(i16, i17);
        m mVar = this.f362930f;
        if (mVar == null) {
            mVar = this;
        }
        r rVar = this.f362934i;
        rVar.getClass();
        boolean z16 = listSubList instanceof RandomAccess;
        Object obj = this.f362928d;
        return z16 ? new i(rVar, obj, listSubList, mVar) : new o(rVar, obj, listSubList, mVar);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i16) {
        e();
        return new n(this, i16);
    }
}

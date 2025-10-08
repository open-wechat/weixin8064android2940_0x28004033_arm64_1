package tb;

import java.util.Comparator;
import java.util.SortedSet;

/* loaded from: classes11.dex */
public final class q extends m implements SortedSet {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r f362936i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, Object obj, SortedSet sortedSet, m mVar) {
        super(rVar, obj, sortedSet, mVar);
        this.f362936i = rVar;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f362929e).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        e();
        return ((SortedSet) this.f362929e).first();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        e();
        SortedSet sortedSetHeadSet = ((SortedSet) this.f362929e).headSet(obj);
        m mVar = this.f362930f;
        if (mVar == null) {
            mVar = this;
        }
        return new q(this.f362936i, this.f362928d, sortedSetHeadSet, mVar);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        e();
        return ((SortedSet) this.f362929e).last();
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        e();
        SortedSet sortedSetSubSet = ((SortedSet) this.f362929e).subSet(obj, obj2);
        m mVar = this.f362930f;
        if (mVar == null) {
            mVar = this;
        }
        return new q(this.f362936i, this.f362928d, sortedSetSubSet, mVar);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        e();
        SortedSet sortedSetTailSet = ((SortedSet) this.f362929e).tailSet(obj);
        m mVar = this.f362930f;
        if (mVar == null) {
            mVar = this;
        }
        return new q(this.f362936i, this.f362928d, sortedSetTailSet, mVar);
    }
}

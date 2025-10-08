package ux1;

/* loaded from: classes10.dex */
public final class d implements ie0.d {

    /* renamed from: a */
    public final /* synthetic */ f f376708a;

    public d(f fVar) {
        this.f376708a = fVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        int iIntValue;
        if (kotlin.jvm.internal.o.b(str, "com/tencent/mm/plugin/finder/feed/FinderProfileUIContract$ProfileViewCallback$FinderProfileAdapter") && kotlin.jvm.internal.o.b(str2, "jumpProfileTimeline") && kotlin.jvm.internal.o.b(str3, "(ILcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V") && objArr != null && objArr.length >= 2) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Integer) {
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                iIntValue = ((Integer) obj2).intValue();
            } else {
                iIntValue = -1;
            }
            this.f376708a.b(objArr[1], iIntValue);
        }
    }
}

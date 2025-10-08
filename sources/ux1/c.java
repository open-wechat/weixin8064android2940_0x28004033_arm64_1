package ux1;

/* loaded from: classes10.dex */
public final class c implements ie0.d {

    /* renamed from: a */
    public final /* synthetic */ f f376702a;

    public c(f fVar) {
        this.f376702a = fVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (str != null && wk5.i0.w(str, "com/tencent/mm/plugin/finder/search/FinderMixSearchPresenter", false) && kotlin.jvm.internal.o.b(str2, "onFeedItemClick") && kotlin.jvm.internal.o.b(str3, "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V") && objArr != null) {
            this.f376702a.b(objArr[0], -1);
        }
    }
}

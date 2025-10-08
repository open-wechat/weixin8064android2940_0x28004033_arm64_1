package tx1;

import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public class b implements ie0.b {

    /* renamed from: a */
    public final /* synthetic */ d f367899a;

    public b(d dVar) {
        this.f367899a = dVar;
    }

    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
        WeakReference weakReference;
        c75.n0 n0Var;
        c75.n0 n0Var2;
        if (str.equals("androidx/recyclerview/widget/RecyclerView") || str.startsWith("com/tencent/mm/plugin/finder/feed/ui/FinderTimelineUI")) {
            d dVar = this.f367899a;
            if (dVar.f367911d == null) {
                return;
            }
            if (str4.equals("smoothScrollToPosition") && "(I)V".equals(str5)) {
                WeakReference weakReference2 = dVar.f367910c;
                if (weakReference2 == null || (n0Var2 = (c75.n0) weakReference2.get()) == null) {
                    return;
                }
                dVar.f367912e.f367901d = true;
                n0Var2.Y().post(dVar.f367912e);
                return;
            }
            if (!str4.equals("scrollToPosition") || !"(I)V".equals(str5) || (weakReference = dVar.f367910c) == null || (n0Var = (c75.n0) weakReference.get()) == null) {
                return;
            }
            dVar.f367912e.f367901d = true;
            n0Var.Y().post(dVar.f367912e);
        }
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
    }
}

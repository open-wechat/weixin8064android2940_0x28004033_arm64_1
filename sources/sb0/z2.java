package sb0;

/* loaded from: classes9.dex */
public class z2 implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ at4.a f354413d;

    public z2(a3 a3Var, at4.a aVar) {
        this.f354413d = aVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        try {
            this.f354413d.onChanged((ub0.x) obj);
        } catch (ClassCastException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("WebSearchService", "Can't cast WebSearchState to target: \n" + e16.toString(), null);
        }
    }
}

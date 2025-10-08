package xy0;

/* loaded from: classes14.dex */
public class h implements ry0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f428322a;

    public h(i iVar) {
        this.f428322a = iVar;
    }

    @Override // ry0.b
    public void onItemSelected(int i16) {
        i iVar = this.f428322a;
        wy0.c cVar = iVar.f428326d;
        if (cVar != null) {
            cVar.a(iVar.f428324b.getCurrentItem());
        }
    }
}

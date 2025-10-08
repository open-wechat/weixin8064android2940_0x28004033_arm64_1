package mn0;

/* loaded from: classes10.dex */
public class e implements rj.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f305939a;

    public e(h hVar) {
        this.f305939a = hVar;
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        nn0.a aVar = (nn0.a) obj2;
        nn0.a aVar2 = (nn0.a) obj3;
        if (aVar != null && aVar2 != null && aVar.equals(aVar2)) {
            on0.a aVar3 = on0.a.f321069c;
            return;
        }
        if (aVar2 != null && aVar != null && aVar2.f312812a.equals(aVar.f312812a)) {
            on0.a aVar4 = on0.a.f321069c;
            return;
        }
        on0.a aVar5 = on0.a.f321069c;
        String str = aVar.f312812a;
        if (str != null) {
            this.f305939a.f321074b.remove(str);
        }
    }
}

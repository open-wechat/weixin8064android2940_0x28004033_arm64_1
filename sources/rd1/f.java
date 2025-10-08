package rd1;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class f implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f344401d;

    public f(b bVar) {
        this.f344401d = new WeakReference(bVar);
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        b bVar = (b) this.f344401d.get();
        if (bVar == null) {
            return;
        }
        bVar.h(bool.booleanValue(), bVar.getMainTitle());
    }
}

package dr4;

import hr4.u;

/* loaded from: classes11.dex */
public class n implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f4.a f215687a;

    public n(f4.a aVar) {
        this.f215687a = aVar;
    }

    @Override // f4.a
    public void accept(Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() > 20) {
            u.d("MicroMsg.recovery.operator", "Failed to get patch: %s", num);
        } else {
            this.f215687a.accept(num);
        }
    }
}

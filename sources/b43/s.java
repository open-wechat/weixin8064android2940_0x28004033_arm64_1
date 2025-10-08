package b43;

import java.util.Iterator;

/* loaded from: classes6.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f11906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(z zVar) {
        super(0);
        this.f11906d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f11906d;
        if (zVar.f11935k && zVar.f11934j) {
            Iterator it = zVar.f11932h.iterator();
            while (it.hasNext()) {
                z.c(zVar, (String) it.next());
            }
        }
        return oh5.f0.f319900a;
    }
}

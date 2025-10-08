package kb1;

import java.util.HashMap;
import oh5.f0;

/* loaded from: classes8.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f288036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar) {
        super(0);
        this.f288036d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = e.f288051h;
        e eVar = this.f288036d;
        map.remove(eVar.f288052g);
        eVar.f85158e.clear();
        return f0.f319900a;
    }
}

package ni5;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f311685d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var) {
        super(0);
        this.f311685d = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        List parameters = this.f311685d.getParameters();
        if (parameters.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = parameters.iterator();
            while (it.hasNext()) {
                if (o4.h(((u2) ((ki5.o) it.next())).i())) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}

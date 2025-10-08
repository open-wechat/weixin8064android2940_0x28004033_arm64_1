package wm4;

import com.tencent.mm.xeffect.IWeJsonMessageCallback;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public final class z0 implements IWeJsonMessageCallback {

    /* renamed from: a, reason: collision with root package name */
    public final Set f393978a = new LinkedHashSet();

    @Override // com.tencent.mm.xeffect.IWeJsonMessageCallback
    public int a(int i16, String message, qa5.g type) {
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(type, "type");
        Iterator it = this.f393978a.iterator();
        while (it.hasNext()) {
            ((IWeJsonMessageCallback) it.next()).a(i16, message, type);
        }
        return 0;
    }
}

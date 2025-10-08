package pl2;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f328139d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str) {
        super(0);
        this.f328139d = str;
    }

    @Override // di5.a
    public Object invoke() {
        if (!j.f328152n) {
            CopyOnWriteArrayList copyOnWriteArrayList = j.f328150i;
            String name = this.f328139d;
            o.f(name, "$name");
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((a) it.next()).b(name);
            }
        }
        return f0.f319900a;
    }
}

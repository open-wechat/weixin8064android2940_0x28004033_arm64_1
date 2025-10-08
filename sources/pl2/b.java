package pl2;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f328138d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str) {
        super(0);
        this.f328138d = str;
    }

    @Override // di5.a
    public Object invoke() {
        if (j.f328152n) {
            CopyOnWriteArrayList copyOnWriteArrayList = j.f328150i;
            String name = this.f328138d;
            o.f(name, "$name");
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(name);
            }
        }
        return f0.f319900a;
    }
}

package io2;

import java.util.Iterator;
import wq4.k04;

/* loaded from: classes2.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d f271710d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(1);
        this.f271710d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.l selectName = (oh5.l) obj;
        kotlin.jvm.internal.o.g(selectName, "selectName");
        Iterator it = this.f271710d.f271713b.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (kotlin.jvm.internal.o.b(selectName.f319907d, ((k04) it.next()).getString(2))) {
                break;
            }
            i16++;
        }
        return Boolean.valueOf(i16 == -1);
    }
}

package jp2;

import gf5.k4;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final s f281761d = new s();

    public s() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : it) {
            if (!(((k4) obj2).f241518f == 16)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}

package i65;

import java.util.HashMap;

/* loaded from: classes5.dex */
public final class j7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j7 f267493d = new j7();

    public j7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.f6 storage = (com.tencent.mm.vfs.f6) obj;
        kotlin.jvm.internal.o.g(storage, "$this$storage");
        oh5.l lVar = new oh5.l[]{new oh5.l("noStrip", "")}[0];
        Object obj2 = lVar.f319908e;
        boolean z16 = obj2 instanceof String;
        HashMap map = storage.f199621k;
        Object obj3 = lVar.f319907d;
        if (z16 || !(obj2 instanceof Object[])) {
            map.put(obj3, obj2.toString());
        } else {
            map.put(obj3, obj2);
        }
        storage.f199620j = i7.f267483d;
        return oh5.f0.f319900a;
    }
}

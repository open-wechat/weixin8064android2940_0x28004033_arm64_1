package i65;

import com.tencent.wcdb.core.Database;

/* loaded from: classes5.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final l1 f267507d = new l1();

    public l1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.f6 storage = (com.tencent.mm.vfs.f6) obj;
        kotlin.jvm.internal.o.g(storage, "$this$storage");
        storage.c(Database.DictDefaultMatchValue);
        storage.f199612b = "appbrand/jscache";
        return oh5.f0.f319900a;
    }
}

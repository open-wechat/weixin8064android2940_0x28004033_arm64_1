package i65;

import com.tencent.wcdb.core.Database;

/* loaded from: classes5.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h1 f267467d = new h1();

    public h1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.f6 storage = (com.tencent.mm.vfs.f6) obj;
        kotlin.jvm.internal.o.g(storage, "$this$storage");
        storage.c(Database.DictDefaultMatchValue);
        storage.f199612b = "chromium_cronet_cache";
        storage.f199615e = Boolean.TRUE;
        return oh5.f0.f319900a;
    }
}

package i65;

import com.tencent.wcdb.core.Database;

/* loaded from: classes5.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h2 f267468d = new h2();

    public h2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.f6 storage = (com.tencent.mm.vfs.f6) obj;
        kotlin.jvm.internal.o.g(storage, "$this$storage");
        storage.f199612b = "wxanewfiles";
        storage.f199615e = Boolean.FALSE;
        storage.c(Database.DictDefaultMatchValue);
        return oh5.f0.f319900a;
    }
}

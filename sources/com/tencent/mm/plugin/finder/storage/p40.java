package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes7.dex */
public final class p40 extends com.tencent.mm.storage.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p40(s53.e0 storage) {
        super(storage);
        kotlin.jvm.internal.o.g(storage, "storage");
        g(d(), "findermessage006");
        a(new s53.c0(512, "findermessage006", s53.c0.a(4000001L, 4500000L, 108000001L, 208000000L, -1L, -1L)));
    }

    @Override // com.tencent.mm.storage.f
    public String f(String str) {
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        nh5.a.g(null, z16);
        if (com.tencent.mm.storage.d3.O3(str)) {
            return "findermessage006";
        }
        return null;
    }
}

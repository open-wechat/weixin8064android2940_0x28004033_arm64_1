package com.tencent.mm.vfs;

/* loaded from: classes.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final j2 f199697d = new j2();

    public j2() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 fe6 = (x1) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(fe6, "fe");
        return Integer.valueOf((fe6.f199922f ? 1073741824 : kotlin.jvm.internal.o.b(fe6.f199918b, "account.bin") ? 65536 : 4096) | (iIntValue & (-4097)));
    }
}

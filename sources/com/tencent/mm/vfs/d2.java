package com.tencent.mm.vfs;

/* loaded from: classes.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final d2 f199579d = new d2();

    public d2() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 fe6 = (x1) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(fe6, "fe");
        return Integer.valueOf((fe6.f199922f ? 1073741824 : 65536) | (iIntValue & (-4097)));
    }
}

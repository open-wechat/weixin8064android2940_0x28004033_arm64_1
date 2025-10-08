package com.tencent.mm.vfs;

/* loaded from: classes.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final h2 f199657d = new h2();

    public h2() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean z16;
        x1 fe6 = (x1) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(fe6, "fe");
        String[] strArr = {"#mmkv_ringtone_manager", "#mmkv_ringtone_params", "mmkv_ringtone_info", "mmkv_exclusive_manager"};
        int i16 = 0;
        while (true) {
            if (i16 >= 4) {
                z16 = false;
                break;
            }
            String str = strArr[i16];
            String name = fe6.f199918b;
            kotlin.jvm.internal.o.f(name, "name");
            if (wk5.n0.y(name, str, false)) {
                z16 = true;
                break;
            }
            i16++;
        }
        return Integer.valueOf(z16 ? 0 : iIntValue | 65536);
    }
}

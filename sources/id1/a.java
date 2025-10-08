package id1;

import bv4.n0;
import iw1.c0;
import iw1.e0;

/* loaded from: classes4.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final a f269297d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        try {
            lf0.e eVar = new lf0.e(((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_android_appbrand_wasm_precompile_black_list, "[]", true));
            int length = eVar.length();
            int[] iArr = new int[length];
            for (int i16 = 0; i16 < length; i16++) {
                iArr[i16] = eVar.getInt(i16);
            }
            return iArr;
        } catch (lf0.f unused) {
            return new int[0];
        }
    }
}

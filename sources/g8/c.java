package g8;

import java.lang.reflect.Constructor;
import m8.c0;
import m8.v;

/* loaded from: classes15.dex */
public final class c implements h {

    /* renamed from: a, reason: collision with root package name */
    public static final Constructor f236657a;

    static {
        Constructor constructor;
        try {
            constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(e.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            constructor = null;
        }
        f236657a = constructor;
    }

    @Override // g8.h
    public synchronized e[] a() {
        e[] eVarArr;
        Constructor constructor = f236657a;
        eVarArr = new e[constructor == null ? 11 : 12];
        eVarArr[0] = new i8.i(0);
        eVarArr[1] = new k8.l(0, null);
        eVarArr[2] = new k8.o(0);
        eVarArr[3] = new j8.c(0);
        eVarArr[4] = new m8.c();
        eVarArr[5] = new m8.a();
        eVarArr[6] = new c0(1, 0);
        eVarArr[7] = new h8.b();
        eVarArr[8] = new l8.f();
        eVarArr[9] = new v();
        eVarArr[10] = new n8.a();
        if (constructor != null) {
            try {
                eVarArr[11] = (e) constructor.newInstance(new Object[0]);
            } catch (Exception e16) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e16);
            }
        }
        return eVarArr;
    }
}

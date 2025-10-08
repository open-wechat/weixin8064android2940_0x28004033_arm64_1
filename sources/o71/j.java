package o71;

import java.lang.reflect.Constructor;

/* loaded from: classes15.dex */
public final class j implements g8.h {

    /* renamed from: a, reason: collision with root package name */
    public static final Constructor f317029a;

    static {
        Constructor constructor;
        try {
            constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(g8.e.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            constructor = null;
        }
        f317029a = constructor;
    }

    @Override // g8.h
    public synchronized g8.e[] a() {
        g8.e[] eVarArr;
        Constructor constructor = f317029a;
        eVarArr = new g8.e[constructor == null ? 11 : 12];
        eVarArr[0] = new k8.o(0);
        eVarArr[1] = new m8.c0(1, 0);
        eVarArr[2] = new k8.l(0, null);
        eVarArr[3] = new j8.c(0);
        eVarArr[4] = new i8.i(0);
        eVarArr[5] = new m8.c();
        eVarArr[6] = new m8.a();
        eVarArr[7] = new h8.b();
        eVarArr[8] = new l8.f();
        eVarArr[9] = new m8.v();
        eVarArr[10] = new n8.a();
        if (constructor != null) {
            try {
                eVarArr[11] = (g8.e) constructor.newInstance(new Object[0]);
            } catch (Exception e16) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e16);
            }
        }
        return eVarArr;
    }
}

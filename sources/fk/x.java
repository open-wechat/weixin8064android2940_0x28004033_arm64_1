package fk;

import com.eclipsesource.mmv8.V8;

/* loaded from: classes8.dex */
public abstract class x {

    /* renamed from: a */
    public static boolean f230164a;

    static {
        V8.setLoadLibraryDelegate(new w());
        f230164a = false;
    }

    public static void a() {
        synchronized (x.class) {
            if (f230164a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSRuntimeCreator", "loadJSRuntimeSo already", null);
                return;
            }
            try {
                r3.c(6, o3.f230060a, -1, null, -1, -1, -1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JSRuntimeCreator", e16, "", new Object[0]);
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSRuntimeCreator", "loadJSRuntimeSo done", null);
            synchronized (x.class) {
                f230164a = true;
            }
        }
    }

    public static String b() {
        return V8.isLoaded() ? V8.getV8Version() : "";
    }
}

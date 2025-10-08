package du1;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.e4;
import rg0.j1;

/* loaded from: classes10.dex */
public class e extends e4 {

    /* renamed from: g, reason: collision with root package name */
    public static int f216061g;

    /* renamed from: h, reason: collision with root package name */
    public static e f216062h;

    /* renamed from: i, reason: collision with root package name */
    public static w f216063i;

    /* renamed from: j, reason: collision with root package name */
    public static final u0 f216064j = new c();

    public e(boolean z16) {
        super(new d(), z16);
    }

    public static final e f() {
        e eVar = f216062h;
        if (eVar == null) {
            synchronized (e.class) {
                if (f216062h == null) {
                    f216062h = new e(true);
                }
            }
        } else {
            eVar.d();
        }
        return f216062h;
    }

    public static void g() {
        if (f216063i != null) {
            j1.n().f345592b.d(f216063i);
        }
        j1.n().f345592b.s(413, f216064j);
    }

    public void h() {
        f216061g = 0;
        f216063i = new w("com.tencent.xin.emoticon.tusiji", 1);
        j1.n().f345592b.g(f216063i);
        j1.n().f345592b.a(413, f216064j);
    }
}

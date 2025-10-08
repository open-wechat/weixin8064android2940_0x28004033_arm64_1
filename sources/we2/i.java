package we2;

import android.graphics.Bitmap;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import java.util.HashSet;
import kotlin.coroutines.Continuation;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import pp2.f5;

/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f391342a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f391343b = oh5.h.a(f.f391308d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f391344c = oh5.h.a(e.f391299d);

    static {
        m2.j("FinderBitmapManager", "initMemoryTrim", null);
        rh.i.f345935c.c(new b());
    }

    public static final Size a(i iVar, Bitmap bitmap) {
        iVar.getClass();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 240 && height > 240) {
            if (width > height) {
                int i16 = (int) (width / (height / 240));
                width = i16 - (i16 % 8);
                height = 240;
            } else {
                int i17 = (int) (height / (width / 240));
                height = i17 - (i17 % 8);
                width = 240;
            }
        }
        if (width <= 0 || height <= 0) {
            width = bitmap.getWidth();
            height = bitmap.getHeight();
        }
        return new Size(width, height);
    }

    public static final HashSet b(i iVar) {
        iVar.getClass();
        return (HashSet) ((oh5.n) f391344c).getValue();
    }

    public static final void c(i iVar, String str) {
        iVar.getClass();
        try {
            if (iVar.g().size() > 0) {
                iVar.g().c(-1);
            }
        } catch (Exception e16) {
            j42.c.a(e16, "FinderBitmapManager-" + str);
        }
    }

    public static Object d(i iVar, String str, Bitmap bitmap, Size size, int i16, float f16, Continuation continuation, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            i16 = 0;
        }
        if ((i17 & 16) != 0) {
            f16 = 20.0f;
        }
        iVar.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        if (bitmap == null) {
            nVar.a(null);
        } else {
            try {
                o65.d dVar = new o65.d();
                dVar.b(bitmap);
                int width = size.getWidth();
                int height = size.getHeight();
                dVar.f316905b = width;
                dVar.f316906c = height;
                ra5.b bVarB = dVar.f316908e.f316957b.b();
                bVarB.d(f16);
                bVarB.e(5.0f);
                dVar.a(new c(i16, nVar));
            } catch (Exception e16) {
                m2.e(str, "genBlurBitmap failed: " + e16.getMessage(), null);
                nVar.a(null);
            }
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final Object e(oe2.a aVar, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        gj0.c cVarA = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(aVar);
        d dVar = new d(nVar);
        cVarA.getClass();
        cVarA.f247285d = dVar;
        cVarA.f();
        Object objI = rVar.i();
        uh5.a aVar2 = uh5.a.f373049d;
        return objI;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.o f(wq4.q04 r15) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: we2.i.f(wq4.q04):oh5.o");
    }

    public final u2 g() {
        return (u2) ((oh5.n) f391343b).getValue();
    }
}

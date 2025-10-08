package d70;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import oh5.f0;
import oh5.n;
import ph5.n0;
import wk5.i0;

/* loaded from: classes11.dex */
public final class d implements ie0.b {

    /* renamed from: a */
    public final ThreadLocal f208486a = new ThreadLocal();

    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
        f0 f0Var;
        ThreadLocal threadLocal = this.f208486a;
        Object[] objArr = (Object[]) threadLocal.get();
        threadLocal.remove();
        if (obj2 == null || !(obj2 instanceof Bitmap)) {
            return;
        }
        Bitmap bitmap = (Bitmap) obj2;
        int byteCount = bitmap.getByteCount();
        g gVar = g.f208489a;
        boolean z16 = byteCount >= ((Number) ((n) g.f208491c).getValue()).intValue();
        if (objArr == null) {
            if (!i0.o(str4, "getPrimaryImage", false, 2, null) || !i0.o(str5, "()Landroid/graphics/Bitmap;", false, 2, null)) {
                m2.n("MicroMsg.HellBitmapTracer", new Throwable(), "args should NOT be null", new Object[0]);
                return;
            }
            g.a(gVar, bitmap, byteCount, str + " -> " + str4, z16 ? new Throwable("MediaMetadataRetriever") : null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : objArr) {
            if (obj3 instanceof BitmapFactory.Options) {
                arrayList.add(obj3);
            }
        }
        BitmapFactory.Options options = (BitmapFactory.Options) n0.X(arrayList);
        if (options != null) {
            if (!options.inJustDecodeBounds) {
                g.a(g.f208489a, bitmap, byteCount, str + " -> " + str4, z16 ? new Throwable(String.valueOf(str4)) : null);
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            g.a(g.f208489a, bitmap, byteCount, str + " -> " + str4, z16 ? new Throwable(String.valueOf(str4)) : null);
        }
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        this.f208486a.set(objArr);
    }
}

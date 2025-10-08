package hk3;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import di5.p;
import gf0.n;
import gk.g0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes10.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f262441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f262442e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar, g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f262441d = nVar;
        this.f262442e = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f262441d, this.f262442e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapQ;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n nVar = this.f262441d;
        nVar.f237962J = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = nVar.H;
        if (x8.K0(str)) {
            m2.e(nVar.H(), "readBitmapFromPath: failed, path null", null);
            int width = nVar.L().getWidth();
            int height = nVar.L().getHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj2 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/items/PictureItem", "readBitmapFromPath", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapQ = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj2, bitmapQ, "com/tencent/mm/items/PictureItem", "readBitmapFromPath", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            o.f(bitmapQ, "createBitmap(...)");
        } else {
            bitmapQ = x.q(str, nVar.L().getHeight(), nVar.L().getWidth(), true, false);
            if (bitmapQ == null) {
                m2.e(nVar.H(), "readBitmapFromPath: failed w:" + nVar.L().getWidth() + ", h:" + nVar.L().getHeight() + ", path:" + str, null);
                bitmapQ = x.k(nVar.L().getWidth(), nVar.L().getHeight(), Bitmap.Config.ARGB_8888, false);
                o.f(bitmapQ, "createBitmap(...)");
            } else {
                m2.j(nVar.H(), "readBitmapFromPath success, " + Thread.currentThread().getName() + ", w:" + nVar.L().getWidth() + ", h:" + nVar.L().getHeight() + ", path:" + str + ' ', null);
            }
        }
        nVar.f237917g = bitmapQ;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        boolean zZ0 = x8.K0(nVar.I) ? false : x.z0(nVar.f237917g, 100, Bitmap.CompressFormat.PNG, nVar.I, false);
        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
        m2.j(nVar.H(), "loadBitmapFromReadFile: [" + nVar.f237917g.hashCode() + "] saveResult=" + zZ0 + ", readBitmapTimeCost=" + jCurrentTimeMillis2 + "ms, saveTimeCost=" + jCurrentTimeMillis4 + "ms, " + nVar.I, null);
        nVar.F = true;
        this.f262442e.q();
        return f0.f319900a;
    }
}

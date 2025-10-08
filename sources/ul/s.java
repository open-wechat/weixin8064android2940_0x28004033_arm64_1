package ul;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;

/* loaded from: classes12.dex */
public class s implements m {

    /* renamed from: d, reason: collision with root package name */
    public Stack f373968d;

    /* renamed from: e, reason: collision with root package name */
    public Stack f373969e;

    /* renamed from: f, reason: collision with root package name */
    public HashMap f373970f;

    /* renamed from: g, reason: collision with root package name */
    public int f373971g;

    /* renamed from: h, reason: collision with root package name */
    public int f373972h;

    /* renamed from: i, reason: collision with root package name */
    public int f373973i;

    @Override // ul.m
    public void F(boolean z16) {
        m2.j("MicroMsg.MosaicCache", "[onSave] size:%s", Integer.valueOf(this.f373968d.size()));
        Stack stack = this.f373969e;
        if (stack != null) {
            stack.clear();
        }
        this.f373969e = (Stack) this.f373968d.clone();
        if (z16) {
            this.f373968d.clear();
        }
    }

    @Override // ul.m
    public void I(boolean z16) {
        m2.j("MicroMsg.MosaicCache", "[onRestore] size:%s", Integer.valueOf(this.f373968d.size()));
        this.f373968d.clear();
        Stack stack = this.f373969e;
        if (stack != null) {
            m2.j("MicroMsg.MosaicCache", "[onRestore] %s", Integer.valueOf(stack.size()));
            this.f373968d.addAll(this.f373969e);
            if (z16) {
                this.f373969e.clear();
            }
        }
    }

    @Override // ul.m
    public int T(boolean z16) {
        if (z16) {
            Stack stack = this.f373968d;
            if (stack != null) {
                return stack.size();
            }
            return 0;
        }
        Stack stack2 = this.f373969e;
        if (stack2 != null) {
            return stack2.size();
        }
        return 0;
    }

    @Override // ul.m
    public void V(Canvas canvas) {
        Iterator it = this.f373968d.iterator();
        while (it.hasNext()) {
            gf0.k kVar = (gf0.k) it.next();
            kVar.a(canvas, true, false, (Bitmap) this.f373970f.get(Long.valueOf(kVar.f237954g)));
        }
    }

    @Override // ul.m
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(gf0.k kVar) {
        Stack stack = this.f373968d;
        if (stack != null) {
            stack.push(kVar);
        }
    }

    public void b(gf0.k kVar) {
        Iterator it = this.f373968d.iterator();
        while (it.hasNext()) {
            if (((gf0.k) it.next()).f237954g == kVar.f237954g) {
                it.remove();
            }
        }
    }

    @Override // ul.m
    public void clear() {
        Stack stack = this.f373968d;
        if (stack != null) {
            stack.clear();
        }
    }

    @Override // ul.m
    public void n(Canvas canvas, boolean z16) {
        if (z16) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            Iterator it = this.f373968d.iterator();
            while (it.hasNext()) {
                gf0.k kVar = (gf0.k) it.next();
                kVar.a(canvas, true, false, (Bitmap) this.f373970f.get(Long.valueOf(kVar.f237954g)));
            }
            return;
        }
        Stack stack = this.f373968d;
        gf0.k kVar2 = (stack == null || stack.size() <= 0) ? null : (gf0.k) this.f373968d.peek();
        if (kVar2 != null) {
            gf0.i iVar = gf0.i.ONE;
            gf0.i iVar2 = kVar2.f237951d;
            if (iVar2 == iVar) {
                kVar2.a(canvas, true, false, (Bitmap) this.f373970f.get(Long.valueOf(kVar2.f237954g)));
                return;
            }
            if (iVar2 == gf0.i.TWO) {
                if (!this.f373970f.containsKey(Long.valueOf(kVar2.f237954g))) {
                    int i16 = this.f373972h;
                    int i17 = this.f373973i;
                    Bitmap.Config config = Bitmap.Config.ARGB_4444;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(config);
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i17));
                    arrayList.add(Integer.valueOf(i16));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/cache/MosaicCache", "onDrawCache", "(Landroid/graphics/Canvas;Z)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/cache/MosaicCache", "onDrawCache", "(Landroid/graphics/Canvas;Z)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    kVar2.a(canvas2, true, true, (Bitmap) this.f373970f.get(Long.valueOf(kVar2.f237954g)));
                    this.f373970f.put(Long.valueOf(kVar2.f237954g), bitmapCreateBitmap);
                    m2.j("MicroMsg.MosaicCache", "draw cache in two mosaic", null);
                }
                if (kVar2.f237956i) {
                    kVar2.a(canvas, true, false, (Bitmap) this.f373970f.get(Long.valueOf(kVar2.f237954g)));
                    kVar2.f237956i = false;
                }
            }
        }
    }

    @Override // ul.m
    public void onCreate() {
        m2.j("MicroMsg.MosaicCache", "[onCreate]", null);
        this.f373968d = new Stack();
        this.f373970f = new HashMap();
    }

    @Override // ul.m
    public void onDestroy() {
        Stack stack = this.f373968d;
        if (stack != null) {
            Iterator it = stack.iterator();
            while (it.hasNext()) {
                ((gf0.k) it.next()).getClass();
            }
            this.f373968d.clear();
        }
        Stack stack2 = this.f373969e;
        if (stack2 != null) {
            Iterator it5 = stack2.iterator();
            while (it5.hasNext()) {
                ((gf0.k) it5.next()).getClass();
            }
            this.f373969e.clear();
        }
        Iterator it6 = this.f373970f.entrySet().iterator();
        while (it6.hasNext()) {
            Bitmap bitmap = (Bitmap) ((Map.Entry) it6.next()).getValue();
            if (bitmap != null && !bitmap.isRecycled()) {
                m2.j("MicroMsg.MosaicCache", "bitmap recycle %s", bitmap.toString());
                bitmap.recycle();
            }
        }
        this.f373970f.clear();
    }

    @Override // ul.m
    public Object pop() {
        if (this.f373968d.size() > 0) {
            return (gf0.k) this.f373968d.pop();
        }
        m2.e("MicroMsg.MosaicCache", "[pop]", null);
        return null;
    }

    @Override // ul.m
    public void z0() {
        this.f373971g++;
    }
}

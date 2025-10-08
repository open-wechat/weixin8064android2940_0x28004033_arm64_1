package xo;

import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes14.dex */
public class c {

    /* renamed from: a */
    public final LinkedList f425662a = new LinkedList();

    /* renamed from: b */
    public final LinkedList f425663b = new LinkedList();

    /* renamed from: c */
    public final int f425664c;

    /* renamed from: d */
    public int f425665d;

    /* renamed from: e */
    public int f425666e;

    /* renamed from: f */
    public int f425667f;

    public c() {
        DisplayMetrics displayMetrics = vo.d.a().getResources().getDisplayMetrics();
        this.f425664c = displayMetrics.widthPixels * displayMetrics.heightPixels * 6;
    }

    public Bitmap a(int i16, int i17) {
        this.f425666e++;
        LinkedList linkedList = this.f425662a;
        Iterator it = linkedList.iterator();
        b bVar = null;
        while (it.hasNext()) {
            b bVar2 = (b) it.next();
            if (bVar2.f425658b >= i16 && bVar2.f425659c >= i17 && (bVar == null || bVar.f425660d >= bVar2.f425660d)) {
                bVar = bVar2;
            }
        }
        if (bVar != null) {
            linkedList.remove(bVar);
            this.f425665d -= bVar.f425661e;
            Bitmap bitmap = bVar.f425657a;
            bVar.a();
            this.f425663b.addLast(bVar);
            return bitmap;
        }
        try {
            this.f425667f++;
            Bitmap.Config config = Bitmap.Config.ARGB_4444;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/danmaku/tool/BitmapCacheManager", "getBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/danmaku/tool/BitmapCacheManager", "getBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError e16) {
            m2.e("BitmapCacheManager", "create bitmap out of memory" + e16, null);
            return null;
        }
    }

    public void b(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f425665d += bitmap.getRowBytes() * bitmap.getHeight();
        LinkedList linkedList = this.f425663b;
        b bVar = (b) linkedList.poll();
        if (bVar == null) {
            bVar = new b(null);
        }
        bVar.f425657a = bitmap;
        bVar.f425658b = bitmap.getWidth();
        bVar.f425659c = bitmap.getHeight();
        bVar.f425660d = bitmap.getHeight() * bitmap.getWidth();
        bVar.f425661e = bitmap.getRowBytes() * bitmap.getHeight();
        LinkedList linkedList2 = this.f425662a;
        linkedList2.addLast(bVar);
        while (this.f425665d > this.f425664c) {
            Iterator it = linkedList2.iterator();
            b bVar2 = null;
            while (it.hasNext()) {
                b bVar3 = (b) it.next();
                if (bVar2 == null || bVar2.f425660d > bVar3.f425660d) {
                    bVar2 = bVar3;
                }
            }
            if (bVar2 != null) {
                linkedList2.remove(bVar2);
                this.f425665d -= bVar2.f425661e;
                bVar2.a();
                linkedList.addLast(bVar2);
            }
        }
    }
}

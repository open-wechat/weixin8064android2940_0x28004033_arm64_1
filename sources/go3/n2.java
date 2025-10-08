package go3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import wq4.tc6;

/* loaded from: classes11.dex */
public class n2 extends com.tencent.mm.pluginsdk.model.x2 {

    /* renamed from: c */
    public final int f254957c;

    /* renamed from: d */
    public Canvas f254958d;

    /* renamed from: e */
    public Bitmap f254959e;

    /* renamed from: f */
    public final Bitmap f254960f;

    /* renamed from: g */
    public Matrix f254961g;

    /* renamed from: h */
    public final float f254962h;

    /* renamed from: i */
    public Matrix f254963i;

    /* renamed from: j */
    public final List f254964j;

    /* renamed from: k */
    public final Set f254965k = new HashSet();

    /* renamed from: l */
    public final Map f254966l = new HashMap();

    /* renamed from: m */
    public final /* synthetic */ p2 f254967m;

    public n2(p2 p2Var, int i16, List list, float f16, Bitmap bitmap) {
        int i17;
        int i18;
        int i19;
        this.f254967m = p2Var;
        this.f254957c = i16;
        this.f254964j = list;
        this.f254962h = f16;
        this.f254960f = bitmap;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tc6 tc6Var = (tc6) it.next();
            int i26 = tc6Var.f410674f;
            boolean z16 = true;
            if (i26 <= 1 || (i17 = tc6Var.f410675g) <= 1 || i26 == Integer.MAX_VALUE || i17 == Integer.MAX_VALUE || (i18 = tc6Var.f410672d) < 0 || (i19 = tc6Var.f410673e) < 0 || i18 == Integer.MAX_VALUE || i19 == Integer.MAX_VALUE) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "invalid translation info (%d,%d) %d %d", Integer.valueOf(tc6Var.f410672d), Integer.valueOf(tc6Var.f410673e), Integer.valueOf(tc6Var.f410674f), Integer.valueOf(tc6Var.f410675g));
                z16 = false;
            }
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "remove invalid translation info", null);
                it.remove();
            }
        }
        for (tc6 tc6Var2 : this.f254964j) {
            int i27 = tc6Var2.f410679n;
            if (i27 > 0) {
                if (!this.f254966l.containsKey(Integer.valueOf(i27))) {
                    this.f254966l.put(Integer.valueOf(tc6Var2.f410679n), new ArrayList());
                }
                ((List) this.f254966l.get(Integer.valueOf(tc6Var2.f410679n))).add(tc6Var2);
            } else {
                this.f254965k.add(tc6Var2);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public Object a(Object[] objArr) {
        p2 p2Var;
        int[] iArr;
        int width;
        int height;
        Bitmap bitmapK;
        float f16 = this.f254962h;
        Bitmap bitmap = this.f254960f;
        try {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            Boolean bool = Boolean.TRUE;
            arrayList.add(bool);
            arrayList.add(config);
            Collections.reverse(arrayList);
            ie0.a.d(bitmap, arrayList.toArray(), "com/tencent/mm/plugin/scanner/util/ScanTranslationRender$RenderTranslationInfoTask", "doInBackground", "([Ljava/lang/Void;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCopy = bitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
            char c16 = 1;
            ie0.a.e(bitmap, bitmapCopy, "com/tencent/mm/plugin/scanner/util/ScanTranslationRender$RenderTranslationInfoTask", "doInBackground", "([Ljava/lang/Void;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            this.f254961g = new Matrix();
            float[] fArr = {0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()};
            double d16 = f16;
            float[] fArr2 = {0.0f, (float) (bitmap.getWidth() * Math.abs(Math.sin(d16))), (float) ((bitmap.getWidth() * Math.abs(Math.cos(d16))) + (bitmap.getHeight() * Math.abs(Math.sin(d16)))), (float) (bitmap.getHeight() * Math.abs(Math.cos(d16)))};
            char c17 = 3;
            int i16 = 2;
            this.f254961g.setPolyToPoly(fArr, 0, fArr2, 0, 2);
            this.f254961g.setRotate(-f16);
            Matrix matrix = new Matrix();
            this.f254963i = matrix;
            matrix.setPolyToPoly(fArr2, 0, fArr, 0, 2);
            this.f254963i.setRotate(f16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "angle %s", Float.valueOf(f16));
            long jCurrentTimeMillis = System.currentTimeMillis();
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            Matrix matrix2 = this.f254961g;
            je0.a aVar = new je0.a();
            aVar.c(bool);
            aVar.c(matrix2);
            aVar.c(Integer.valueOf(height2));
            aVar.c(Integer.valueOf(width2));
            aVar.c(0);
            aVar.c(0);
            aVar.c(bitmapCopy);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/scanner/util/ScanTranslationRender$RenderTranslationInfoTask", "doInBackground", "([Ljava/lang/Void;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            int i17 = 5;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/scanner/util/ScanTranslationRender$RenderTranslationInfoTask", "doInBackground", "([Ljava/lang/Void;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            this.f254959e = bitmapCreateBitmap;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "originalBitmap %d, %d  rotatedBitmap %d %d", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Integer.valueOf(this.f254959e.getWidth()), Integer.valueOf(this.f254959e.getHeight()));
            this.f254958d = new Canvas(this.f254959e);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "create rotated bitmap cost %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Iterator it = this.f254964j.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                p2Var = this.f254967m;
                if (!zHasNext) {
                    break;
                }
                tc6 tc6Var = (tc6) it.next();
                Object[] objArr2 = new Object[i17];
                objArr2[0] = Integer.valueOf(tc6Var.f410672d);
                objArr2[c16] = Integer.valueOf(tc6Var.f410673e);
                objArr2[i16] = Integer.valueOf(tc6Var.f410674f);
                objArr2[c17] = Integer.valueOf(tc6Var.f410675g);
                objArr2[4] = Integer.valueOf(tc6Var.f410677i.length());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "x %s, y %s, width %s, height %s, text.length %s", objArr2);
                Bitmap bitmap2 = this.f254959e;
                p2Var.getClass();
                if (tc6Var.f410672d + tc6Var.f410674f > bitmap2.getWidth()) {
                    tc6Var.f410674f = bitmap2.getWidth() - tc6Var.f410672d;
                }
                if (tc6Var.f410673e + tc6Var.f410675g > bitmap2.getHeight()) {
                    tc6Var.f410675g = bitmap2.getHeight() - tc6Var.f410673e;
                }
                Bitmap bitmap3 = this.f254959e;
                int i18 = tc6Var.f410672d;
                int i19 = tc6Var.f410673e;
                Bitmap bitmapA = p2.a(p2Var, bitmap3, new Rect(i18, i19, tc6Var.f410674f + i18, tc6Var.f410675g + i19));
                Object[] objArr3 = new Object[i16];
                objArr3[0] = Integer.valueOf(bitmapA.getWidth());
                objArr3[1] = Integer.valueOf(bitmapA.getHeight());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "area bitmap %d, %d", objArr3);
                int[] iArrB = p2.b(p2Var, bitmapA);
                int i26 = iArrB[0];
                Canvas canvas = this.f254958d;
                Paint paint = new Paint();
                int i27 = tc6Var.f410672d;
                int i28 = tc6Var.f410673e;
                Iterator it5 = it;
                Rect rect = new Rect(i27, i28, tc6Var.f410674f + i27, tc6Var.f410675g + i28);
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                paint.setColor(i26);
                paint.setAntiAlias(true);
                canvas.drawRect(rect, paint);
                if (((HashSet) this.f254965k).contains(tc6Var)) {
                    p2.d(p2Var, p2.c(p2Var, tc6Var), iArrB[1], tc6Var, this.f254958d);
                }
                it = it5;
                c17 = 3;
                i17 = 5;
                c16 = 1;
                i16 = 2;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "draw all translation bg cost %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            Map map = this.f254966l;
            Iterator it6 = ((HashMap) map).keySet().iterator();
            while (it6.hasNext()) {
                int iIntValue = ((Integer) it6.next()).intValue();
                ArrayList arrayList2 = new ArrayList();
                Iterator it7 = ((List) ((HashMap) map).get(Integer.valueOf(iIntValue))).iterator();
                while (it7.hasNext()) {
                    arrayList2.add(Float.valueOf(p2.c(p2Var, (tc6) it7.next())));
                }
                float fFloatValue = ((Float) Collections.min(arrayList2)).floatValue();
                int i29 = 0;
                for (List list = (List) ((HashMap) map).get(Integer.valueOf(iIntValue)); i29 < list.size(); list = list) {
                    tc6 tc6Var2 = (tc6) list.get(i29);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "x %s, y %s, width %s, height %s", Integer.valueOf(tc6Var2.f410672d), Integer.valueOf(tc6Var2.f410673e), Integer.valueOf(tc6Var2.f410674f), Integer.valueOf(tc6Var2.f410675g));
                    Bitmap bitmap4 = this.f254959e;
                    int i36 = tc6Var2.f410672d;
                    Map map2 = map;
                    int i37 = tc6Var2.f410673e;
                    Bitmap bitmapA2 = p2.a(p2Var, bitmap4, new Rect(i36, i37, tc6Var2.f410674f + i36, tc6Var2.f410675g + i37));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "area bitmap %d, %d", Integer.valueOf(bitmapA2.getWidth()), Integer.valueOf(bitmapA2.getHeight()));
                    p2.d(p2Var, fFloatValue, p2.b(p2Var, bitmapA2)[1], tc6Var2, this.f254958d);
                    i29++;
                    map = map2;
                    it6 = it6;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "draw all translation text cost %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3));
            Bitmap bitmap5 = this.f254959e;
            int width3 = bitmap5.getWidth();
            int height3 = this.f254959e.getHeight();
            Matrix matrix3 = this.f254963i;
            je0.a aVar2 = new je0.a();
            aVar2.c(Boolean.TRUE);
            aVar2.c(matrix3);
            aVar2.c(Integer.valueOf(height3));
            aVar2.c(Integer.valueOf(width3));
            aVar2.c(0);
            aVar2.c(0);
            aVar2.c(bitmap5);
            Object obj2 = new Object();
            ie0.a.d(obj2, aVar2.b(), "com/tencent/mm/plugin/scanner/util/ScanTranslationRender$RenderTranslationInfoTask", "doInBackground", "([Ljava/lang/Void;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) aVar2.a(0), ((Integer) aVar2.a(1)).intValue(), ((Integer) aVar2.a(2)).intValue(), ((Integer) aVar2.a(3)).intValue(), ((Integer) aVar2.a(4)).intValue(), (Matrix) aVar2.a(5), ((Boolean) aVar2.a(6)).booleanValue());
            ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/plugin/scanner/util/ScanTranslationRender$RenderTranslationInfoTask", "doInBackground", "([Ljava/lang/Void;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "resultBitmap width %d, height %d", Integer.valueOf(bitmapCreateBitmap2.getWidth()), Integer.valueOf(bitmapCreateBitmap2.getHeight()));
            iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
            bitmapCreateBitmap2.getPixels(iArr, 0, bitmap.getWidth(), (bitmapCreateBitmap2.getWidth() - bitmap.getWidth()) / 2, (bitmapCreateBitmap2.getHeight() - bitmap.getHeight()) / 2, bitmap.getWidth(), bitmap.getHeight());
            width = bitmap.getWidth();
            height = bitmap.getHeight();
            bitmapK = com.tencent.mm.sdk.platformtools.x.k(width, height, Bitmap.Config.ARGB_8888, false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", e16, "render translation info error", new Object[0]);
        }
        if (bitmapK != null) {
            if (width == bitmapK.getWidth() && height == bitmapK.getHeight()) {
                bitmapK.setPixels(iArr, 0, width, 0, 0, width, height);
            }
            return null;
        }
        com.tencent.mm.sdk.platformtools.x.D0(bitmapK);
        WeakHashMap weakHashMap = com.tencent.mm.sdk.platformtools.t.f182494a;
        return bitmapK;
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public ExecutorService b() {
        return p2.f255018c;
    }

    @Override // com.tencent.mm.pluginsdk.model.x2
    public void c(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "task session %d, curSession %d", Integer.valueOf(this.f254957c), Integer.valueOf(this.f254967m.f255019a));
        if (this.f254957c != this.f254967m.f255019a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender.RenderTranslationInfoTask", "ignore this translation result", null);
        } else if (this.f254967m.f255020b != null) {
            this.f254967m.f255020b.q5(this.f254957c, bitmap);
        }
    }
}

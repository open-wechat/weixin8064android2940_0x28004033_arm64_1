package gf0;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public class k implements Cloneable {

    /* renamed from: o, reason: collision with root package name */
    public static final int f237947o = w55.g.b(12.0f);

    /* renamed from: p, reason: collision with root package name */
    public static final Paint f237948p;

    /* renamed from: q, reason: collision with root package name */
    public static final Paint f237949q;

    /* renamed from: r, reason: collision with root package name */
    public static final Paint f237950r;

    /* renamed from: d, reason: collision with root package name */
    public final i f237951d;

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f237952e;

    /* renamed from: g, reason: collision with root package name */
    public long f237954g;

    /* renamed from: m, reason: collision with root package name */
    public final Path f237957m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f237958n;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f237953f = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public boolean f237955h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f237956i = false;

    static {
        Paint paint = new Paint();
        f237948p = paint;
        Paint paint2 = new Paint();
        f237949q = paint2;
        Paint paint3 = new Paint();
        f237950r = paint3;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16776961);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(is4.a.d(a3.f181960a, R.color.BW_100_Alpha_0_2));
        paint3.setStrokeCap(Paint.Cap.ROUND);
    }

    public k(i iVar, Path path, float f16, Bitmap bitmap) {
        this.f237951d = iVar;
        this.f237952e = bitmap;
        this.f237957m = path;
        f237948p.setStrokeWidth(w55.g.b(24.0f) * f16);
        f237950r.setStrokeWidth(w55.g.b(24.0f) * f16);
        f237949q.setStrokeWidth(w55.g.b(28.0f) * f16);
    }

    public void a(Canvas canvas, boolean z16, boolean z17, Bitmap bitmap) {
        Paint paint = f237948p;
        if (z17) {
            paint.setAlpha(100);
        } else {
            paint.setAlpha(255);
        }
        i iVar = i.ONE;
        i iVar2 = this.f237951d;
        if (iVar2 == iVar) {
            Bitmap bitmap2 = this.f237952e;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                return;
            }
            boolean z18 = this.f237955h;
            Path path = this.f237957m;
            if (z18) {
                canvas.drawPath(path, f237949q);
            }
            canvas.saveLayer(0.0f, 0.0f, bitmap2.getWidth(), bitmap2.getHeight(), null, 31);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.drawPath(path, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
            paint.setXfermode(null);
            if (this.f237955h) {
                canvas.drawPath(path, f237950r);
            }
            canvas.restore();
            return;
        }
        if (iVar2 == i.TWO) {
            LinkedList linkedList = this.f237958n;
            if (linkedList.size() <= 0) {
                return;
            }
            if (this.f237955h) {
                if (bitmap != null) {
                    af0.c.b("MicroMsg.MosaicItem", "use cache bitmap", new Object[0]);
                    canvas.saveLayer(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), null, 31);
                    canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    paint.setXfermode(null);
                    canvas.restore();
                    return;
                }
                paint.setAlpha(100);
            }
            if (!z16) {
                j jVar = (j) linkedList.getLast();
                b(canvas, jVar, c(jVar.f237940a), z16);
            } else {
                Bitmap bitmapC = c(((j) linkedList.get(0)).f237940a);
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    b(canvas, (j) it.next(), bitmapC, z16);
                }
            }
        }
    }

    public void b(Canvas canvas, j jVar, Bitmap bitmap, boolean z16) {
        float f16 = jVar.f237940a;
        int iRandom = (int) (Math.random() * 100.0d);
        float width = jVar.f237945f;
        float height = jVar.f237946g;
        if (width == 0.0f && height == 0.0f && z16) {
            return;
        }
        Paint paint = f237948p;
        paint.setStyle(Paint.Style.FILL);
        paint.setColorFilter(new LightingColorFilter(jVar.f237942c, 1));
        float f17 = jVar.f237944e;
        float f18 = jVar.f237943d;
        if (width == 0.0f && height == 0.0f) {
            float f19 = f237947o * f16;
            if (bitmap != null) {
                height = f17 - ((bitmap.getHeight() * 1.0f) / 2.0f);
                width = f18 - ((bitmap.getWidth() * 1.0f) / 2.0f);
            }
            if (iRandom > 0 && iRandom <= 20) {
                width += f19;
                height += f19;
            } else if (80 < iRandom) {
                width -= f19;
                height -= f19;
            }
            jVar.f237945f = width;
            jVar.f237946g = height;
        }
        canvas.save();
        canvas.rotate(-jVar.f237941b, f18, f17);
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, width, height, paint);
        }
        canvas.restore();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColorFilter(null);
    }

    public Bitmap c(float f16) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Resources resources = a3.f181960a.getResources();
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        ThreadLocal threadLocal = je0.c.f279565a;
        Integer numValueOf = Integer.valueOf(R.drawable.app);
        arrayList.add(numValueOf);
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/items/MosaicItem", "getMosaicBitmap", "(F)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj, BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), (BitmapFactory.Options) arrayList.get(2)), "com/tencent/mm/items/MosaicItem", "getMosaicBitmap", "(F)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        int iRound = Math.round(options.outWidth * f16 * 0.7f);
        int iRound2 = Math.round(options.outHeight * f16 * 0.7f);
        int i16 = options.outHeight;
        int i17 = 1;
        while (options.outWidth / i17 > iRound) {
            i17++;
        }
        while (i16 / i17 > iRound2) {
            i17++;
        }
        options.inSampleSize = i17;
        options.inJustDecodeBounds = false;
        Resources resources2 = a3.f181960a.getResources();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(options);
        arrayList2.add(numValueOf);
        arrayList2.add(resources2);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/items/MosaicItem", "getMosaicBitmap", "(F)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), (BitmapFactory.Options) arrayList2.get(2));
        ie0.a.e(obj2, bitmapDecodeResource, "com/tencent/mm/items/MosaicItem", "getMosaicBitmap", "(F)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }

    public k(i iVar, LinkedList linkedList, float f16) {
        this.f237951d = iVar;
        this.f237958n = linkedList;
        f237948p.setStrokeWidth(w55.g.b(24.0f) * f16);
        f237950r.setStrokeWidth(w55.g.b(24.0f) * f16);
        f237949q.setStrokeWidth(w55.g.b(28.0f) * f16);
    }
}

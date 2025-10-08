package nb4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.vlog.model.n0;
import com.tencent.mm.plugin.vlog.model.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class j extends b {

    /* renamed from: p, reason: collision with root package name */
    public Bitmap f309694p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i16, int i17, int i18, n0 material) {
        super(i16, i17, i18, material, false, 16, null);
        kotlin.jvm.internal.o.g(material, "material");
    }

    @Override // nb4.b
    public void a(boolean z16) {
    }

    @Override // nb4.b
    public void b(long j16, boolean z16) {
        Bitmap bitmap;
        if (!z16 || (bitmap = this.f309694p) == null) {
            return;
        }
        m2.j("MicroMsg.VLogImagePlayer", "VLogImagePlayer playing, uploadBitmapTexture, bitmap:" + bitmap + ", width:" + bitmap.getWidth() + ", height:" + bitmap.getHeight(), null);
        um0.g gVar = um0.i.f374260a;
        GLES20.glBindTexture(3553, this.f309648a);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glBindTexture(3553, 0);
        bitmap.recycle();
        this.f309694p = null;
    }

    @Override // nb4.b
    public void c() {
        this.f309662o = true;
    }

    @Override // nb4.b
    public void d(long j16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        long j17;
        k kVar;
        Bitmap bitmap;
        ExifInterface exifInterface;
        int i16;
        Integer numValueOf;
        Bitmap bitmapCreateBitmap;
        if (this.f309661n) {
            return;
        }
        this.f309661n = true;
        k kVar2 = k.f309695a;
        p0 p0Var = this.f309651d;
        a aVarA = kVar2.a(p0Var.f165638c);
        if (aVarA != null) {
            m2.j("MicroMsg.VLogImagePlayer", "prepare get info from cache", null);
            this.f309653f = aVarA.f309641a;
            this.f309654g = aVarA.f309642b;
            this.f309659l = aVarA.f309643c;
            z16 = true;
        } else {
            z16 = false;
        }
        int i17 = this.f309650c;
        int i18 = this.f309649b;
        if (z16 && this.f309694p != null) {
            m2.j("MicroMsg.VLogImagePlayer", "prepare finish get from cache", null);
            m2.j("MicroMsg.VLogImagePlayer", "prepare drawWidth:" + i18 + ", drawHeight:" + i17 + ", width:" + this.f309653f + ", height:" + this.f309654g, null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        String str = p0Var.f165638c;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/vlog/player/VLogImagePlayer", "readyAt", "(J)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj, BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1)), "com/tencent/mm/plugin/vlog/player/VLogImagePlayer", "readyAt", "(J)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        int i19 = options.outWidth;
        int i26 = options.outHeight;
        options.inSampleSize = com.tencent.mm.sdk.platformtools.x.e(i19, i26, i18, i17);
        options.inJustDecodeBounds = false;
        Bitmap bitmapD = com.tencent.mm.graphics.e.d(p0Var.f165638c, options);
        if (bitmapD == null || bitmapD.isRecycled()) {
            j17 = jCurrentTimeMillis;
            kVar = kVar2;
            bitmap = null;
        } else {
            if (bitmapD.getWidth() % 2 == 1) {
                int width = bitmapD.getWidth() + 1;
                int height = bitmapD.getHeight();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(height));
                arrayList2.add(Integer.valueOf(width));
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/player/VLogImagePlayer", "resizeBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                j17 = jCurrentTimeMillis;
                kVar = kVar2;
                bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/vlog/player/VLogImagePlayer", "resizeBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.d(bitmapCreateBitmap);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawARGB(0, 0, 0, 0);
                canvas.drawBitmap(bitmapD, 0.0f, 0.0f, (Paint) null);
            } else {
                j17 = jCurrentTimeMillis;
                kVar = kVar2;
                bitmapCreateBitmap = bitmapD;
            }
            bitmap = bitmapCreateBitmap;
        }
        kotlin.jvm.internal.o.d(bitmap);
        this.f309653f = bitmap.getWidth();
        this.f309654g = bitmap.getHeight();
        m2.j("MicroMsg.VLogImagePlayer", "prepare,oriWidth:" + i19 + "  oriHeight:" + i26 + " drawWidth:" + i18 + ", drawHeight:" + i17 + ", width:" + this.f309653f + ", height:" + this.f309654g, null);
        InputStream inputStreamF = w6.F(p0Var.f165638c);
        if (inputStreamF != null) {
            try {
                exifInterface = new ExifInterface(inputStreamF);
                ai5.b.a(inputStreamF, null);
            } finally {
            }
        } else {
            exifInterface = null;
        }
        if (exifInterface != null) {
            i16 = 1;
            numValueOf = Integer.valueOf(exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1));
        } else {
            i16 = 1;
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 6) {
            this.f309659l = i16;
            m2.j("MicroMsg.VLogImagePlayer", "image rotate 90", null);
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            this.f309659l = 2;
            m2.j("MicroMsg.VLogImagePlayer", "image rotate 180", null);
        } else if (numValueOf != null && numValueOf.intValue() == 8) {
            this.f309659l = 3;
            m2.j("MicroMsg.VLogImagePlayer", "image rotate 270", null);
        }
        this.f309694p = bitmap;
        k.b(kVar, p0Var.f165638c, this.f309653f, this.f309654g, this.f309659l, 0, 0, 0, 0, 240, null);
        m2.j("MicroMsg.VLogImagePlayer", "[prepare] image play time = " + (System.currentTimeMillis() - j17), null);
    }

    @Override // nb4.b
    public void e() {
        this.f309661n = false;
        Bitmap bitmap = this.f309694p;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f309694p = null;
        this.f309662o = false;
    }

    @Override // nb4.b
    public void f() {
        this.f309661n = false;
    }
}

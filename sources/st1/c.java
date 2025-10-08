package st1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import nt0.w1;

/* loaded from: classes10.dex */
public final class c extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f358858e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f358859f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String inputPath, String outputPath) {
        super(inputPath, outputPath);
        o.g(inputPath, "inputPath");
        o.g(outputPath, "outputPath");
        this.f358858e = outputPath;
    }

    @Override // st1.a
    public Object b(Continuation continuation) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmap;
        if (a() && (bitmap = this.f358859f) != null) {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, this.f358853b, this.f358854c, false);
            o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            Rect rect = this.f358852a;
            int i16 = rect.left;
            int i17 = rect.top;
            int iWidth = rect.width();
            int iHeight = this.f358852a.height();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iHeight));
            arrayList.add(Integer.valueOf(iWidth));
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(bitmapCreateScaledBitmap);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/emoji/editor/generator/PhotoEmojiGenerator", "generate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/emoji/editor/generator/PhotoEmojiGenerator", "generate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            o.f(bitmapCreateBitmap, "createBitmap(...)");
            if (!bitmapCreateBitmap.isMutable()) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Boolean.TRUE);
                arrayList2.add(config);
                Collections.reverse(arrayList2);
                ie0.a.d(bitmapCreateBitmap, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/editor/generator/PhotoEmojiGenerator", "generate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                Bitmap bitmapCopy = bitmapCreateBitmap.copy((Bitmap.Config) arrayList2.get(0), ((Boolean) arrayList2.get(1)).booleanValue());
                ie0.a.e(bitmapCreateBitmap, bitmapCopy, "com/tencent/mm/plugin/emoji/editor/generator/PhotoEmojiGenerator", "generate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                o.f(bitmapCopy, "copy(...)");
                bitmapCreateBitmap = bitmapCopy;
            }
            Bitmap bitmap2 = this.f358855d;
            if (bitmap2 != null) {
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
            }
            String str = this.f358858e;
            OutputStream outputStreamL = w6.L(str, false);
            try {
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamL);
                ai5.b.a(outputStreamL, null);
                String strI = w6.i(str, true);
                o.d(strI);
                ExifInterface exifInterface = new ExifInterface(strI);
                exifInterface.setAttribute(ExifInterface.TAG_ARTIST, w1.s());
                exifInterface.saveAttributes();
                return Boolean.TRUE;
            } finally {
            }
        }
        return Boolean.FALSE;
    }
}

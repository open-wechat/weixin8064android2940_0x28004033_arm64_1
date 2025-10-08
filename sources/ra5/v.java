package ra5;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Size;
import com.tencent.mm.xeffect.effect.IStickerDecoder;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class v implements IStickerDecoder {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f343879a;

    /* renamed from: b, reason: collision with root package name */
    public final int f343880b;

    /* renamed from: c, reason: collision with root package name */
    public final int f343881c;

    public v(String path) {
        kotlin.jvm.internal.o.h(path, "path");
        ArrayList arrayList = new ArrayList();
        arrayList.add(path);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/xeffect/effect/StickerDecoder", "<init>", "(Ljava/lang/String;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0));
        ie0.a.e(obj, bitmapDecodeFile, "com/tencent/mm/xeffect/effect/StickerDecoder", "<init>", "(Ljava/lang/String;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.c(bitmapDecodeFile, "BitmapFactory.decodeFile(path)");
        this.f343879a = bitmapDecodeFile;
        this.f343880b = bitmapDecodeFile.getWidth();
        this.f343881c = bitmapDecodeFile.getHeight();
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public void destroy() {
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public long duration() {
        return 1073741824L;
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public Bitmap getFrame() {
        return this.f343879a;
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public void seekTo(long j16) {
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public Size size() {
        return new Size(this.f343880b, this.f343881c);
    }

    public v(byte[] bytes) {
        kotlin.jvm.internal.o.h(bytes, "bytes");
        int length = bytes.length;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(length));
        arrayList.add(0);
        arrayList.add(bytes);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/xeffect/effect/StickerDecoder", "<init>", "([B)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
        ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/xeffect/effect/StickerDecoder", "<init>", "([B)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.c(bitmapDecodeByteArray, "BitmapFactory.decodeByte\u2026ray(bytes, 0, bytes.size)");
        this.f343879a = bitmapDecodeByteArray;
        this.f343880b = bitmapDecodeByteArray.getWidth();
        this.f343881c = bitmapDecodeByteArray.getHeight();
    }
}

package sh4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class b extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b f356478d = new b();

    public b() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        o.g(it, "it");
        byte[] bArrDecode = Base64.decode(it, 0);
        int length = bArrDecode.length;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(length));
        arrayList.add(0);
        arrayList.add(bArrDecode);
        Object obj2 = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/websearch/emojisearch/EmojiSearchJSApi$sendEmoticonStream$imageStringArray$2", "invoke", "(Ljava/lang/String;)[B", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
        ie0.a.e(obj2, bitmapDecodeByteArray, "com/tencent/mm/plugin/websearch/emojisearch/EmojiSearchJSApi$sendEmoticonStream$imageStringArray$2", "invoke", "(Ljava/lang/String;)[B", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapDecodeByteArray.getRowBytes() * bitmapDecodeByteArray.getHeight());
        bitmapDecodeByteArray.copyPixelsToBuffer(byteBufferAllocate);
        return byteBufferAllocate.array();
    }
}

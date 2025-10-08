package st1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import di5.p;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class g extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f358871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f358872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.gif.a f358873f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x0 f358874g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Set f358875h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f358876i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f358877m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, ByteBuffer byteBuffer, com.tencent.mm.plugin.gif.a aVar, x0 x0Var, Set set, List list, kotlinx.coroutines.q qVar) {
        super(2);
        this.f358871d = iVar;
        this.f358872e = byteBuffer;
        this.f358873f = aVar;
        this.f358874g = x0Var;
        this.f358875h = set;
        this.f358876i = list;
        this.f358877m = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        Bitmap bitmap = (Bitmap) obj2;
        if (bitmap != null) {
            i iVar = this.f358871d;
            if (iVar.f358852a.width() != iVar.f358853b || iVar.f358852a.height() != iVar.f358854c) {
                Rect rect = iVar.f358852a;
                int i16 = rect.left;
                int i17 = rect.top;
                int iWidth = rect.width();
                int width = bitmap.getWidth();
                Rect rect2 = iVar.f358852a;
                int i18 = width - rect2.left;
                if (iWidth > i18) {
                    iWidth = i18;
                }
                int iHeight = rect2.height();
                int height = bitmap.getHeight() - iVar.f358852a.top;
                if (iHeight > height) {
                    iHeight = height;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iHeight));
                arrayList.add(Integer.valueOf(iWidth));
                arrayList.add(Integer.valueOf(i17));
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(bitmap);
                Object obj3 = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj3, arrayList.toArray(), "com/tencent/mm/plugin/emoji/editor/generator/VideoEmojiGenerator$generate$2$1$2", "invoke", "(JLandroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                ie0.a.e(obj3, bitmapCreateBitmap, "com/tencent/mm/plugin/emoji/editor/generator/VideoEmojiGenerator$generate$2$1$2", "invoke", "(JLandroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                o.d(bitmapCreateBitmap);
                bitmap = bitmapCreateBitmap;
            }
            Bitmap bitmap2 = iVar.f358855d;
            if (bitmap2 != null) {
                new Canvas(bitmap).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
            }
            ByteBuffer byteBuffer = this.f358872e;
            byteBuffer.rewind();
            bitmap.copyPixelsToBuffer(byteBuffer);
            this.f358873f.a(byteBuffer.array(), -1L);
        }
        x0 x0Var = this.f358874g;
        o0 o0Var = p1.f293214a;
        l.d(x0Var, b0.f293133a, null, new f(this.f358875h, jLongValue, this.f358876i, this.f358877m, null), 2, null);
        return f0.f319900a;
    }
}

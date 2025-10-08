package gk3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class f implements c {

    /* renamed from: d, reason: collision with root package name */
    public final List f247915d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f247916e;

    /* renamed from: f, reason: collision with root package name */
    public final Bitmap f247917f;

    /* renamed from: g, reason: collision with root package name */
    public final Canvas f247918g;

    public f(float[] drawingRect, float[] fArr, List editorItems, int i16, int i17) {
        o.g(drawingRect, "drawingRect");
        o.g(editorItems, "editorItems");
        this.f247915d = editorItems;
        Paint paint = new Paint();
        this.f247916e = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/retriever/SimpleFrameRetriever", "<init>", "([F[FLjava/util/List;II)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/ui/editor/retriever/SimpleFrameRetriever", "<init>", "([F[FLjava/util/List;II)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        this.f247917f = bitmapCreateBitmap;
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        this.f247918g = canvas;
        canvas.translate(-drawingRect[0], -drawingRect[1]);
    }

    public void a() {
        try {
            Iterator it = this.f247915d.iterator();
            while (it.hasNext()) {
                ((lj3.a) it.next()).b();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SimpleFrameRetriever", e16, "destroy error", new Object[0]);
        }
    }

    public Bitmap d(long j16) {
        List<lj3.a> list = this.f247915d;
        if (list.size() == 0) {
            return null;
        }
        Canvas canvas = this.f247918g;
        canvas.drawColor(0, PorterDuff.Mode.MULTIPLY);
        for (lj3.a aVar : list) {
            aVar.f(j16);
            aVar.c(canvas, this.f247916e);
        }
        return this.f247917f;
    }

    public void e() {
        try {
            Iterator it = this.f247915d.iterator();
            while (it.hasNext()) {
                ((lj3.a) it.next()).d();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SimpleFrameRetriever", e16, "start error", new Object[0]);
        }
    }
}

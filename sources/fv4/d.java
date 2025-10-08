package fv4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class d extends b {

    /* renamed from: i, reason: collision with root package name */
    public final c f233865i;

    public d(Picture picture, int i16) {
        super(picture != null ? picture.getWidth() : 0, picture != null ? picture.getHeight() : 0, 1.0f, i16);
        this.f233865i = new c(picture, i16);
        this.f233855b.set(0, 0, this.f233860g, this.f233861h);
    }

    public void c() {
        c cVar = this.f233865i;
        Bitmap bitmap = cVar.f233863b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        gv4.d.b("MicroMsg.SVGPictureDrawable", "recycle bitmap:%s", cVar.f233863b.toString());
        cVar.f233863b.recycle();
        cVar.f233863b = null;
    }

    public void d() {
        int i16;
        c cVar = this.f233865i;
        Picture picture = cVar.f233862a;
        int i17 = this.f233854a;
        if (picture == null) {
            gv4.d.a("MicroMsg.SVGPictureDrawable", "Must not go here! %s", Integer.valueOf(i17));
            return;
        }
        long jNanoTime = System.nanoTime();
        Bitmap bitmap = cVar.f233863b;
        if (bitmap == null || bitmap.isRecycled()) {
            int i18 = this.f233860g;
            if (i18 > 2048 || (i16 = this.f233861h) > 2048) {
                gv4.d.a("MicroMsg.SVGPictureDrawable", "This drawable is too big. %s", Integer.valueOf(i17));
                return;
            }
            if (i18 <= 0 || i16 <= 0) {
                gv4.d.a("MicroMsg.SVGPictureDrawable", "width and height must > 0.", new Object[0]);
                return;
            }
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(Integer.valueOf(i18));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/svg/graphics/SVGPictureDrawable", "makeDrawingCache", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/svg/graphics/SVGPictureDrawable", "makeDrawingCache", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            cVar.f233862a.draw(canvas);
            cVar.f233863b = bitmapCreateBitmap;
            long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000;
            a(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0081 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0006, B:5:0x000c, B:6:0x0010, B:8:0x0018, B:13:0x001e, B:14:0x001f, B:15:0x0020, B:19:0x0033, B:21:0x0039, B:23:0x003f, B:25:0x0045, B:39:0x007c, B:41:0x0081, B:43:0x0088, B:45:0x008c, B:46:0x0099, B:26:0x0049, B:28:0x004f, B:30:0x0056, B:33:0x005d, B:35:0x0061, B:36:0x006e, B:37:0x0078, B:7:0x0011), top: B:51:0x0006, inners: #1 }] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r15) {
        /*
            r14 = this;
            long r0 = java.lang.System.nanoTime()
            r2 = 1000(0x3e8, double:4.94E-321)
            android.view.View r4 = r14.b()     // Catch: java.lang.Throwable -> L1a
            if (r4 != 0) goto L20
            android.view.View r4 = fv4.a.b(r14)     // Catch: java.lang.Throwable -> L1a
            monitor-enter(r14)     // Catch: java.lang.Throwable -> L1a
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L1d
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L1d
            r14.f233859f = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L1a
            goto L20
        L1a:
            r4 = move-exception
            goto Lae
        L1d:
            r4 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L1a
            throw r4     // Catch: java.lang.Throwable -> L1a
        L20:
            r5 = 30
            boolean r5 = eo.h.c(r5)     // Catch: java.lang.Throwable -> L1a
            android.graphics.Rect r6 = r14.f233855b
            fv4.c r7 = r14.f233865i
            android.graphics.Paint r8 = r14.f233857d
            r9 = 119(0x77, float:1.67E-43)
            r10 = 0
            if (r5 == 0) goto L49
            if (r4 == 0) goto L49
            int r5 = r4.getLayerType()     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto L49
            boolean r5 = vn.w0.q()     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto L49
            boolean r5 = fv4.a.i()     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto L49
            r14.c()     // Catch: java.lang.Throwable -> L1a
            goto L7b
        L49:
            boolean r5 = r15.isHardwareAccelerated()     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto L78
            r14.d()     // Catch: java.lang.Throwable -> L1a
            android.graphics.Bitmap r5 = r7.f233863b     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto L7b
            boolean r5 = r5.isRecycled()     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto L5d
            goto L7b
        L5d:
            boolean r5 = r14.f233856c     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto L6e
            android.graphics.Rect r5 = r14.getBounds()     // Catch: java.lang.Throwable -> L1a
            android.graphics.Rect r11 = r14.f233855b     // Catch: java.lang.Throwable -> L1a
            int r12 = r14.f233860g     // Catch: java.lang.Throwable -> L1a
            int r13 = r14.f233861h     // Catch: java.lang.Throwable -> L1a
            android.view.Gravity.apply(r9, r12, r13, r5, r11)     // Catch: java.lang.Throwable -> L1a
        L6e:
            r14.f233856c = r10     // Catch: java.lang.Throwable -> L1a
            android.graphics.Bitmap r5 = r7.f233863b     // Catch: java.lang.Throwable -> L1a
            r11 = 0
            r15.drawBitmap(r5, r11, r6, r8)     // Catch: java.lang.Throwable -> L1a
            r5 = 1
            goto L7c
        L78:
            r14.c()     // Catch: java.lang.Throwable -> L1a
        L7b:
            r5 = r10
        L7c:
            fv4.a.h(r4, r8)     // Catch: java.lang.Throwable -> L1a
            if (r5 != 0) goto La4
            r15.isHardwareAccelerated()     // Catch: java.lang.Throwable -> L1a
            android.graphics.Picture r4 = r7.f233862a     // Catch: java.lang.Throwable -> L1a
            if (r4 == 0) goto La4
            boolean r5 = r14.f233856c     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto L99
            android.graphics.Rect r5 = r14.getBounds()     // Catch: java.lang.Throwable -> L1a
            android.graphics.Rect r7 = r14.f233855b     // Catch: java.lang.Throwable -> L1a
            int r8 = r14.f233860g     // Catch: java.lang.Throwable -> L1a
            int r11 = r14.f233861h     // Catch: java.lang.Throwable -> L1a
            android.view.Gravity.apply(r9, r8, r11, r5, r7)     // Catch: java.lang.Throwable -> L1a
        L99:
            r14.f233856c = r10     // Catch: java.lang.Throwable -> L1a
            r15.save()     // Catch: java.lang.Throwable -> L1a
            r15.drawPicture(r4, r6)     // Catch: java.lang.Throwable -> L1a
            r15.restore()     // Catch: java.lang.Throwable -> L1a
        La4:
            long r4 = java.lang.System.nanoTime()
            long r4 = r4 - r0
            long r4 = r4 / r2
            r14.a(r15)
            return
        Lae:
            long r5 = java.lang.System.nanoTime()
            long r5 = r5 - r0
            long r5 = r5 / r2
            r14.a(r15)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fv4.d.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f233865i;
    }
}

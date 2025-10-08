package xo;

import android.util.LruCache;

/* loaded from: classes11.dex */
public class f extends LruCache {

    /* renamed from: a */
    public final /* synthetic */ g f425672a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, int i16) {
        super(i16);
        this.f425672a = gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // android.util.LruCache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int sizeOf(java.lang.Object r2, java.lang.Object r3) {
        /*
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            r2 = 0
            if (r3 != 0) goto L6
            goto L36
        L6:
            xo.g r0 = r1.f425672a
            r0.getClass()
            boolean r0 = r3 instanceof android.graphics.Bitmap
            if (r0 == 0) goto L1b
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            int r0 = r3.getRowBytes()
            int r3 = r3.getHeight()
        L19:
            int r0 = r0 * r3
            goto L32
        L1b:
            boolean r0 = r3 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 == 0) goto L31
            android.graphics.drawable.BitmapDrawable r3 = (android.graphics.drawable.BitmapDrawable) r3
            android.graphics.Bitmap r3 = r3.getBitmap()
            if (r3 != 0) goto L28
            goto L31
        L28:
            int r0 = r3.getRowBytes()
            int r3 = r3.getHeight()
            goto L19
        L31:
            r0 = r2
        L32:
            if (r0 != 0) goto L35
            goto L36
        L35:
            r2 = r0
        L36:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xo.f.sizeOf(java.lang.Object, java.lang.Object):int");
    }
}

package gk3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;
import hj3.o0;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class g implements b {

    /* renamed from: a, reason: collision with root package name */
    public final d f247919a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f247920b;

    /* renamed from: c, reason: collision with root package name */
    public final Bitmap f247921c;

    /* renamed from: d, reason: collision with root package name */
    public final Canvas f247922d;

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f247923e;

    /* renamed from: f, reason: collision with root package name */
    public final Canvas f247924f;

    /* renamed from: g, reason: collision with root package name */
    public final Matrix f247925g;

    /* renamed from: h, reason: collision with root package name */
    public final Bitmap f247926h;

    /* renamed from: i, reason: collision with root package name */
    public final o0 f247927i;

    /* renamed from: j, reason: collision with root package name */
    public final Matrix f247928j;

    /* renamed from: k, reason: collision with root package name */
    public final e f247929k;

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x026f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g(gk3.d r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gk3.g.<init>(gk3.d):void");
    }

    @Override // gk3.b
    public a a() {
        long jA;
        Bitmap bitmap;
        if (this.f247919a.f247905c.size() == 0) {
            return null;
        }
        Canvas canvas = this.f247922d;
        int iSave = canvas.save();
        canvas.drawColor(0, PorterDuff.Mode.MULTIPLY);
        canvas.concat(this.f247928j);
        e eVar = this.f247929k;
        eVar.getClass();
        o.g(canvas, "canvas");
        eVar.f247913a = canvas.save();
        canvas.concat(eVar.f247914b);
        try {
            jA = this.f247927i.a(canvas, this.f247920b);
        } catch (Exception unused) {
            jA = Database.DictDefaultMatchValue;
        }
        eVar.getClass();
        o.g(canvas, "canvas");
        int i16 = eVar.f247913a;
        if (i16 < 1) {
            m2.s("MicroMsg.RetrieverTransform", "canvas restore saveCount: " + eVar.f247913a, null);
        } else {
            canvas.restoreToCount(i16);
        }
        if (iSave < 1) {
            m2.s("MicroMsg.StoryFrameRetriever", "canvas restore saveCount: " + iSave, null);
        } else {
            canvas.restoreToCount(iSave);
        }
        Canvas canvas2 = this.f247924f;
        Bitmap bitmap2 = this.f247921c;
        if (canvas2 == null || (bitmap = this.f247923e) == null) {
            return new a(bitmap2, jA);
        }
        if (canvas2 != null) {
            canvas2.drawColor(0, PorterDuff.Mode.MULTIPLY);
        }
        if (canvas2 != null) {
            canvas2.save();
        }
        o.d(canvas2);
        canvas2.drawBitmap(bitmap2, this.f247925g, null);
        if (canvas2 != null) {
            canvas2.restore();
        }
        o.d(bitmap);
        return new a(bitmap, jA);
    }

    public final float b(int i16, int i17, float f16, float f17) {
        float f18 = i16 / f16;
        float f19 = i17 / f17;
        if ((f18 == f19) || i16 > i17) {
            return f18;
        }
        if (f18 < f19) {
            return f19;
        }
        if (f18 > f19) {
            return f18;
        }
        return 1.0f;
    }

    public final void c() {
        try {
            Iterator it = this.f247919a.f247905c.iterator();
            while (it.hasNext()) {
                ((lj3.a) it.next()).b();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.StoryFrameRetriever", e16, "destroy error", new Object[0]);
        }
    }

    public final void d() {
        try {
            Iterator it = this.f247919a.f247905c.iterator();
            while (it.hasNext()) {
                ((lj3.a) it.next()).d();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.StoryFrameRetriever", e16, "start error", new Object[0]);
        }
    }
}

package fg;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.SystemClock;
import android.view.TextureView;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ui.MagicBrushView;
import hg.i;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final MagicBrush f228775a;

    public b(MagicBrush magicbrush) {
        kotlin.jvm.internal.o.g(magicbrush, "magicbrush");
        this.f228775a = magicbrush;
    }

    public static Bitmap e(b bVar, Bitmap bitmap, int i16, Object obj) {
        Bitmap bitmapA;
        if ((i16 & 1) != 0) {
            bitmap = null;
        }
        MagicBrushView magicBrushViewF = bVar.f(0);
        if (magicBrushViewF == null) {
            return null;
        }
        ng.r rVar = magicBrushViewF.f30090e;
        if (rVar instanceof TextureView) {
            i.b("MagicBrushView", "hy: trigger get bitmap in texture view. need sync ui thread", new Object[0]);
            Handler handler = og.i.f319445a;
            og.h hVar = new og.h(new og.i$$a(new ng.z(bitmap, rVar)));
            og.i.b(hVar);
            bitmapA = (Bitmap) hVar.b();
        } else {
            i.b("MagicBrushView", "hy: trigger get bitmap int other views", new Object[0]);
            MagicBrush magicBrush = magicBrushViewF.f30096n;
            if (magicBrush == null) {
                kotlin.jvm.internal.o.o("magicbrush");
                throw null;
            }
            bitmapA = magicBrush.f30030n.a(magicBrushViewF.virtualElementId, -1, true);
        }
        return bitmapA;
    }

    public final Bitmap a(int i16, int i17, boolean z16) {
        return b(i16, i17, z16, 2500L);
    }

    public final Bitmap b(final int i16, final int i17, final boolean z16, long j16) {
        Object obj = null;
        if (i17 <= 0 && !z16) {
            return null;
        }
        if (this.f228775a.f30022f.h()) {
            return c(i16, i17, z16);
        }
        if (!z16) {
            i.b("MagicBrush", "captureCanvasOnOtherThread", new Object[0]);
            jg.g gVar = this.f228775a.f30022f;
            Callable callable = new Callable() { // from class: fg.b$$a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    b this$0 = this.f228776d;
                    kotlin.jvm.internal.o.g(this$0, "this$0");
                    return this$0.c(i16, i17, z16);
                }
            };
            gVar.getClass();
            og.h hVar = new og.h(callable);
            jg.a aVar = gVar.f279781d;
            if (aVar.h()) {
                hVar.run();
            } else {
                aVar.j(hVar, false);
            }
            Bitmap bitmap = (Bitmap) hVar.b();
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(bitmap == null);
            i.b("MagicBrush", "ca done %b", objArr);
            return bitmap;
        }
        i.b("MagicBrush", "hy: captureCanvasOnOtherThreadWaitingSwapDone", new Object[0]);
        c cVar = new c(j16, this, i16, i17, z16);
        jg.g gVar2 = this.f228775a.f30022f;
        if (gVar2 == null) {
            i.f261300a.d("MicroMsg.SDK.SyncTask", "null handler, task in exec thread, return now", new Object[0]);
            cVar.a();
        } else {
            i.b("MicroMsg.SDK.SyncTask", "sync task exec...", new Object[0]);
            cVar.f319439c = SystemClock.elapsedRealtime();
            try {
                synchronized (cVar.f319438b) {
                    i.b("MicroMsg.SDK.SyncTask", "sync task exec at synchronized", new Object[0]);
                    gVar2.j(cVar.f319442f, false);
                    cVar.f319438b.wait(j16);
                }
            } catch (InterruptedException e16) {
                i.c("MicroMsg.SDK.SyncTask", e16, "", new Object[0]);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - cVar.f319439c;
            i.b("MicroMsg.SDK.SyncTask", "sync task done, return=%s, cost=%d(wait=%d, run=%d)", "" + cVar.f319437a, Long.valueOf(jElapsedRealtime), Long.valueOf(cVar.f319440d), Long.valueOf(jElapsedRealtime - cVar.f319440d));
            obj = cVar.f319437a;
        }
        Bitmap bitmap2 = (Bitmap) obj;
        Object[] objArr2 = new Object[1];
        objArr2[0] = Boolean.valueOf(bitmap2 == null);
        i.b("MagicBrush.MBCanvasHandler", "hy: is ret bitmap is null? %b", objArr2);
        return bitmap2;
    }

    public final Bitmap c(int i16, int i17, boolean z16) {
        MagicBrush magicBrush = this.f228775a;
        if (magicBrush.f30017a == 0) {
            return null;
        }
        return z16 ? magicBrush.nativeCaptureScreen(magicBrush.f30017a, i16) : magicBrush.nativeCaptureCanvas(magicBrush.f30017a, i17);
    }

    public final Bitmap d() {
        return e(this, null, 1, null);
    }

    public final MagicBrushView f(int i16) {
        MagicBrushView magicBrushViewFindOrNull = this.f228775a.f30029m.findOrNull(i16);
        if (magicBrushViewFindOrNull != null) {
            return magicBrushViewFindOrNull;
        }
        w7.g.a("MagicBrush", "findView [%d] but can not find. thread = [%s]", Integer.valueOf(i16), Thread.currentThread());
        return null;
    }
}

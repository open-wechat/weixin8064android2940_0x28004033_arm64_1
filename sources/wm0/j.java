package wm0;

import android.content.Context;
import android.graphics.Point;
import android.hardware.camera2.CameraAccessException;
import android.os.Looper;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import v63.g0;
import v63.s;
import v63.t;

/* loaded from: classes13.dex */
public final class j extends i {
    public final String M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.M = "CommonCamera1ForFinderLive";
    }

    @Override // wm0.b
    public boolean I(int i16) {
        s sVar;
        g0 g0Var = this.f393509k;
        String str = this.M;
        try {
            boolean zD = D();
            Point pointE = E();
            Size[] sizeArrF = F();
            if (sizeArrF == null) {
                m2.e(str, "preview size null!!", null);
                return false;
            }
            try {
                sVar = t.d(sizeArrF, pointE, i16, zD);
            } catch (Exception unused) {
                m2.e(str, "selectNoCropPreviewSize fail resolutionLimit:" + i16 + "!!", null);
                sVar = new s();
            }
            if (sVar.f379426a == null) {
                m2.e(str, "preview size still null!!", null);
                sVar = t.i(sizeArrF, new Point(Math.min(pointE.x, pointE.y), Math.max(pointE.x, pointE.y)), this.f393502d, zD);
            }
            if (sVar.f379426a == null) {
                m2.j(str, "checkMore start %s", sVar.toString());
                sVar.f379426a = sVar.f379429d;
                sVar.f379427b = sVar.f379430e;
                sVar.f379428c = sVar.f379431f;
            }
            Point point = sVar.f379426a;
            Size size = new Size(point.x, point.y);
            g0Var.f379380c = size.getWidth();
            g0Var.f379379b = size.getHeight();
            Point point2 = sVar.f379428c;
            if (point2 != null) {
                this.f393517s = point2;
            }
            J(size.getWidth(), size.getHeight());
            m2.j(str, "final set camera preview size: " + size + ", cropSize: " + this.f393517s, null);
            return true;
        } catch (CameraAccessException e16) {
            m2.n(str, e16, "selectNoCropPreviewSize Exception by camera access exception, %s, %s", Looper.myLooper(), e16.getMessage());
            return false;
        } catch (Exception e17) {
            m2.n(str, e17, "selectNoCropPreviewSize Exception, %s, %s", Looper.myLooper(), e17.getMessage());
            return false;
        }
    }
}

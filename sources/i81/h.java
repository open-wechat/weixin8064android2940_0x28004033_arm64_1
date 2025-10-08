package i81;

import android.content.Context;
import android.graphics.Point;
import android.view.WindowManager;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.utils.u4;
import p41.y;

/* loaded from: classes8.dex */
public class h implements y {
    public int[] a(l lVar) {
        if (lVar == null) {
            return new int[2];
        }
        if (lVar instanceof c0) {
            return u4.a((c0) lVar);
        }
        Context f139119d = lVar.getF139119d();
        Point point = new Point();
        if (f139119d != null) {
            ((WindowManager) f139119d.getSystemService("window")).getDefaultDisplay().getRealSize(point);
        }
        return new int[]{point.x, point.y};
    }
}

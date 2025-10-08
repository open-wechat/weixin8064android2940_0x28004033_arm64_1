package m33;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.WindowManager;
import android.view.WindowMetrics;
import b43.p0;
import b43.x0;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.l;
import oh5.n;
import ph5.c1;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f302195a = h.a(a.f302194d);

    public final HashMap a() {
        Context context = a3.f181960a;
        x0 x0Var = x0.f11923a;
        o.d(context);
        Point pointA = x0Var.a(context);
        Point point = new Point();
        Object systemService = context.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
            point.x = currentWindowMetrics.getBounds().width();
            point.y = currentWindowMetrics.getBounds().height();
        } else {
            windowManager.getDefaultDisplay().getSize(point);
        }
        int iB = fi5.d.b(Integer.valueOf(pointA.x).floatValue() / ((Number) ((n) this.f302195a).getValue()).floatValue());
        int iB2 = fi5.d.b(Integer.valueOf(pointA.y).floatValue() / ((Number) ((n) this.f302195a).getValue()).floatValue());
        int iB3 = fi5.d.b(Integer.valueOf(point.y).floatValue() / ((Number) ((n) this.f302195a).getValue()).floatValue());
        l[] lVarArr = new l[16];
        lVarArr[0] = new l("platform", Platform.ANDROID);
        p0 p0Var = p0.f11895a;
        Object value = ((n) p0.f11899e).getValue();
        o.f(value, "getValue(...)");
        lVarArr[1] = new l("brand", (String) value);
        Object value2 = ((n) p0.f11900f).getValue();
        o.f(value2, "getValue(...)");
        lVarArr[2] = new l("model", (String) value2);
        lVarArr[3] = new l("pixelRatio", Float.valueOf(((Number) ((n) this.f302195a).getValue()).floatValue()));
        Object value3 = ((n) p0.f11901g).getValue();
        o.f(value3, "getValue(...)");
        lVarArr[4] = new l(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, (String) value3);
        Object value4 = ((n) p0.f11902h).getValue();
        o.f(value4, "getValue(...)");
        lVarArr[5] = new l(ProviderConstants.API_COLNAME_FEATURE_VERSION, (String) value4);
        lVarArr[6] = new l("fontSizeSetting", Integer.valueOf(((Number) ((n) p0.f11896b).getValue()).intValue()));
        lVarArr[7] = new l("fontSizeScaleFactor", Float.valueOf(((Number) ((n) p0.f11897c).getValue()).floatValue()));
        lVarArr[8] = new l("screenWidth", Integer.valueOf(iB));
        lVarArr[9] = new l("screenHeight", Integer.valueOf(iB2));
        lVarArr[10] = new l("screenHeightWithNavigationBar", Integer.valueOf(iB3));
        lVarArr[11] = new l("windowWidth", Integer.valueOf(iB));
        lVarArr[12] = new l("windowHeight", Integer.valueOf(iB2));
        lVarArr[13] = new l("system", "Android " + Build.VERSION.RELEASE);
        lVarArr[14] = new l("theme", oj.C() ? "dark" : "light");
        int i16 = a3.f181964e.getConfiguration().orientation;
        lVarArr[15] = new l("deviceOrientation", i16 != 1 ? i16 != 2 ? "" : "landscape" : "portrait");
        HashMap mapH = c1.h(lVarArr);
        m2.j("MicroMsg.MBGetSystemInfoImpl", "systemInfo: " + mapH, null);
        return mapH;
    }
}

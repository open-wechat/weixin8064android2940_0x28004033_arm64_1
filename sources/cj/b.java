package cj;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.widget.FrameLayout;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.oj;
import fi5.d;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.d0;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import ph5.c1;
import vn.w0;

/* loaded from: classes8.dex */
public final class b extends d0 {

    /* renamed from: d */
    public final g f23945d = h.a(a.f23944d);

    @Override // l23.c0
    public String f() {
        return "getSystemInfoSync";
    }

    @Override // l23.d0
    public a0 q(a0 data) {
        Rect rect;
        Rect rectM;
        FrameLayout frameLayoutC;
        FrameLayout frameLayoutC2;
        FrameLayout frameLayoutC3;
        o.g(data, "data");
        hx0.a aVar = (hx0.a) this.f295323a;
        int iB = (aVar == null || (frameLayoutC3 = aVar.C()) == null) ? 0 : d.b(Integer.valueOf(frameLayoutC3.getWidth()).floatValue() / ((Number) ((n) this.f23945d).getValue()).floatValue());
        hx0.a aVar2 = (hx0.a) this.f295323a;
        int iB2 = (aVar2 == null || (frameLayoutC2 = aVar2.C()) == null) ? 0 : d.b(Integer.valueOf(frameLayoutC2.getHeight()).floatValue() / ((Number) ((n) this.f23945d).getValue()).floatValue());
        hx0.a aVar3 = (hx0.a) this.f295323a;
        Activity activityA = mt4.a.a((aVar3 == null || (frameLayoutC = aVar3.C()) == null) ? null : frameLayoutC.getContext());
        if (activityA == null || (rectM = oj.m(activityA)) == null) {
            rect = null;
        } else {
            float fFloatValue = ((Number) ((n) this.f23945d).getValue()).floatValue();
            rect = new Rect(d.b(rectM.left / fFloatValue), d.b(rectM.top / fFloatValue), d.b(rectM.right / fFloatValue), d.b(rectM.bottom / fFloatValue));
        }
        HashMap map = new HashMap(6);
        if (rect != null) {
            int i16 = rect.left;
            int i17 = rect.top;
            int i18 = rect.right;
            if (i18 > iB) {
                i18 = iB;
            }
            int i19 = rect.bottom;
            if (i19 > iB2) {
                i19 = iB2;
            }
            map.put("left", Integer.valueOf(i16));
            map.put("top", Integer.valueOf(i17));
            map.put("right", Integer.valueOf(i18));
            map.put("bottom", Integer.valueOf(i19));
            map.put("width", Integer.valueOf(i18 - i16));
            map.put("height", Integer.valueOf(i19 - i17));
        }
        l[] lVarArr = new l[16];
        lVarArr[0] = new l("brand", Build.BRAND);
        lVarArr[1] = new l("model", w0.m());
        lVarArr[2] = new l("pixelRatio", Float.valueOf(((Number) ((n) this.f23945d).getValue()).floatValue()));
        lVarArr[3] = new l("screenWidth", Integer.valueOf(iB));
        lVarArr[4] = new l("screenHeight", Integer.valueOf(iB2));
        lVarArr[5] = new l("windowWidth", Integer.valueOf(iB));
        lVarArr[6] = new l("windowHeight", Integer.valueOf(iB2));
        lVarArr[7] = new l(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, k2.f(a3.f181960a));
        lVarArr[8] = new l(ProviderConstants.API_COLNAME_FEATURE_VERSION, com.tencent.mm.sdk.platformtools.a0.a(null, z.f182623h));
        lVarArr[9] = new l("system", "Android " + Build.VERSION.RELEASE);
        lVarArr[10] = new l("platform", Platform.ANDROID);
        lVarArr[11] = new l("fontSizeSetting", Integer.valueOf(d.b(((float) 16) * js4.b.b(a3.f181960a))));
        lVarArr[12] = new l("benchmarkLevel", -1);
        lVarArr[13] = new l("theme", oj.C() ? "dark" : "light");
        int i26 = a3.f181964e.getConfiguration().orientation;
        lVarArr[14] = new l("deviceOrientation", 2 == i26 ? "landscape" : 1 == i26 ? "portrait" : "");
        lVarArr[15] = new l("safeArea", map);
        return l(c1.h(lVarArr));
    }
}

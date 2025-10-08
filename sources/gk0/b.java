package gk0;

import android.os.Build;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.magicbrush.plugin.emoji.ui.MEHolderView;
import com.tencent.mm.plugin.magicbrush.i5;
import com.tencent.mm.plugin.magicbrush.v3;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.l;
import org.json.JSONObject;
import rg0.j1;
import vn.w0;
import zc1.z;

/* loaded from: classes8.dex */
public final class b {
    public final HashMap a(ek0.c context, JSONObject data) {
        o.g(context, "context");
        o.g(data, "data");
        MEHolderView mEHolderViewH = context.H();
        int width = mEHolderViewH.getWidth() > 0 ? mEHolderViewH.getWidth() : 1;
        int height = mEHolderViewH.getHeight() > 0 ? mEHolderViewH.getHeight() : 1;
        HashMap map = new HashMap();
        map.put("brand", Build.BRAND);
        map.put("model", w0.m());
        map.put("abi", Build.CPU_ABI);
        map.put("system", Build.VERSION.RELEASE);
        map.put("windowWidth", Integer.valueOf(z.e(width)));
        map.put("windowHeight", Integer.valueOf(z.e(height)));
        map.put("pixelRatio", Float.valueOf(z.f()));
        map.put("screenWidth", Integer.valueOf(z.e(width)));
        map.put("screenHeight", Integer.valueOf(z.e(height)));
        map.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, k2.f(a3.f181960a));
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, a0.a(null, com.tencent.mm.sdk.platformtools.z.f182623h));
        ((i5) ((v3) n0.c(v3.class))).getClass();
        map.put("benchmarkLevel", Integer.valueOf(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("ClientBenchmarkLevel", -1)));
        map.put("deviceOrientation", 2 == a3.f181960a.getResources().getConfiguration().orientation ? "landscape" : "portrait");
        map.put("fontSizeSetting", 0);
        l lVarG = context.G();
        map.put("offsetTop", Integer.valueOf(z.e(((Number) lVarG.f319907d).intValue())));
        map.put("offsetBottom", Integer.valueOf(z.e(((Number) lVarG.f319908e).intValue())));
        return map;
    }
}

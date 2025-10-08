package w71;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mm.plugin.appbrand.jsapi.media.w1;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class j {
    public static void a(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, xd1.a aVar, JSONObject jSONObject, i iVar) throws IOException {
        if (aVar == null || jSONObject == null) {
            return;
        }
        try {
            String strA = o61.d.a(tVar, aVar, jSONObject);
            String strOptString = jSONObject.optString("iconPath");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            if (!strOptString.startsWith("data:image/") || !strOptString.contains("base64")) {
                String strZ = ((l21.e) tVar.B(l21.e.class)).Z(tVar, strOptString);
                ((xc.b) ((l21.d) tVar.B(l21.d.class))).c(strZ, strA != null ? Collections.singletonMap("Referer", strA) : null, new g(strZ, iVar, new WeakReference(tVar), new WeakReference(aVar), jSONObject));
                return;
            }
            m2.j("Luggage.ViewAttributeHelper", "it is data:image/ format file, iconPath:%s", strOptString);
            byte[] bArrDecode = Base64.decode(strOptString.substring(strOptString.indexOf("base64,") + 7).trim(), 0);
            if (bArrDecode != null && bArrDecode.length != 0) {
                if (iVar != null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    try {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
                        try {
                            w1.a().O9(byteArrayInputStream, null, options);
                            ((com.tencent.mm.plugin.appbrand.jsapi.coverview.f) iVar).u(options);
                            byteArrayInputStream.close();
                        } finally {
                        }
                    } catch (Exception e16) {
                        m2.e("Luggage.ViewAttributeHelper", "attachImageViewAttribute appId:%s, viewId:%d, decode gif bounds, get exception:%s", tVar.getAppId(), Integer.valueOf(i16), e16);
                        ((com.tencent.mm.plugin.appbrand.jsapi.coverview.f) iVar).u(null);
                    }
                }
                aVar.setImageByteArray(bArrDecode);
                return;
            }
            m2.j("Luggage.ViewAttributeHelper", "bytes is empty", null);
            if (iVar != null) {
                ((com.tencent.mm.plugin.appbrand.jsapi.coverview.f) iVar).u(null);
            }
        } catch (NullPointerException e17) {
            m2.n("Luggage.ViewAttributeHelper", e17, "attachImageViewAttribute", new Object[0]);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:235:0x0055
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static void b(w71.h r9, org.json.JSONObject r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w71.j.b(w71.h, org.json.JSONObject):void");
    }
}

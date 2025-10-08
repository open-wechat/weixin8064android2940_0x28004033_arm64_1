package w71;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.media.w1;
import com.tencent.mm.repairer.config.ad.RepairerConfigAdBlurRadius;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.z;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import v55.c1;

/* loaded from: classes8.dex */
public class g implements l21.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f389499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f389500b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WeakReference f389501c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f389502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f389503e;

    public g(String str, i iVar, WeakReference weakReference, WeakReference weakReference2, JSONObject jSONObject) {
        this.f389499a = str;
        this.f389500b = iVar;
        this.f389501c = weakReference;
        this.f389502d = weakReference2;
        this.f389503e = jSONObject;
    }

    @Override // l21.c
    public void a(InputStream inputStream) {
        Bitmap bitmapS;
        JSONObject jSONObject = this.f389503e;
        i iVar = this.f389500b;
        String str = this.f389499a;
        if (inputStream == null) {
            m2.e("Luggage.ViewAttributeHelper", "attachImageViewAttribute, openRead failed, url=%s", str);
            if (iVar != null) {
                ((com.tencent.mm.plugin.appbrand.jsapi.coverview.f) iVar).u(null);
                return;
            }
            return;
        }
        InputStream inputStreamA = u31.b.a(inputStream);
        "HUAWEI".equals(Build.MANUFACTURER);
        inputStreamA.mark(8388608);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            w1.a().O9(inputStreamA, null, options);
            String str2 = options.outMimeType;
            if (iVar != null) {
                ((com.tencent.mm.plugin.appbrand.jsapi.coverview.f) iVar).u(options);
            }
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            WeakReference weakReference = this.f389502d;
            WeakReference weakReference2 = this.f389501c;
            if (!zIsEmpty) {
                str2.getClass();
                if (str2.equals("image/GIF") || str2.equals("image/gif")) {
                    try {
                        inputStreamA.reset();
                        byte[] bArrC = wm5.d.c(inputStreamA);
                        wm5.d.a(inputStreamA);
                        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) weakReference2.get();
                        xd1.a aVar = (xd1.a) weakReference.get();
                        if (lVar == null || aVar == null) {
                            return;
                        }
                        lVar.p(new e(this, aVar, bArrC));
                        return;
                    } catch (Throwable unused) {
                        m2.e("Luggage.ViewAttributeHelper", "attachImageViewAttribute, setImageByteArray failed, url=%s", str);
                        return;
                    }
                }
            }
            try {
                inputStreamA.reset();
                if (options.inSampleSize <= 1) {
                    options.inSampleSize = 1;
                }
                while (true) {
                    int i16 = options.outHeight * options.outWidth;
                    int i17 = options.inSampleSize;
                    if ((i16 / i17) / i17 <= 16000000) {
                        break;
                    } else {
                        options.inSampleSize = i17 + 1;
                    }
                }
                options.inJustDecodeBounds = false;
                options.inMutable = true;
                Bitmap bitmapO9 = w1.a().O9(inputStreamA, null, options);
                wm5.d.a(inputStreamA);
                if (bitmapO9 == null || bitmapO9.isRecycled()) {
                    return;
                }
                boolean zOptBoolean = jSONObject.optBoolean("useBlur", false);
                if (zOptBoolean) {
                    int iOptInt = jSONObject.optInt("blurRadius", 0);
                    if (iOptInt == 0) {
                        if (v9.f182561c) {
                            iOptInt = Integer.parseInt(c1.f378898a.k(new RepairerConfigAdBlurRadius()));
                        } else {
                            String str3 = z.f182616a;
                        }
                    }
                    m2.j("Luggage.ViewAttributeHelper", "useBlur,radius is %d", Integer.valueOf(iOptInt));
                    bitmapS = x.S(bitmapO9, iOptInt);
                } else {
                    bitmapS = null;
                }
                com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = (com.tencent.mm.plugin.appbrand.jsapi.l) weakReference2.get();
                xd1.a aVar2 = (xd1.a) weakReference.get();
                if (lVar2 == null || aVar2 == null) {
                    return;
                }
                lVar2.p(new f(this, zOptBoolean, bitmapS, aVar2, bitmapO9));
            } catch (Throwable th6) {
                m2.n("Luggage.ViewAttributeHelper", th6, "attachImageViewAttribute, setImageBitmap failed, url=%ss", str);
            }
        } catch (IllegalArgumentException e16) {
            m2.n("Luggage.ViewAttributeHelper", e16, "[CAUGHT EXCEPTION]", new Object[0]);
            if (iVar != null) {
                ((com.tencent.mm.plugin.appbrand.jsapi.coverview.f) iVar).u(null);
            }
        }
    }
}

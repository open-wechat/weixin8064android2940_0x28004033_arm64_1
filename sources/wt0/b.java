package wt0;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.plugin.appbrand.jsapi.media.w1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: g */
    public static final v55.n0 f416993g = new v55.n0(new b$$a());

    /* renamed from: a */
    public final Map f416994a = new ConcurrentHashMap();

    /* renamed from: b */
    public final Map f416995b = new ConcurrentHashMap();

    /* renamed from: c */
    public final Map f416996c = new ConcurrentHashMap();

    /* renamed from: e */
    public final v f416998e = new n();

    /* renamed from: f */
    public final s f416999f = new k(null);

    /* renamed from: d */
    public final p f416997d = new p(new q3("AppBrandSimpleImageLoaderDiskIOHandlerThread"), null);

    public b(c cVar) {
    }

    public static String h(String str, r rVar, q qVar) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        if (rVar != null) {
            sb6.append("|transformation:");
            sb6.append(rVar.key());
        }
        if (qVar != null) {
            sb6.append("|decoder:");
            sb6.append(qVar.key());
        }
        return sb6.toString();
    }

    public static String j(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return rj.k.g(str.getBytes());
    }

    public String a(ImageView imageView, String str, int i16, r rVar) {
        if (imageView == null) {
            return null;
        }
        return b(imageView, str, imageView.getContext().getResources().getDrawable(i16), rVar);
    }

    public String b(ImageView imageView, String str, Drawable drawable, r rVar) {
        return d(imageView, str, drawable, rVar, null, null, null);
    }

    public String c(ImageView imageView, String str, Drawable drawable, r rVar, q3 q3Var) {
        return d(imageView, str, drawable, rVar, null, null, q3Var);
    }

    public String d(ImageView imageView, String str, Drawable drawable, r rVar, q qVar, e0 e0Var, q3 q3Var) {
        if (imageView == null) {
            return null;
        }
        Map map = this.f416996c;
        String str2 = (String) ((ConcurrentHashMap) map).remove(Integer.valueOf(imageView.hashCode()));
        if (str2 != null) {
            e((u) ((ConcurrentHashMap) this.f416995b).get(str2));
        }
        if (x8.K0(str)) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            }
            return null;
        }
        g gVar = new g(this, imageView, this, str, e0Var, drawable);
        String strL = l(gVar, str, null, rVar, qVar, q3Var);
        if (!gVar.f417046g) {
            ((ConcurrentHashMap) map).put(Integer.valueOf(imageView.hashCode()), i(gVar) + strL);
        }
        return strL;
    }

    public void e(u uVar) {
        if (uVar == null) {
            return;
        }
        String str = (String) ((ConcurrentHashMap) this.f416994a).remove(uVar);
        if (x8.K0(str)) {
            return;
        }
        ((ConcurrentHashMap) this.f416995b).remove(str);
    }

    public Bitmap f(String str, q qVar) {
        InputStream inputStream;
        InputStream inputStreamF;
        InputStream inputStream2 = null;
        if (x8.K0(str)) {
            return null;
        }
        String strH = h(str, null, qVar);
        v vVar = this.f416998e;
        Bitmap bitmapA = ((n) vVar).a(strH);
        if (bitmapA != null) {
            return bitmapA;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException();
            }
            j(str);
            if (str.startsWith("file://") || str.startsWith("wcf://")) {
                try {
                    inputStreamF = w6.F(str);
                } catch (FileNotFoundException unused) {
                    m2.e("Luggage.AppBrandSimpleImageLoader", "findCachedLocal: load from local file, file not found ", null);
                    boolean z16 = x8.f182599a;
                    return null;
                }
            } else {
                inputStreamF = ((k) this.f416999f).b(j(str));
            }
            if (inputStreamF == null) {
                x8.v1(inputStreamF);
                return null;
            }
            try {
                Bitmap bitmapA2 = qVar != null ? qVar.a(inputStreamF) : w1.a().fg(inputStreamF);
                if (bitmapA2 != null) {
                    ((n) vVar).b(strH, bitmapA2);
                }
                x8.v1(inputStreamF);
                return bitmapA2;
            } catch (Exception e16) {
                inputStream = inputStreamF;
                e = e16;
                try {
                    m2.n("Luggage.AppBrandSimpleImageLoader", e, "findCachedLocal", new Object[0]);
                    x8.v1(inputStream);
                    return null;
                } catch (Throwable th6) {
                    th = th6;
                    inputStream2 = inputStream;
                    x8.v1(inputStream2);
                    throw th;
                }
            } catch (Throwable th7) {
                inputStream2 = inputStreamF;
                th = th7;
                x8.v1(inputStream2);
                throw th;
            }
        } catch (Exception e17) {
            e = e17;
            inputStream = null;
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public final byte[] g(String str) throws IOException {
        if (x8.K0(str)) {
            return null;
        }
        try {
            s sVar = this.f416999f;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException();
            }
            InputStream inputStreamB = ((k) sVar).b(j(str));
            if (inputStreamB == null) {
                if (inputStreamB != null) {
                    inputStreamB.close();
                }
                return null;
            }
            try {
                byte[] bArrC = wm5.d.c(inputStreamB);
                if (inputStreamB != null) {
                    inputStreamB.close();
                }
                return bArrC;
            } finally {
            }
        } catch (IOException unused) {
            m2.e("Luggage.AppBrandSimpleImageLoader", "findCachedLocal: load from local file, file not found, url=%s", str);
            return null;
        }
    }

    public final String i(u uVar) {
        return uVar.key() + "@" + uVar.hashCode();
    }

    public String k(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return n(new l(), str, null, null);
    }

    public String l(u uVar, String str, Map map, r rVar, q qVar, q3 q3Var) {
        if (uVar == null) {
            return null;
        }
        if (x8.K0(str)) {
            uVar.b();
            return null;
        }
        try {
            if ("null".equals(Uri.parse(str).getHost())) {
                uVar.b();
                return null;
            }
        } catch (Exception unused) {
        }
        c0 c0Var = new c0(str, map, rVar, this, this.f416998e, this.f416999f, qVar, i(uVar), q3Var);
        String strE = c0Var.e();
        c cVar = new c(this, strE, uVar, str, c0Var);
        if (x3.e()) {
            cVar.run();
        } else if (q3Var != null) {
            q3Var.post(cVar);
        } else {
            x3.h(cVar);
        }
        return strE;
    }

    public String m(u uVar, String str, r rVar) {
        return n(uVar, str, rVar, null);
    }

    public String n(u uVar, String str, r rVar, q qVar) {
        return l(uVar, str, null, rVar, qVar, null);
    }

    public void o(String str, t tVar) {
        byte[] bArrG = g(str);
        if (bArrG == null || bArrG.length == 0) {
            l(new i(this, str, tVar), str, null, null, null, null);
        } else if (tVar != null) {
            tVar.a(bArrG);
        }
    }

    public String p(String str, Map map, o0.a aVar) {
        if (TextUtils.isEmpty(str)) {
            if (aVar != null) {
                aVar.apply(null);
            }
            return null;
        }
        h0 h0Var = new h0(str, null);
        this.f416997d.f417039a.post(new f(this, this, h0Var, aVar, str, map));
        return h0Var.f417028b;
    }
}

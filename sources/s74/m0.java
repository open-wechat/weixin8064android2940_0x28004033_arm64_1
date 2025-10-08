package s74;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.w1;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

@cv4.b
/* loaded from: classes9.dex */
public final class m0 extends bv4.w implements qa0.t {

    /* renamed from: d */
    public final oh5.g f353627d = oh5.h.a(t.f353664d);

    public int Ba() {
        return !oj.C() ? R.raw.ting_image_empty_lightmode : R.raw.ting_image_empty_darkmode;
    }

    public void Ca(String url, ImageView imageView, int i16, int i17, int i18, w1 w1Var, qa0.v vVar) {
        kotlin.jvm.internal.o.g(url, "url");
        if (i16 != 0) {
            ah0.v.V(new r(imageView, i16));
        }
        String strMa = ma(url);
        String str = String.format(ga(url) + ',' + i17 + ',' + i18, Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str, "format(...)");
        m2.j("MicroMsg.TingImageFeatureService", "loadTingImage url: %s, size: %s, %s, customKey: %s, savePath: %s, exist: %s, view: %s", url, Integer.valueOf(i17), Integer.valueOf(i18), str, strMa, Boolean.valueOf(w6.k(strMa)), imageView);
        wu0.f fVarAa = aa(strMa, str);
        fVarAa.f417289j = i17;
        fVarAa.f417290k = i18;
        fVarAa.f417296q = i16;
        wu0.g gVarA = fVarAa.a();
        if (imageView != null) {
            imageView.setTag(R.id.o9g, str);
        }
        s sVar = new s(str, imageView, this, vVar);
        boolean zK = w6.k(strMa);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (zK) {
            ah0.v.V(new v0(jCurrentTimeMillis, url, str, gVarA, w1Var, sVar));
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new z0(jCurrentTimeMillis, url, str, gVarA, w1Var, sVar), "MicroMsg.TingImageLoader_download");
        }
    }

    public void Fa(String url, ImageView imageView, int i16, qa0.v vVar) {
        kotlin.jvm.internal.o.g(url, "url");
        Ca(url, imageView, i16, 512, 512, null, vVar);
    }

    public void Ia(String url, ImageView imageView, qa0.v vVar) {
        kotlin.jvm.internal.o.g(url, "url");
        Fa(url, imageView, Ba(), vVar);
    }

    public void Ka(String imageKey, Bitmap bitmap, qa0.x xVar) {
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        String strA = k.a(imageKey);
        qa0.z zVar = (qa0.z) ((u2) m1.f353629b).get(strA);
        if (zVar != null) {
            ah0.v.V(new u(xVar, zVar));
        } else if (bitmap == null) {
            ah0.v.V(new v(xVar));
        } else {
            m1.a(strA, bitmap, null, new w(strA, xVar));
        }
    }

    public void Ma(String imageKey, View view, Bitmap bitmap, w1 w1Var, qa0.x xVar) {
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        String strA = k.a(imageKey);
        qa0.z zVar = (qa0.z) ((u2) m1.f353629b).get(strA);
        if (zVar != null) {
            ah0.v.V(new k0(zVar, view, this));
            ah0.v.V(new d0(xVar, zVar));
        } else {
            if (bitmap == null) {
                ah0.v.V(new e0(xVar));
                return;
            }
            if (view != null) {
                view.setTag(R.id.o9n, strA);
            }
            m1.a(strA, bitmap, w1Var, new f0(view, strA, this, xVar));
        }
    }

    public void Na(String imageKey, View view, Bitmap bitmap, qa0.x xVar) {
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        Ma(imageKey, view, bitmap, null, xVar);
    }

    public void Pa(String imageKey, View view, Bitmap bitmap, w1 w1Var, di5.l lVar) {
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        if (((Boolean) ((oh5.n) this.f353627d).getValue()).booleanValue()) {
            Ma(imageKey, view, bitmap, w1Var, new h0(lVar, view));
            return;
        }
        i0 i0Var = new i0(lVar);
        String strA = k.a(imageKey);
        Bitmap bitmap2 = (Bitmap) ((mn0.h) k.f353616a).get(strA);
        if (bitmap != null) {
            bitmap.getWidth();
        }
        if (bitmap != null) {
            bitmap.getHeight();
        }
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            ah0.v.V(new j0(bitmap2, view));
            ah0.v.V(new y(i0Var, bitmap2));
        } else {
            if (bitmap == null) {
                ah0.v.V(new z(i0Var));
                return;
            }
            if (view != null) {
                view.setTag(R.id.o93, strA);
            }
            ((rd5.t0) rd5.t0.f344539d).g(new c0(bitmap, strA, w1Var, view, this, i0Var));
        }
    }

    public final wu0.f aa(String str, String str2) {
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417280a = true;
        fVar.f417285f = str;
        fVar.C = str2;
        fVar.f417304y = new Object[]{new Object()};
        d1 d1Var = d1.f353575a;
        fVar.f417305z = (m) ((oh5.n) d1.f353579e).getValue();
        return fVar;
    }

    public byte[] da(byte[] bArr) {
        Point point;
        byte[] byteArray;
        if (bArr == null) {
            return null;
        }
        e1 e1Var = e1.f353581a;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.graphics.e.b(bArr, 0, bArr.length, options);
            point = new Point(options.outWidth, options.outHeight);
            m2.j("MicroMsg.TingImageUtils", "compressImage imageOriginSize: " + point + ", targetSize: 512, data length: " + bArr.length + ", maxDataLength: 65536", null);
        } catch (Throwable th6) {
            m2.n("MicroMsg.TingImageUtils", th6, "compressImage exception", new Object[0]);
        }
        if (point.x < 512 && bArr.length < 65536) {
            return bArr;
        }
        Bitmap bitmapA = e1Var.a(bArr, point, 512);
        if (bitmapA != null && !bitmapA.isRecycled()) {
            Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapA, 0);
            Math.max(bitmapS0.getWidth(), bitmapS0.getHeight());
            int[] iArr = e1.f353582b;
            for (int i16 = 0; i16 < 5; i16++) {
                int i17 = iArr[i16];
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapS0.compress(Bitmap.CompressFormat.JPEG, i17, byteArrayOutputStream);
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (Exception e16) {
                    m2.n("MicroMsg.TingImageUtils", e16, "compressImageByQuality exception", new Object[0]);
                    byteArray = null;
                }
                if (byteArray != null && byteArray.length <= 65536) {
                    return byteArray;
                }
            }
            bitmapS0.recycle();
        }
        return null;
    }

    public void fa(String str, qa0.u uVar) throws NoSuchAlgorithmException {
        if (str == null || str.length() == 0) {
            if (uVar != null) {
                uVar.a(false, null);
                return;
            }
            return;
        }
        String strSa = sa(str);
        if (w6.k(strSa)) {
            if (uVar != null) {
                uVar.a(true, strSa);
            }
        } else {
            String strMa = ma(str);
            String strGa = ga(str);
            wu0.f fVarAa = aa(strMa, strGa);
            fVarAa.f417305z = (m) ((oh5.n) d1.f353578d).getValue();
            ((rd5.t0) rd5.t0.f344539d).h(new s0(fVarAa.a(), new n(this, uVar, strSa), str, strGa), "MicroMsg.TingImageLoader_download");
        }
    }

    public String ga(String url) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(url, "url");
        byte[] bytes = url.concat("_ting_image").getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        kotlin.jvm.internal.o.f(strG, "getMessageDigest(...)");
        return strG;
    }

    public String ma(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (!wk5.i0.w(url, "http", false)) {
            return url;
        }
        String strA = r74.j.f342983a.a(url);
        return strA == null ? "" : strA;
    }

    public String sa(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        String strA = r74.j.f342983a.a(url.concat("_thumb"));
        return strA == null ? "" : strA;
    }

    public int ya() {
        return !oj.C() ? R.drawable.co7 : R.drawable.co6;
    }
}

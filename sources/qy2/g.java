package qy2;

import android.os.SystemClock;
import android.widget.ImageView;
import bv4.w;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import ct4.z;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.n;
import pe0.j;
import pe0.k;
import pe0.l;
import pe0.n0;
import pe0.r;
import ph5.c0;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public final class g extends w implements n0 {

    /* renamed from: d */
    public static final oh5.g f340921d;

    static {
        new f(null);
        f340921d = oh5.h.a(e.f340920d);
    }

    public r6 Ba() {
        String str = j1.b().j() + "_CommonImageLoader";
        r7 r7Var = q7.f199827a;
        return vj0.b.i0(str);
    }

    public void aa(ImageView imageView, String url, k bitmapOptions) {
        o.g(imageView, "imageView");
        o.g(url, "url");
        o.g(bitmapOptions, "bitmapOptions");
        pe0.h hVar = new pe0.h(url);
        z zVarBb = n0.bb(this, ga(hVar, bitmapOptions), bitmapOptions, imageView, null, 8, null);
        zVarBb.l("Common_TempFolder", Ba());
        zVarBb.l("Common_HttpParams", hVar);
        zVarBb.l("Common_ImageViewRefMap", (HashMap) ((n) f340921d).getValue());
        j.b(sa(), zVarBb, null, 2, null);
    }

    public void da(ImageView imageView, String localPath, k bitmapOptions) {
        o.g(imageView, "imageView");
        o.g(localPath, "localPath");
        o.g(bitmapOptions, "bitmapOptions");
        j jVar = new j(c0.k(l.class, r.class, pe0.f.class, pe0.w.class, pe0.o.class));
        z zVarBb = n0.bb(this, fa(localPath, bitmapOptions), bitmapOptions, imageView, null, 8, null);
        zVarBb.l("Common_TempFolder", Ba());
        zVarBb.l("Common_TargetPath", localPath);
        jVar.a(zVarBb, null);
    }

    public String fa(String targetPath, k bitmapOptions) throws NoSuchAlgorithmException {
        o.g(targetPath, "targetPath");
        o.g(bitmapOptions, "bitmapOptions");
        String str = bitmapOptions.f326712b + '_' + bitmapOptions.f326711a + '_' + bitmapOptions.f326713c + '_' + bitmapOptions.f326714d + '_' + targetPath;
        try {
            Charset charsetForName = Charset.forName("utf8");
            o.f(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            o.f(bytes, "getBytes(...)");
            String strG = rj.k.g(bytes);
            o.d(strG);
            return strG;
        } catch (Exception unused) {
            Charset charsetDefaultCharset = Charset.defaultCharset();
            o.f(charsetDefaultCharset, "defaultCharset(...)");
            byte[] bytes2 = str.getBytes(charsetDefaultCharset);
            o.f(bytes2, "getBytes(...)");
            String strG2 = rj.k.g(bytes2);
            o.d(strG2);
            return strG2;
        }
    }

    public String ga(pe0.h httpParams, k bitmapOptions) {
        o.g(httpParams, "httpParams");
        o.g(bitmapOptions, "bitmapOptions");
        return fa(httpParams.f326705a, bitmapOptions);
    }

    public pe0.b ma() {
        return new pe0.b(c0.k(pe0.c.class, r.class, pe0.f.class, pe0.g.class));
    }

    public j sa() {
        return new j(c0.k(l.class, r.class, pe0.f.class, pe0.w.class, pe0.g.class, pe0.o.class));
    }

    public z ya(String imageKey, k bitmapOptions, ImageView imageView, String targetPath) {
        o.g(imageKey, "imageKey");
        o.g(bitmapOptions, "bitmapOptions");
        o.g(targetPath, "targetPath");
        z zVar = new z();
        zVar.l("Common_ImageKey", imageKey);
        zVar.l("Common_TempFolder", Ba());
        zVar.l("Common_ImageViewRef", new zs4.c(imageView));
        zVar.l("Common_TargetPath", targetPath);
        zVar.l("Common_BitmapOptions", bitmapOptions);
        zVar.l("Common_ImageViewRefMap", (HashMap) ((n) f340921d).getValue());
        zVar.l("Common_StartTimestamp", Long.valueOf(SystemClock.elapsedRealtime()));
        return zVar;
    }
}

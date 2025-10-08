package b32;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import java.lang.ref.WeakReference;
import oe2.s3;
import pp2.w7;
import wq4.q04;

/* loaded from: classes2.dex */
public final class l implements w7 {

    /* renamed from: a */
    public static final l f11570a = new l();

    public void d(String str, ImageView imageView, oe2.o1 loaderType) {
        kotlin.jvm.internal.o.g(loaderType, "loaderType");
        m2.j("FinderLoaderApi", "#loadImage url=" + str, null);
        if (str == null || str.length() == 0) {
            return;
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        ij0.i iVarH = p1Var.h(loaderType);
        q04 q04Var = new q04();
        String strJ = j42.k.j(str, "token");
        char[] cArr = z2.f182641a;
        q04Var.set(9, z2.b(strJ.getBytes()));
        q04Var.set(0, str);
        q04Var.set(1, str);
        String strK = j42.k.k(strJ);
        q04Var.set(46, strK);
        q04Var.set(47, strK);
        oe2.l1 l1Var = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
        if (imageView != null) {
            p1Var.e().b(l1Var, iVarH).c(imageView);
        } else {
            p1Var.e().b(l1Var, iVarH).a();
        }
    }

    public void e(String url, ImageView imageView, String str) {
        kotlin.jvm.internal.o.g(url, "url");
        if (url.length() == 0) {
            return;
        }
        q04 q04Var = new q04();
        String strJ = j42.k.j(url, "token");
        if (str == null) {
            str = strJ;
        }
        char[] cArr = z2.f182641a;
        q04Var.set(9, z2.b(str.getBytes()));
        q04Var.set(0, url);
        q04Var.set(1, url);
        String strK = j42.k.k(strJ);
        q04Var.set(46, strK);
        q04Var.set(47, strK);
        s3 s3Var = new s3(q04Var, f40.f119622f);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (imageView == null) {
            p1Var.j().b(s3Var, p1Var.h(oe2.o1.f319044z)).a();
        } else {
            p1Var.j().b(s3Var, p1Var.h(oe2.o1.f319044z)).c(imageView);
        }
    }

    public void f(String str, ImageView imageView, oe2.o1 loaderType, WeakReference weakReference) {
        kotlin.jvm.internal.o.g(loaderType, "loaderType");
        if ((str == null || str.length() == 0) || imageView == null) {
            return;
        }
        q04 q04Var = new q04();
        String strJ = j42.k.j(str, "token");
        char[] cArr = z2.f182641a;
        q04Var.set(9, z2.b(strJ.getBytes()));
        q04Var.set(0, str);
        q04Var.set(1, str);
        String strK = j42.k.k(strJ);
        q04Var.set(46, strK);
        q04Var.set(47, strK);
        oe2.l1 l1Var = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
        oe2.p1 p1Var = oe2.p1.f319052a;
        ((oe2.m1) p1Var.e()).j(l1Var, p1Var.h(loaderType)).j(imageView, new k(weakReference));
    }
}

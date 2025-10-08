package dz0;

import android.content.Context;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import java.text.DecimalFormat;
import wq4.al2;
import wq4.q04;

@cv4.b
/* loaded from: classes2.dex */
public final class p7 extends bv4.w implements v52.d5 {
    public oe2.q3 aa(String str, f40 mediaType) {
        kotlin.jvm.internal.o.g(mediaType, "mediaType");
        return new oe2.z3(str, mediaType);
    }

    public void da(String str, ImageView imageView, oe2.o1 loaderType) {
        kotlin.jvm.internal.o.g(loaderType, "loaderType");
        v52.d5.k6(this, str, imageView, str, null, 8, null);
    }

    public void fa(String str, ImageView imageView, String str2, oe2.o1 loaderType) {
        kotlin.jvm.internal.o.g(loaderType, "loaderType");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderUtilService", "#loadImage url=" + str + " md5Source=" + str2, null);
        if ((str == null || str.length() == 0) || imageView == null) {
            return;
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.e().b(new oe2.t0(str, str2, "", f40.f119622f), p1Var.h(loaderType)).c(imageView);
    }

    public void ga(String str, ImageView imageView, oe2.o1 loaderType) {
        kotlin.jvm.internal.o.g(loaderType, "loaderType");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderUtilService", "#loadImage url=" + str, null);
        if (str == null || str.length() == 0) {
            return;
        }
        q04 q04Var = new q04();
        String strJ = j42.k.j(str, "token");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        q04Var.set(9, com.tencent.mm.sdk.platformtools.z2.b(strJ.getBytes()));
        q04Var.set(0, str);
        q04Var.set(1, str);
        String strK = j42.k.k(strJ);
        q04Var.set(46, strK);
        q04Var.set(47, strK);
        oe2.l1 l1Var = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (imageView == null) {
            p1Var.e().b(l1Var, p1Var.h(loaderType)).a();
        } else {
            p1Var.e().b(l1Var, p1Var.h(loaderType)).c(imageView);
        }
    }

    public pp2.za ma(String anchorFinderUsername, Context context, boolean z16, al2 contextObj, int i16) {
        kotlin.jvm.internal.o.g(anchorFinderUsername, "anchorFinderUsername");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        rj.l lVar = com.tencent.mm.plugin.finder.profile.uic.n2.f117144s;
        rj.l lVar2 = com.tencent.mm.plugin.finder.profile.uic.n2.f117144s;
        yc2.m1 m1Var = yc2.m1.f434097d;
        return new com.tencent.mm.plugin.finder.profile.widget.b4(anchorFinderUsername, context, z16, contextObj, 101, false, false, lVar2, "temp_5", null, 512, null);
    }

    public String sa(int i16) {
        try {
            String str = new DecimalFormat("0.##").format(i16 / 100.0d);
            kotlin.jvm.internal.o.f(str, "format(...)");
            return str;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderUtilService", e16.getMessage(), null);
            return "";
        }
    }
}

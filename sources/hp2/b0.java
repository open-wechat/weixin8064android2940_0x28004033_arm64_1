package hp2;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import f12.o2;
import java.io.IOException;
import java.util.LinkedList;
import wq4.bd5;
import wq4.c40;
import wq4.d40;
import wq4.wa6;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p0 f264156d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(p0 p0Var) {
        super(0);
        this.f264156d = p0Var;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        Bitmap bitmapC;
        LinkedList linkedList;
        wa6 wa6Var;
        String str;
        Bitmap bitmapA;
        c40 c40Var;
        d40 d40Var;
        d40 d40Var2;
        d40 d40Var3;
        c40 c40Var2;
        LinkedList<wa6> linkedList2;
        p0 p0Var = this.f264156d;
        c40 c40Var3 = p0Var.B;
        if (c40Var3 != null && (linkedList2 = c40Var3.f396126d) != null) {
            for (wa6 wa6Var2 : linkedList2) {
                if (wa6Var2 != null) {
                    String path = wa6Var2.f413244d;
                    kotlin.jvm.internal.o.f(path, "path");
                    p0.m(p0Var, path);
                }
            }
        }
        ah0.v.V(new z(p0Var));
        if (TextUtils.isEmpty(p0Var.D) && (c40Var2 = p0Var.B) != null) {
            try {
                bd5 bd5VarB = p0Var.P.b(c40Var2);
                if (!TextUtils.isEmpty(bd5VarB.f395464d)) {
                    String coverUrl = bd5VarB.f395464d;
                    kotlin.jvm.internal.o.f(coverUrl, "coverUrl");
                    p0Var.D = coverUrl;
                    String fullCoverUrl = bd5VarB.f395465e;
                    kotlin.jvm.internal.o.f(fullCoverUrl, "fullCoverUrl");
                    p0Var.E = fullCoverUrl;
                    p0Var.G = bd5VarB.f395466f;
                    String shareCoverUrl = bd5VarB.f395472o;
                    kotlin.jvm.internal.o.f(shareCoverUrl, "shareCoverUrl");
                    p0Var.F = shareCoverUrl;
                    p0Var.L = bd5VarB;
                    ah0.v.V(new a0(p0Var));
                    m2.s("Finder.PostVideoWidget", "initFakeVideoLogic replace cover quality:" + p0Var.G + " path:" + p0Var.D, null);
                }
            } catch (Throwable th6) {
                m2.s("Finder.PostVideoWidget", "initFakeVideoLogic replace cover e:" + th6, null);
            }
        }
        m2.j("Finder.PostVideoWidget", "initFakeVideoLogic: thumbUrl:" + p0Var.C + " coverUrl:" + p0Var.D, null);
        if (x8.K0(p0Var.D)) {
            bitmapC = null;
        } else {
            bitmapC = com.tencent.mm.graphics.e.c(p0Var.D);
            p0Var.C = p0Var.D;
        }
        if (bitmapC == null) {
            if (x8.K0(p0Var.C)) {
                c40 c40Var4 = p0Var.B;
                if (c40Var4 != null && (linkedList = c40Var4.f396126d) != null && (wa6Var = (wa6) ph5.n0.Y(linkedList, 0)) != null && (str = wa6Var.f413244d) != null) {
                    m2.j("Finder.PostVideoWidget", "initFakeVideoLogic: get thumb from composition info", null);
                    String strI = im2.q.f271016a.i(str);
                    p0Var.C = strI;
                    bitmapC = com.tencent.mm.graphics.e.c(strI);
                }
            } else {
                m2.j("Finder.PostVideoWidget", "initFakeVideoLogic: get thumb from thumbUrl", null);
                bitmapC = com.tencent.mm.graphics.e.c(p0Var.C);
            }
            if (!p0Var.t()) {
                try {
                    c40Var = p0Var.B;
                } catch (Exception e16) {
                    m2.e("Finder.PostVideoWidget", "generate halfThumb fail:" + e16.getLocalizedMessage(), null);
                }
                if (((c40Var == null || (d40Var3 = c40Var.f396131i) == null) ? null : d40Var3.f397073z) != null) {
                    bitmapA = bitmapC;
                } else {
                    Float fValueOf = (c40Var == null || (d40Var2 = c40Var.f396131i) == null) ? null : Float.valueOf(d40Var2.f397059i);
                    c40 c40Var5 = p0Var.B;
                    Float fValueOf2 = (c40Var5 == null || (d40Var = c40Var5.f396131i) == null) ? null : Float.valueOf(d40Var.f397055e);
                    float fFloatValue = (fValueOf == null || fValueOf2 == null) ? 1.0f : fValueOf.floatValue() / fValueOf2.floatValue();
                    bitmapA = p0Var.f264228J != null ? com.tencent.mm.sdk.platformtools.x.A(bitmapC, (int) (r6.left * fFloatValue), (int) (r6.top * fFloatValue), (int) (r6.width() * fFloatValue), (int) (r6.height() * fFloatValue), false) : null;
                }
                if (bitmapA != null) {
                    StringBuilder sb6 = new StringBuilder();
                    ((o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
                    String strDa = aw0.m2.fa().da();
                    kotlin.jvm.internal.o.f(strDa, "getAccVideoPath(...)");
                    sb6.append(strDa);
                    sb6.append("vsg_half_thumb_");
                    sb6.append(System.currentTimeMillis());
                    String string = sb6.toString();
                    p0Var.I = string;
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapA, 60, Bitmap.CompressFormat.JPEG, string, false);
                    bitmapC = bitmapA;
                }
                m2.j("Finder.PostVideoWidget", "initFakeVideoLogic: make half thumb, halfThumbUrl:" + p0Var.I, null);
            }
        }
        p0Var.v(bitmapC);
        return oh5.f0.f319900a;
    }
}

package oe2;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.q04;
import wq4.q51;

/* loaded from: classes2.dex */
public class l1 extends a implements sj0.d {

    /* renamed from: e */
    public final q04 f318991e;

    /* renamed from: f */
    public final f40 f318992f;

    /* renamed from: g */
    public final String f318993g;

    public l1(q04 mediaObj, f40 type, String username, String localThumbUrl, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 4) != 0) {
            username = nt0.w1.s();
            kotlin.jvm.internal.o.f(username, "getUsernameFromUserInfo(...)");
        }
        localThumbUrl = (i16 & 8) != 0 ? "" : localThumbUrl;
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(localThumbUrl, "localThumbUrl");
        kotlin.jvm.internal.o.f(nt0.w1.s(), "getUsernameFromUserInfo(...)");
        this.f318991e = mediaObj;
        this.f318992f = type;
        this.f318993g = localThumbUrl;
        if (mediaObj.getString(0) == null) {
            StringBuilder sb6 = new StringBuilder("mediaObj.url == null ");
            boolean z16 = x8.f182599a;
            sb6.append(new com.tencent.mm.sdk.platformtools.c4());
            String string = sb6.toString();
            int i17 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.e("FinderImage", string, null);
        }
    }

    @Override // oe2.q3
    public String M() {
        String string = this.f318993g;
        if ((string.length() == 0) && (string = this.f318991e.getString(1)) == null) {
            string = "";
        }
        kotlin.jvm.internal.o.d(string);
        return string;
    }

    public Matrix a(float f16, float f17) {
        if (this.f318992f == f40.f119622f) {
            return null;
        }
        q04 q04Var = this.f318991e;
        q51 q51Var = (q51) q04Var.getCustom(34);
        if (q51Var == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        Rect rect = new Rect((int) q51Var.getFloat(0), (int) q51Var.getFloat(1), (int) q51Var.getFloat(2), (int) q51Var.getFloat(3));
        float fMax = Math.max(f16 / rect.width(), f17 / rect.height());
        q04Var.getFloat(4);
        q04Var.getFloat(5);
        int i16 = -rect.left;
        int i17 = -rect.top;
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(i16 * fMax, i17 * fMax);
        return matrix;
    }

    @Override // oe2.q3
    public f40 getMediaType() {
        return this.f318992f;
    }

    @Override // oe2.q3
    public String getPath() {
        String str = this.f318993g;
        if (!(str.length() == 0)) {
            return str;
        }
        j9 j9Var = j9.f96800a;
        return j9.f96805f + m();
    }

    @Override // oe2.q3
    public String getUrl() {
        String string = this.f318991e.getString(0);
        return string == null ? "" : string;
    }

    @Override // oe2.q3
    public String h() {
        String string = this.f318991e.getString(17);
        return string == null ? "" : string;
    }

    @Override // oe2.q3
    public String i() {
        String string = this.f318991e.getString(18);
        return string == null ? "" : string;
    }

    @Override // oe2.q3
    public String l() {
        String string;
        return (!(this.f318993g.length() == 0) || (string = this.f318991e.getString(19)) == null) ? "" : string;
    }

    @Override // sj0.c
    public String m() {
        String string;
        String string2;
        f40 f40Var = f40.f119622f;
        q04 q04Var = this.f318991e;
        f40 f40Var2 = this.f318992f;
        if (f40Var2 != f40Var ? (string = q04Var.getString(47)) == null : (string = q04Var.getString(46)) == null) {
            string = "";
        }
        StringBuilder sb6 = new StringBuilder("finder_image_");
        sb6.append(f40Var2.f119640d);
        sb6.append('_');
        if (x8.K0(q04Var.getString(9))) {
            String string3 = q04Var.getString(0);
            String str = string3 != null ? string3 : "";
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            string2 = com.tencent.mm.sdk.platformtools.z2.b(str.getBytes());
        } else {
            string2 = q04Var.getString(9);
        }
        sb6.append(string2);
        sb6.append('_');
        sb6.append(string);
        return sb6.toString();
    }
}

package oh3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.graphics.MMBitmapFactory$Options;
import com.tencent.mm.pluginsdk.ui.tools.i4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tavkit.component.TAVPlayer;
import java.util.HashMap;
import java.util.HashSet;
import wq4.al0;
import wq4.em0;
import wq4.jl0;
import wq4.lm0;
import wq4.rh4;
import wq4.sl0;
import wq4.sm2;
import wq4.um2;
import wq4.wk0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class b2 {

    /* renamed from: a, reason: collision with root package name */
    public i4 f319631a = new a2(this, 24);

    /* renamed from: b, reason: collision with root package name */
    public HashMap f319632b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public HashSet f319633c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f319634d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final rj.j f319635e = new mn0.h(10, getClass());

    public void d() {
        g();
    }

    public void e(ImageView imageView, zk0 zk0Var, String str, long j16, int i16, int i17, int i18) throws Throwable {
        lm0 lm0Var;
        String str2;
        rh4 rh4Var;
        wk0 wk0Var;
        um2 um2Var;
        if (imageView == null) {
            return;
        }
        if (!eo.i.b()) {
            imageView.setImageResource(R.drawable.bkr);
            return;
        }
        if (zk0Var == null) {
            imageView.setImageResource(i16);
            return;
        }
        int i19 = zk0Var.I;
        if (i19 != 4) {
            if (i19 == 5) {
                al0 al0Var = zk0Var.A1;
                boolean z16 = false;
                if (al0Var != null) {
                    lm0Var = al0Var.f394862f;
                    jl0 jl0Var = al0Var.f394876w;
                    if (jl0Var != null && jl0Var.f402503d == 5) {
                        z16 = true;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgImgService", "webpage: get data proto item null, dataid[%s]", zk0Var.T);
                    lm0Var = null;
                }
                str2 = lm0Var != null ? lm0Var.f404224m : null;
                if (x8.K0(str2)) {
                    str2 = zk0Var.G;
                }
                j(imageView, zk0Var, str, j16, z16 ? vj.c.b(str2, 4, true) : str2, i16, i17, i18);
                return;
            }
            if (i19 != 7) {
                if (i19 == 19) {
                    al0 al0Var2 = zk0Var.A1;
                    if (al0Var2 != null) {
                        wk0Var = al0Var2.f394875v;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgImgService", "appbrand: get data proto item null, dataid[%s]", zk0Var.T);
                        wk0Var = null;
                    }
                    str2 = wk0Var != null ? wk0Var.f413503g : null;
                    j(imageView, zk0Var, str, j16, x8.K0(str2) ? zk0Var.G : str2, i16, i17, i18);
                    return;
                }
                if (i19 == 22) {
                    al0 al0Var3 = zk0Var.A1;
                    if (al0Var3 == null || (um2Var = al0Var3.f394878y) == null || x8.L0(um2Var.getList(7)) || x8.K0(((sm2) zk0Var.A1.f394878y.getList(7).getFirst()).getString(2))) {
                        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_outlined_finder_icon, imageView.getContext().getResources().getColor(R.color.f35367a7)));
                        return;
                    } else {
                        this.f319631a.a(imageView, null, ((sm2) zk0Var.A1.f394878y.getList(7).getFirst()).getString(2), i16, i17, i18);
                        return;
                    }
                }
                if (i19 != 29) {
                    if (i19 == 36) {
                        j(imageView, zk0Var, str, j16, zk0Var.G, i16, i17, i18);
                        return;
                    }
                    if (i19 == 10) {
                        al0 al0Var4 = zk0Var.A1;
                        if (al0Var4 == null) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgImgService", "good: get data proto item null, dataid[%s]", zk0Var.T);
                            return;
                        }
                        sl0 sl0Var = al0Var4.f394863g;
                        if (sl0Var != null) {
                            this.f319631a.a(imageView, null, sl0Var.f409987h, i16, i17, i18);
                            return;
                        }
                        return;
                    }
                    if (i19 == 11) {
                        al0 al0Var5 = zk0Var.A1;
                        if (al0Var5 == null) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgImgService", "product: get data proto item null, dataid[%s]", zk0Var.T);
                            return;
                        }
                        sl0 sl0Var2 = al0Var5.f394863g;
                        if (sl0Var2 != null) {
                            this.f319631a.a(imageView, null, sl0Var2.f409987h, i16, i17, i18);
                            return;
                        }
                        return;
                    }
                    if (i19 == 14) {
                        al0 al0Var6 = zk0Var.A1;
                        if (al0Var6 == null) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgImgService", "tv: get data proto item null, dataid[%s]", zk0Var.T);
                            return;
                        }
                        em0 em0Var = al0Var6.f394864h;
                        if (em0Var != null) {
                            this.f319631a.a(imageView, null, em0Var.f398292h, i16, i17, i18);
                            return;
                        }
                        return;
                    }
                    if (i19 != 15) {
                        if (i19 != 32) {
                            if (i19 != 33) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RecordMsgImgService", "attach thumb, pass data type is %d", Integer.valueOf(i19));
                                return;
                            } else {
                                j(imageView, zk0Var, str, j16, zk0Var.G, i16, i17, i18);
                                return;
                            }
                        }
                    }
                }
            }
            String strJ = j(imageView, zk0Var, str, j16, zk0Var.G, i16, i17, i18);
            al0 al0Var7 = zk0Var.A1;
            if (al0Var7 == null || (rh4Var = al0Var7.C) == null) {
                return;
            }
            rh4Var.set(13, strJ);
            return;
        }
        j(imageView, zk0Var, str, j16, zk0Var.G, i16, i17, i18);
    }

    public final boolean f(String str, String str2, long j16) {
        String strY = g2.y(str, str2, j16, true);
        HashMap map = this.f319634d;
        eo.j jVar = (eo.j) map.get(strY);
        if (jVar == null) {
            map.put(strY, new eo.j());
            return true;
        }
        if (jVar.a() <= 30000) {
            return false;
        }
        jVar.b();
        return true;
    }

    public void g() {
        this.f319631a.b();
        this.f319632b.clear();
        this.f319633c.clear();
        this.f319631a = null;
        this.f319632b = null;
        this.f319633c = null;
    }

    public final Bitmap h(zk0 zk0Var, String str, long j16, boolean z16, boolean z17) {
        int i16;
        int i17;
        if (!eo.i.b()) {
            return com.tencent.mm.graphics.e.e(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), R.drawable.bkr);
        }
        String strH = z16 ? g2.H(zk0Var, str, j16, 1) : g2.t(zk0Var, str, j16, 1);
        if (x8.K0(strH) || !w6.k(strH)) {
            return null;
        }
        rj.j jVar = this.f319635e;
        Bitmap bitmap = (Bitmap) ((mn0.h) jVar).get(strH);
        if (bitmap != null) {
            return bitmap;
        }
        if (z17) {
            return null;
        }
        MMBitmapFactory$Options mMBitmapFactory$Options = new MMBitmapFactory$Options();
        ((BitmapFactory.Options) mMBitmapFactory$Options).inJustDecodeBounds = true;
        Bitmap bitmapD = com.tencent.mm.graphics.e.d(strH, mMBitmapFactory$Options);
        if (bitmapD != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgImgService", "bitmap recycled %s", bitmapD);
            bitmapD.recycle();
        }
        boolean z18 = com.tencent.mm.sdk.platformtools.t2.c(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth > 480;
        boolean z19 = com.tencent.mm.sdk.platformtools.t2.e(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight > 480;
        if (z18 || z19) {
            i16 = ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight;
            i17 = ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth;
        } else {
            i17 = TAVPlayer.VIDEO_PLAYER_HEIGHT;
            i16 = 960;
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(strH);
        if (iA != 90 && iA != 270) {
            int i18 = i16;
            i16 = i17;
            i17 = i18;
        }
        Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(strH, i17, i16, false);
        if (bitmapO != null) {
            Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapO, iA);
            ((mn0.h) jVar).put(strH, bitmapS0);
            return bitmapS0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordMsgImgService", "extractThumbNail fail, temBmp is null, filePath = " + strH, null);
        return null;
    }

    public Bitmap i(zk0 zk0Var, String str, long j16) {
        boolean zF;
        Bitmap bitmapH = h(zk0Var, str, j16, true, false);
        if (bitmapH == null && (zF = f(g2.F(zk0Var.T), str, j16))) {
            g2.P(zk0Var, str, j16, zF);
        }
        return bitmapH;
    }

    public final String j(ImageView imageView, zk0 zk0Var, String str, long j16, String str2, int i16, int i17, int i18) throws Throwable {
        String str3 = g2.F(zk0Var.T) + "@" + String.valueOf(j16);
        if (zk0Var.T == null) {
            return null;
        }
        String[] strArr = (String[]) this.f319632b.get(str3);
        if (strArr == null || strArr.length <= 0) {
            strArr = new String[]{g2.H(zk0Var, str, j16, 1)};
            this.f319632b.put(str3, strArr);
        }
        this.f319631a.a(imageView, strArr, str2, i16, i17, i18);
        if (this.f319633c.contains(str3)) {
            return strArr[0];
        }
        this.f319633c.add(str3);
        z7 z7VarA = z7.a(strArr[0]);
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!str4.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) && (!x8.K0(zk0Var.f416085h) || !x8.K0(zk0Var.U1))) {
            g2.P(zk0Var, str, j16, f(zk0Var.T, str, j16));
        }
        return strArr[0];
    }
}

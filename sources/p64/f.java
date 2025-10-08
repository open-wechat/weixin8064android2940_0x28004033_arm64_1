package p64;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public abstract class f {
    public static /* synthetic */ void Q(f fVar, ImageView imageView, String str, s44.d dVar, s44.b bVar, b64.f fVar2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBigIcon");
        }
        if ((i16 & 4) != 0) {
            dVar = s44.d.FILLED;
        }
        s44.d dVar2 = dVar;
        if ((i16 & 8) != 0) {
            bVar = s44.b.DEFAULT;
        }
        s44.b bVar2 = bVar;
        if ((i16 & 16) != 0) {
            fVar2 = null;
        }
        fVar.P(imageView, str, dVar2, bVar2, fVar2);
    }

    public static /* synthetic */ void U(f fVar, ImageView imageView, String str, s44.d dVar, s44.b bVar, b64.f fVar2, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setIcon");
        }
        fVar.T(imageView, str, (i16 & 4) != 0 ? s44.d.FILLED : dVar, (i16 & 8) != 0 ? s44.b.DEFAULT : bVar, (i16 & 16) != 0 ? null : fVar2, (i16 & 32) != 0 ? false : z16, (i16 & 64) != 0 ? false : z17);
    }

    public abstract boolean A(b64.f fVar);

    public abstract boolean B();

    public abstract boolean C();

    public abstract boolean D();

    public abstract boolean E();

    public abstract boolean F();

    public abstract boolean G();

    public abstract boolean H();

    public abstract boolean I();

    public abstract boolean J();

    public abstract boolean K(String str);

    public abstract void L();

    public abstract void M();

    public final CharSequence N(View view, String str, CharSequence charSequence, int i16, s44.d iconType, s44.c iconScene) {
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconScene, "iconScene");
        boolean z16 = true;
        if (str == null || wk5.n0.K(str)) {
            return null;
        }
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        b64.f fVarM = r44.f0.f341985a.M(str);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        u0[] u0VarArr = (u0[]) spannableStringBuilder.getSpans(0, charSequence != null ? charSequence.length() : 0, u0.class);
        kotlin.jvm.internal.o.d(u0VarArr);
        int length = u0VarArr.length;
        int i17 = 0;
        boolean z17 = false;
        while (i17 < length) {
            spannableStringBuilder.removeSpan(u0VarArr[i17]);
            i17++;
            z17 = true;
        }
        if (fVarM != null) {
            ImageSpan imageSpanK = i.a().k(view, fVarM.field_IconID, iconType, fVarM.P0() ? s44.b.GREY : s44.b.DEFAULT, iconScene, i16, fVarM);
            if (!wk5.n0.B(spannableStringBuilder, '\u2007', false, 2, null)) {
                spannableStringBuilder.append('\u2007');
            }
            spannableStringBuilder.setSpan(imageSpanK, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 34);
        } else {
            z16 = z17;
        }
        if (z16) {
            return spannableStringBuilder;
        }
        return null;
    }

    public abstract void O(Integer num);

    public abstract void P(ImageView imageView, String str, s44.d dVar, s44.b bVar, b64.f fVar);

    public abstract void R(long j16);

    public abstract void S(String str);

    public abstract void T(ImageView imageView, String str, s44.d dVar, s44.b bVar, b64.f fVar, boolean z16, boolean z17);

    public abstract boolean a(String str);

    public abstract e64.p1 b();

    public abstract String c(e64.o0 o0Var, int i16, String str, int i17);

    public abstract e64.p1 d();

    public abstract String e();

    public abstract String f();

    public abstract ArrayList g();

    public abstract ArrayList h();

    public final Drawable i(Bitmap bitmap, boolean z16, s44.d iconType, s44.b iconColor) throws Resources.NotFoundException {
        int color;
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconColor, "iconColor");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
        if (z16) {
            return bitmapDrawable;
        }
        if (e.f325324a[iconType.ordinal()] == 1) {
            switch (iconColor.ordinal()) {
                case 1:
                    color = -1;
                    break;
                case 2:
                    color = a3.f181964e.getColor(R.color.a6);
                    break;
                case 3:
                    color = a3.f181964e.getColor(R.color.m);
                    break;
                case 4:
                default:
                    color = a3.f181964e.getColor(R.color.ah);
                    break;
                case 5:
                    color = a3.f181964e.getColor(R.color.BW_0_Alpha_0_2);
                    break;
                case 6:
                    color = a3.f181964e.getColor(R.color.FG_1);
                    break;
                case 7:
                    color = a3.f181964e.getColor(R.color.FG_0);
                    break;
                case 8:
                    color = a3.f181964e.getColor(R.color.FG_2);
                    break;
                case 9:
                    color = a3.f181964e.getColor(R.color.FG_3);
                    break;
            }
            gk.f(bitmapDrawable, color);
        } else {
            int iOrdinal = iconColor.ordinal();
            gk.f(bitmapDrawable, iOrdinal != 6 ? iOrdinal != 10 ? a3.f181964e.getColor(R.color.an) : a3.f181964e.getColor(R.color.a0c) : a3.f181964e.getColor(R.color.FG_1));
        }
        return bitmapDrawable;
    }

    public abstract e64.o1 j(String str);

    public abstract ImageSpan k(View view, String str, s44.d dVar, s44.b bVar, s44.c cVar, int i16, b64.f fVar);

    public abstract String l(String str);

    public abstract String m(e64.o0 o0Var);

    public abstract String n(String str);

    public abstract long o();

    public abstract e64.k0 p();

    public abstract void q(e64.e1 e1Var);

    public abstract void r(e64.e1 e1Var);

    public abstract void s(e64.e1 e1Var);

    public abstract boolean t(e64.e1 e1Var, t54.e eVar);

    public abstract void u();

    public abstract boolean v();

    public abstract boolean w();

    public abstract boolean x();

    public abstract boolean y();

    public abstract boolean z(String str);
}

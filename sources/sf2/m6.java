package sf2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.gk;
import java.util.LinkedList;
import java.util.List;
import wq4.nd2;
import wq4.xd2;

/* loaded from: classes7.dex */
public final class m6 extends d05.b0 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f355473d;

    /* renamed from: e, reason: collision with root package name */
    public int f355474e;

    /* renamed from: f, reason: collision with root package name */
    public int f355475f;

    /* renamed from: g, reason: collision with root package name */
    public int f355476g;

    /* renamed from: h, reason: collision with root package name */
    public Context f355477h;

    /* renamed from: i, reason: collision with root package name */
    public kotlinx.coroutines.q2 f355478i;

    public static final xd2 A3(m6 m6Var, xd2 xd2Var) {
        LinkedList list;
        m6Var.getClass();
        a20 a20Var = a20.f118939a;
        oh5.g gVar = a20.X1;
        if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != 1) {
            if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 2) {
                return null;
            }
            return xd2Var;
        }
        if (xd2Var == null || (list = xd2Var.getList(15)) == null) {
            return xd2Var;
        }
        list.clear();
        return xd2Var;
    }

    public static kotlinx.coroutines.q2 F3(m6 m6Var, th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = kotlinx.coroutines.z0.DEFAULT;
        }
        return kotlinx.coroutines.l.c(m6Var.getMainScope(), lVar, z0Var, pVar);
    }

    public final SpannableStringBuilder B3(int i16, Context context, CharSequence dynamicDesc, List list, List list2) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dynamicDesc, "dynamicDesc");
        StringBuilder sb6 = new StringBuilder(dynamicDesc);
        sb6.length();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb6);
        if (list != null && list2 != null) {
            int size = list2.size();
            for (int i17 = 0; i17 < size; i17++) {
                Drawable drawableE3 = (Drawable) list2.get(i17);
                if (drawableE3 == null) {
                    drawableE3 = E3(context, null, this.f355473d, this.f355474e, this.f355475f, false);
                }
                spannableStringBuilder.setSpan(new y45.n(drawableE3, 1), ((y5) list.get(i17)).f355696b, ((y5) list.get(i17)).f355697c + 1, 17);
            }
        }
        return spannableStringBuilder;
    }

    public final String C3(xd2 xd2Var, int i16, int i17, int i18) {
        String string;
        String string2;
        if (i16 == 1) {
            string = xd2Var.getString(1);
            if (string == null) {
                return "";
            }
        } else {
            if (i16 == 2) {
                String string3 = xd2Var.getString(2);
                return string3 != null ? wk5.i0.r(string3, "$$", String.valueOf(i17), true) : "";
            }
            if (i16 != 3) {
                return (i16 == 5 && (string2 = xd2Var.getString(2)) != null) ? wk5.i0.r(string2, "$$", String.valueOf(i18), true) : "";
            }
            string = xd2Var.getString(3);
            if (string == null) {
                return "";
            }
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D3(wq4.xd2 r22, android.content.Context r23, java.lang.String r24, wq4.xd2 r25, int r26, int r27, int r28, com.tencent.mm.plugin.finder.convert.j4 r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.m6.D3(wq4.xd2, android.content.Context, java.lang.String, wq4.xd2, int, int, int, com.tencent.mm.plugin.finder.convert.j4):java.lang.Object");
    }

    public final Drawable E3(Context context, nd2 nd2Var, boolean z16, int i16, int i17, boolean z17) throws Resources.NotFoundException {
        Drawable drawableE;
        kotlin.jvm.internal.o.g(context, "context");
        if (z17) {
            drawableE = new ColorDrawable(0);
        } else {
            int i18 = z16 ? R.raw.icons_filled_fire : R.raw.icons_outlined_fire;
            int color = this.f355474e;
            if (color == 0) {
                color = context.getResources().getColor(R.color.BW_100_Alpha_0_8);
            }
            drawableE = gk.e(context, i18, color);
        }
        int i19 = this.f355475f;
        if (i19 == -1) {
            i19 = com.tencent.mm.plugin.finder.convert.w5.f99149o;
        }
        drawableE.setBounds(0, 0, i19, i19);
        return drawableE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object G3(android.widget.TextView r27, android.content.Context r28, java.lang.String r29, boolean r30, int r31, int r32, wq4.xd2 r33, boolean r34, int r35, boolean r36, int r37) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.m6.G3(android.widget.TextView, android.content.Context, java.lang.String, boolean, int, int, wq4.xd2, boolean, int, boolean, int):java.lang.Object");
    }
}

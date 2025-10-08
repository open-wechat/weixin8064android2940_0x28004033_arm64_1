package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class e3 {
    public static boolean a(CharSequence charSequence, TextView textView) {
        if (charSequence == null || charSequence.length() == 0) {
            textView.setVisibility(8);
            return false;
        }
        textView.setText(charSequence, TextView.BufferType.SPANNABLE);
        textView.setVisibility(0);
        return true;
    }

    public static boolean b(String str, TextView textView) {
        if (textView == null) {
            return false;
        }
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
            return false;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = textView.getContext();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        textView.setVisibility(0);
        return true;
    }

    public static void c(CharSequence charSequence, TextView textView, float f16) {
        if (charSequence == null || charSequence.length() == 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(charSequence, TextView.BufferType.SPANNABLE);
        textView.setVisibility(0);
        textView.setTextSize(0, f16);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.CharSequence d(android.content.Context r9, java.util.List r10, java.lang.String[] r11, fs2.q r12, android.text.TextPaint r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.ui.e3.d(android.content.Context, java.util.List, java.lang.String[], fs2.q, android.text.TextPaint, java.lang.String):java.lang.CharSequence");
    }

    public static String e(int i16) {
        int i17;
        switch (i16) {
            case -28:
                i17 = R.string.nuh;
                break;
            case -27:
                i17 = R.string.nug;
                break;
            case -26:
            case -25:
            case -24:
                i17 = R.string.idm;
                break;
            case -23:
                i17 = R.string.ffw;
                break;
            case -22:
            case -19:
            case -18:
            case -17:
            case -16:
            case -14:
            case -12:
            case -10:
            case -9:
            default:
                i17 = 0;
                break;
            case -21:
                i17 = R.string.idx;
                break;
            case -20:
                i17 = R.string.fg9;
                break;
            case -15:
                i17 = R.string.ffz;
                break;
            case -13:
                i17 = R.string.fg8;
                break;
            case -11:
                i17 = R.string.fg0;
                break;
            case -8:
                i17 = R.string.fg7;
                break;
            case -7:
                i17 = R.string.ffv;
                break;
            case -6:
                i17 = R.string.ffu;
                break;
            case -5:
                i17 = R.string.ffx;
                break;
            case -4:
                i17 = R.string.ffq;
                break;
            case -3:
                i17 = R.string.ffp;
                break;
            case -2:
                i17 = R.string.ffy;
                break;
            case -1:
                i17 = R.string.fft;
                break;
        }
        if (i17 == 0) {
            return null;
        }
        return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(i17);
    }

    public static boolean f() {
        return !((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
    }

    public static final void g(View view, boolean z16) {
        if (z16) {
            view.setBackgroundResource(R.drawable.q2);
        } else {
            view.setBackgroundResource(R.drawable.ae7);
        }
    }

    public static final void h(View view, boolean z16) {
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSUIApiLogic", "setDivider", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSUIApiLogic", "setDivider", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/FTSUIApiLogic", "setDivider", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSUIApiLogic", "setDivider", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public static void i(Context context, ImageView imageView, String str, String str2, int i16, boolean z16, int i17, int i18) {
        imageView.setTag(((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).d(str, str2, z16, i17, i18));
        imageView.hashCode();
        if (x8.K0(str) && x8.K0(str2)) {
            if (i16 <= 0 || (x8.K0(str) && x8.K0(str2))) {
                imageView.setVisibility(8);
                return;
            } else {
                imageView.setImageResource(i16);
                return;
            }
        }
        com.tencent.mm.plugin.fts.n nVar = (com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia();
        Bitmap bitmapE = nVar.e(nVar.d(str, str2, z16, i17, i18));
        if (bitmapE == null || bitmapE.isRecycled()) {
            if (i16 > 0) {
                imageView.setImageResource(i16);
            } else {
                imageView.setImageResource(R.color.a9e);
            }
            com.tencent.mm.plugin.fts.n nVar2 = (com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia();
            String strD = nVar2.d(str, str2, z16, i17, i18);
            imageView.setTag(strD);
            imageView.hashCode();
            if (nVar2.f129535c) {
                com.tencent.mm.plugin.fts.k kVar = new com.tencent.mm.plugin.fts.k(nVar2, strD, str, str2, z16, i17, i18, new com.tencent.mm.plugin.fts.i(nVar2, imageView, context));
                Set set = nVar2.f129542j;
                if (set.add(strD)) {
                    int i19 = nVar2.f129536d + 1;
                    nVar2.f129536d = i19;
                    int i26 = i19 % 2;
                    nVar2.f129536d = i26;
                    nVar2.f129538f[i26].post(kVar);
                } else {
                    set.toString();
                }
            }
        } else {
            imageView.setImageDrawable(new is2.m(context.getResources(), bitmapE));
            imageView.postInvalidate();
        }
        imageView.setVisibility(0);
    }
}

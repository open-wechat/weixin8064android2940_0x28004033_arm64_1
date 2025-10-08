package r55;

import android.content.Context;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.tencent.neattextview.textview.view.NeatTextView;

/* loaded from: classes7.dex */
public abstract class u {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(android.view.View r8, int r9, int r10, int r11) {
        /*
            boolean r0 = r8 instanceof com.tencent.neattextview.textview.view.NeatTextView
            r1 = 0
            if (r0 == 0) goto L13
            r2 = r8
            com.tencent.neattextview.textview.view.NeatTextView r2 = (com.tencent.neattextview.textview.view.NeatTextView) r2
            rb5.a r2 = r2.getLayout()
            if (r2 == 0) goto L25
            int r2 = r2.h(r10)
            goto L26
        L13:
            boolean r2 = r8 instanceof android.widget.TextView
            if (r2 == 0) goto L25
            r2 = r8
            android.widget.TextView r2 = (android.widget.TextView) r2
            android.text.Layout r2 = r2.getLayout()
            if (r2 == 0) goto L25
            int r2 = r2.getLineForVertical(r10)
            goto L26
        L25:
            r2 = r1
        L26:
            r3 = 1
            if (r11 <= 0) goto L38
            int r4 = d(r8, r11)
            int r5 = r11 + (-1)
            int r5 = d(r8, r5)
            int r5 = r5 + r3
            if (r4 != r5) goto L38
            r4 = r3
            goto L39
        L38:
            r4 = r1
        L39:
            if (r4 == 0) goto L4f
            int r4 = r11 + (-1)
            float r5 = k(r8, r4)
            int r5 = (int) r5
            float r6 = e(r8, r2)
            int r6 = (int) r6
            int r5 = r6 - r5
            int r5 = r5 / 2
            int r6 = r6 - r5
            if (r9 <= r6) goto L4f
            r11 = r4
        L4f:
            int r11 = d(r8, r11)
            int r4 = g(r8, r11)
            int r5 = c(r8, r11)
            int r6 = r5 - r4
            int r6 = r6 / 2
            int r7 = r11 + 1
            if (r2 != r7) goto L67
            int r5 = r10 - r5
            if (r5 < r6) goto L6e
        L67:
            int r5 = r11 + (-1)
            if (r2 != r5) goto L6f
            int r4 = r4 - r10
            if (r4 >= r6) goto L6f
        L6e:
            r2 = r11
        L6f:
            float r10 = (float) r9
            if (r0 == 0) goto L80
            r11 = r8
            com.tencent.neattextview.textview.view.NeatTextView r11 = (com.tencent.neattextview.textview.view.NeatTextView) r11
            rb5.a r11 = r11.getLayout()
            if (r11 == 0) goto L92
            int r10 = r11.g(r2, r10)
            goto L93
        L80:
            boolean r11 = r8 instanceof android.widget.TextView
            if (r11 == 0) goto L92
            r11 = r8
            android.widget.TextView r11 = (android.widget.TextView) r11
            android.text.Layout r11 = r11.getLayout()
            if (r11 == 0) goto L92
            int r10 = r11.getOffsetForHorizontal(r2, r10)
            goto L93
        L92:
            r10 = r1
        L93:
            java.lang.CharSequence r11 = m(r8)
            int r11 = r11.length()
            int r11 = r11 + (-1)
            if (r10 >= r11) goto Lc5
            int r11 = r10 + 1
            if (r11 <= 0) goto Lb1
            int r0 = d(r8, r11)
            int r4 = r11 + (-1)
            int r4 = d(r8, r4)
            int r4 = r4 + r3
            if (r0 != r4) goto Lb1
            r1 = r3
        Lb1:
            if (r1 == 0) goto Lc5
            float r0 = k(r8, r10)
            int r0 = (int) r0
            float r8 = e(r8, r2)
            int r8 = (int) r8
            int r0 = r8 - r0
            int r0 = r0 / 2
            int r8 = r8 - r0
            if (r9 <= r8) goto Lc5
            r10 = r11
        Lc5:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: r55.u.a(android.view.View, int, int, int):int");
    }

    public static int b(View view, int i16) {
        Layout layout;
        if (view instanceof NeatTextView) {
            rb5.a layout2 = ((NeatTextView) view).getLayout();
            if (layout2 != null) {
                return layout2.c(i16);
            }
            return 0;
        }
        if (!(view instanceof TextView) || (layout = ((TextView) view).getLayout()) == null) {
            return 0;
        }
        return layout.getLineBaseline(i16);
    }

    public static int c(View view, int i16) {
        Layout layout;
        if (view instanceof NeatTextView) {
            rb5.a layout2 = ((NeatTextView) view).getLayout();
            if (layout2 != null) {
                return layout2.e(i16);
            }
            return 0;
        }
        if (!(view instanceof TextView) || (layout = ((TextView) view).getLayout()) == null) {
            return 0;
        }
        return layout.getLineBottom(i16);
    }

    public static int d(View view, int i16) {
        Layout layout;
        if (view instanceof NeatTextView) {
            rb5.a layout2 = ((NeatTextView) view).getLayout();
            if (layout2 != null) {
                return layout2.n(i16);
            }
            return 0;
        }
        if (!(view instanceof TextView) || (layout = ((TextView) view).getLayout()) == null) {
            return 0;
        }
        return layout.getLineForOffset(i16);
    }

    public static float e(View view, int i16) {
        Layout layout;
        if (view instanceof NeatTextView) {
            rb5.a layout2 = ((NeatTextView) view).getLayout();
            if (layout2 != null) {
                return layout2.i(i16);
            }
            return 0.0f;
        }
        if (!(view instanceof TextView) || (layout = ((TextView) view).getLayout()) == null) {
            return 0.0f;
        }
        return layout.getLineRight(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int f(android.view.View r2, int r3) {
        /*
            boolean r0 = r2 instanceof com.tencent.neattextview.textview.view.NeatTextView
            r1 = 0
            if (r0 == 0) goto L12
            com.tencent.neattextview.textview.view.NeatTextView r2 = (com.tencent.neattextview.textview.view.NeatTextView) r2
            rb5.a r2 = r2.getLayout()
            if (r2 == 0) goto L23
            int r2 = r2.b(r3)
            goto L24
        L12:
            boolean r0 = r2 instanceof android.widget.TextView
            if (r0 == 0) goto L23
            android.widget.TextView r2 = (android.widget.TextView) r2
            android.text.Layout r2 = r2.getLayout()
            if (r2 == 0) goto L23
            int r2 = r2.getLineStart(r3)
            goto L24
        L23:
            r2 = r1
        L24:
            if (r2 < 0) goto L27
            r1 = r2
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r55.u.f(android.view.View, int):int");
    }

    public static int g(View view, int i16) {
        Layout layout;
        if (view instanceof NeatTextView) {
            rb5.a layout2 = ((NeatTextView) view).getLayout();
            if (layout2 != null) {
                return layout2.a(i16);
            }
            return 0;
        }
        if (!(view instanceof TextView) || (layout = ((TextView) view).getLayout()) == null) {
            return 0;
        }
        return layout.getLineTop(i16);
    }

    public static float h(View view, int i16) {
        Layout layout;
        if (view instanceof NeatTextView) {
            rb5.a layout2 = ((NeatTextView) view).getLayout();
            if (layout2 != null) {
                return layout2.o(i16);
            }
            return 0.0f;
        }
        if (!(view instanceof TextView) || (layout = ((TextView) view).getLayout()) == null) {
            return 0.0f;
        }
        return layout.getLineWidth(i16);
    }

    public static int i(View view, int i16, int i17) {
        if (view instanceof NeatTextView) {
            rb5.a layout = ((NeatTextView) view).getLayout();
            if (layout != null) {
                return layout.k(i16, i17);
            }
            return 0;
        }
        if (!(view instanceof TextView)) {
            return 0;
        }
        Layout layout2 = ((TextView) view).getLayout();
        if (layout2 == null) {
            return -1;
        }
        int offsetForHorizontal = layout2.getOffsetForHorizontal(layout2.getLineForVertical(i17), i16);
        return ((int) layout2.getPrimaryHorizontal(offsetForHorizontal)) > i16 ? layout2.getOffsetToLeftOf(offsetForHorizontal) : offsetForHorizontal;
    }

    public static TextPaint j(View view) {
        if (view instanceof NeatTextView) {
            return ((NeatTextView) view).getPaint();
        }
        if (view instanceof TextView) {
            return ((TextView) view).getPaint();
        }
        return null;
    }

    public static float k(View view, int i16) {
        Layout layout;
        if (view instanceof NeatTextView) {
            rb5.a layout2 = ((NeatTextView) view).getLayout();
            if (layout2 != null) {
                return layout2.f(i16);
            }
            return 0.0f;
        }
        if (!(view instanceof TextView) || (layout = ((TextView) view).getLayout()) == null) {
            return 0.0f;
        }
        return layout.getPrimaryHorizontal(i16);
    }

    public static int l(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static CharSequence m(View view) {
        return view instanceof NeatTextView ? ((NeatTextView) view).a() : view instanceof TextView ? ((TextView) view).getText() : "";
    }
}

package tw4;

import android.graphics.Rect;
import android.text.style.LineBackgroundSpan;
import android.view.View;

/* loaded from: classes7.dex */
public class g implements LineBackgroundSpan {

    /* renamed from: d, reason: collision with root package name */
    public final View f367624d;

    /* renamed from: e, reason: collision with root package name */
    public final int f367625e;

    /* renamed from: f, reason: collision with root package name */
    public int f367626f;

    /* renamed from: g, reason: collision with root package name */
    public int f367627g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f367628h = new Rect();

    public g(View view, int i16, int i17, int i18) {
        this.f367624d = view;
        this.f367625e = i16;
        this.f367626f = i17;
        this.f367627g = i18;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    @Override // android.text.style.LineBackgroundSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void drawBackground(android.graphics.Canvas r2, android.graphics.Paint r3, int r4, int r5, int r6, int r7, int r8, java.lang.CharSequence r9, int r10, int r11, int r12) {
        /*
            r1 = this;
            int r8 = r1.f367627g
            if (r8 >= r10) goto L5
            return
        L5:
            int r8 = r1.f367626f
            if (r8 <= r11) goto La
            return
        La:
            int r8 = r3.getColor()
            int r9 = r1.f367626f
            android.view.View r11 = r1.f367624d
            int r9 = r55.u.d(r11, r9)
            int r0 = r1.f367627g
            int r0 = r55.u.d(r11, r0)
            if (r9 > r12) goto L61
            if (r12 > r0) goto L61
            if (r9 != r12) goto L29
            int r4 = r1.f367626f
            float r4 = r55.u.k(r11, r4)
            goto L52
        L29:
            boolean r4 = r11 instanceof com.tencent.neattextview.textview.view.NeatTextView
            if (r4 == 0) goto L3f
            r4 = r11
            com.tencent.neattextview.textview.view.NeatTextView r4 = (com.tencent.neattextview.textview.view.NeatTextView) r4
            rb5.a r4 = r4.getLayout()
            if (r4 == 0) goto L51
            int r5 = r4.b(r12)
            float r4 = r4.f(r5)
            goto L52
        L3f:
            boolean r4 = r11 instanceof android.widget.TextView
            if (r4 == 0) goto L51
            r4 = r11
            android.widget.TextView r4 = (android.widget.TextView) r4
            android.text.Layout r4 = r4.getLayout()
            if (r4 == 0) goto L51
            float r4 = r4.getLineLeft(r12)
            goto L52
        L51:
            r4 = 0
        L52:
            int r4 = (int) r4
            if (r0 != r12) goto L5c
            int r5 = r1.f367627g
            float r5 = r55.u.k(r11, r5)
            goto L60
        L5c:
            float r5 = r55.u.h(r11, r12)
        L60:
            int r5 = (int) r5
        L61:
            float r7 = (float) r7
            float r9 = r3.descent()
            float r7 = r7 + r9
            int r7 = (int) r7
            android.graphics.Rect r9 = r1.f367628h
            r9.left = r4
            int r11 = r1.f367626f
            if (r11 != r10) goto L74
            int r4 = r4 + (-4)
            r9.left = r4
        L74:
            r9.right = r5
            int r4 = r1.f367627g
            if (r4 != r5) goto L7e
            int r5 = r5 + 4
            r9.right = r5
        L7e:
            r9.top = r6
            r9.bottom = r7
            int r4 = r1.f367625e
            r3.setColor(r4)
            r2.drawRect(r9, r3)
            r3.setColor(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tw4.g.drawBackground(android.graphics.Canvas, android.graphics.Paint, int, int, int, int, int, java.lang.CharSequence, int, int, int):void");
    }
}

package com.tencent.mm.plugin.game.widget;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class EllipsizingTextView extends TextView {

    /* renamed from: d, reason: collision with root package name */
    public final List f133503d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f133504e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f133505f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f133506g;

    /* renamed from: h, reason: collision with root package name */
    public String f133507h;

    /* renamed from: i, reason: collision with root package name */
    public int f133508i;

    /* renamed from: m, reason: collision with root package name */
    public float f133509m;

    /* renamed from: n, reason: collision with root package name */
    public float f133510n;

    public EllipsizingTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f133503d = new ArrayList();
        this.f133508i = -1;
        this.f133509m = 1.0f;
        this.f133510n = 0.0f;
    }

    public final Layout a(String str) {
        return new StaticLayout(str, getPaint(), (getWidth() - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, this.f133509m, this.f133510n, false);
    }

    @Override // android.widget.TextView
    public int getMaxLines() {
        return this.f133508i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r9) {
        /*
            r8 = this;
            boolean r0 = r8.f133505f
            if (r0 == 0) goto Lbe
            r0 = 0
            super.setEllipsize(r0)
            int r1 = r8.getMaxLines()
            java.lang.String r2 = r8.f133507h
            r3 = -1
            r4 = 1
            r5 = 0
            if (r1 == r3) goto L88
            android.text.Layout r6 = r8.a(r2)
            int r7 = r6.getLineCount()
            if (r7 <= r1) goto L88
            java.lang.String r2 = r8.f133507h
            int r7 = r1 + (-1)
            int r6 = r6.getLineEnd(r7)
            java.lang.String r2 = r2.substring(r5, r6)
            java.lang.String r2 = r2.trim()
            byte[] r6 = r2.getBytes()
            int r6 = r6.length
            int r7 = r2.length()
            if (r6 == r7) goto L3a
            r6 = r4
            goto L3b
        L3a:
            r6 = r5
        L3b:
            java.lang.String r7 = "..."
            if (r6 != 0) goto L66
        L3f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            android.text.Layout r6 = r8.a(r6)
            int r6 = r6.getLineCount()
            if (r6 <= r1) goto L77
            r6 = 32
            int r6 = r2.lastIndexOf(r6)
            if (r6 != r3) goto L61
            goto L77
        L61:
            java.lang.String r2 = r2.substring(r5, r6)
            goto L3f
        L66:
            int r1 = r2.length()
            r3 = 2
            if (r1 < r3) goto L77
            int r1 = r2.length()
            int r1 = r1 - r4
            int r1 = r1 - r4
            java.lang.String r2 = r2.substring(r5, r1)
        L77:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r1.append(r7)
            java.lang.String r2 = r1.toString()
            r1 = r4
            goto L89
        L88:
            r1 = r5
        L89:
            java.lang.CharSequence r3 = r8.getText()
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L9f
            r8.f133506g = r4
            r8.setText(r2)     // Catch: java.lang.Throwable -> L9b
            r8.f133506g = r5
            goto L9f
        L9b:
            r9 = move-exception
            r8.f133506g = r5
            throw r9
        L9f:
            r8.f133505f = r5
            boolean r2 = r8.f133504e
            if (r1 == r2) goto Lbe
            r8.f133504e = r1
            java.util.List r1 = r8.f133503d
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r1 = r1.iterator()
            boolean r2 = r1.hasNext()
            if (r2 != 0) goto Lb6
            goto Lbe
        Lb6:
            java.lang.Object r9 = r1.next()
            s.e.a(r9)
            throw r0
        Lbe:
            super.onDraw(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.widget.EllipsizingTextView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        super.onTextChanged(charSequence, i16, i17, i18);
        if (this.f133506g) {
            return;
        }
        this.f133507h = charSequence.toString();
        this.f133505f = true;
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f16, float f17) {
        this.f133510n = f16;
        this.f133509m = f17;
        super.setLineSpacing(f16, f17);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i16) {
        super.setMaxLines(i16);
        this.f133508i = i16;
        this.f133505f = true;
    }

    public EllipsizingTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f133503d = new ArrayList();
        this.f133508i = -1;
        this.f133509m = 1.0f;
        this.f133510n = 0.0f;
    }
}

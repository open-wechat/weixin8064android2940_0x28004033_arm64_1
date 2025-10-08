package rb5;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.LineBackgroundSpan;
import android.text.style.LineHeightSpan;
import android.text.style.RelativeSizeSpan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class c implements a {

    /* renamed from: J, reason: collision with root package name */
    public static final char[] f344085J;
    public static final String K;
    public LinkedList E;
    public boolean[] F;

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f344086a;

    /* renamed from: b, reason: collision with root package name */
    public final String f344087b;

    /* renamed from: c, reason: collision with root package name */
    public final char[] f344088c;

    /* renamed from: d, reason: collision with root package name */
    public TextPaint f344089d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f344090e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f344091f;

    /* renamed from: l, reason: collision with root package name */
    public float f344097l;

    /* renamed from: m, reason: collision with root package name */
    public float f344098m;

    /* renamed from: n, reason: collision with root package name */
    public float f344099n;

    /* renamed from: o, reason: collision with root package name */
    public float f344100o;

    /* renamed from: p, reason: collision with root package name */
    public float f344101p;

    /* renamed from: q, reason: collision with root package name */
    public TextUtils.TruncateAt f344102q;

    /* renamed from: s, reason: collision with root package name */
    public int f344104s;

    /* renamed from: u, reason: collision with root package name */
    public float[] f344106u;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f344092g = new float[12];

    /* renamed from: h, reason: collision with root package name */
    public final float[] f344093h = new float[6];

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f344094i = new HashMap(12);

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f344095j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final LinkedList f344096k = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public int f344103r = 0;

    /* renamed from: t, reason: collision with root package name */
    public final TextPaint f344105t = new TextPaint();

    /* renamed from: v, reason: collision with root package name */
    public final e f344107v = new e(ImageSpan.class);

    /* renamed from: w, reason: collision with root package name */
    public final e f344108w = new e(LineHeightSpan.class);

    /* renamed from: x, reason: collision with root package name */
    public final e f344109x = new e(AbsoluteSizeSpan.class);

    /* renamed from: y, reason: collision with root package name */
    public final e f344110y = new e(RelativeSizeSpan.class);

    /* renamed from: z, reason: collision with root package name */
    public final e f344111z = new e(BackgroundColorSpan.class);
    public final e A = new e(ForegroundColorSpan.class);
    public final e B = new e(ClickableSpan.class);
    public final e C = new e(LineBackgroundSpan.class);
    public float D = 0.0f;
    public int G = 0;
    public int H = 0;
    public int I = 0;

    static {
        char[] cArr = {'\u2026'};
        f344085J = cArr;
        K = new String(cArr);
    }

    public c(CharSequence charSequence, float[] fArr) {
        this.f344086a = charSequence;
        String string = charSequence.toString();
        this.f344087b = string;
        this.f344088c = string.toCharArray();
        if (fArr != null) {
            float[] fArr2 = new float[fArr.length];
            this.f344090e = fArr2;
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        }
    }

    @Override // rb5.a
    public int a(int i16) {
        b bVar;
        ArrayList arrayList = this.f344095j;
        int size = arrayList.size();
        if (size > i16) {
            bVar = (b) arrayList.get(i16);
        } else {
            if (size <= 0) {
                return 0;
            }
            bVar = (b) arrayList.get(size - 1);
        }
        return (int) ((d) bVar).f344126t.top;
    }

    @Override // rb5.a
    public int b(int i16) {
        ArrayList arrayList = this.f344095j;
        return arrayList.size() > i16 ? ((d) ((b) arrayList.get(i16))).f344115f : this.f344088c.length;
    }

    @Override // rb5.a
    public int c(int i16) {
        b bVar;
        ArrayList arrayList = this.f344095j;
        int size = arrayList.size();
        if (size <= i16) {
            if (size > 0) {
                bVar = (b) arrayList.get(size - 1);
            }
            return 0;
        }
        bVar = (b) arrayList.get(i16);
        if (((int) ((d) bVar).f344129w) >= 0) {
            return (int) ((d) bVar).f344129w;
        }
        return 0;
    }

    @Override // rb5.a
    public int e(int i16) {
        b bVar;
        ArrayList arrayList = this.f344095j;
        int size = arrayList.size();
        if (size > i16) {
            bVar = (b) arrayList.get(i16);
        } else {
            if (size <= 0) {
                return 0;
            }
            bVar = (b) arrayList.get(size - 1);
        }
        return (int) ((d) bVar).f344126t.bottom;
    }

    @Override // rb5.a
    public float f(int i16) {
        int iN = n(i16);
        if (iN < 0) {
            return 0.0f;
        }
        ArrayList arrayList = this.f344095j;
        if (arrayList.size() > iN) {
            return ((d) ((b) arrayList.get(iN))).c(i16);
        }
        return 0.0f;
    }

    @Override // rb5.a
    public int g(int i16, float f16) {
        float f17 = f16 - this.f344098m;
        ArrayList arrayList = this.f344095j;
        if (arrayList.size() <= i16) {
            return 0;
        }
        return ((d) ((b) arrayList.get(i16))).b((int) f17, 0);
    }

    @Override // rb5.a
    public int h(int i16) {
        int i17 = (int) (i16 - this.f344099n);
        Iterator it = this.f344095j.iterator();
        int i18 = 0;
        float f16 = 0.0f;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (f16 == 0.0f) {
                f16 = ((d) bVar).f344127u.top;
            }
            RectF rectF = ((d) bVar).f344127u;
            if (rectF.contains(rectF.centerX(), i17)) {
                return i18;
            }
            i18++;
        }
        if (i17 <= f16) {
            return 0;
        }
        return i18 - 1;
    }

    @Override // rb5.a
    public float i(int i16) {
        ArrayList arrayList = this.f344095j;
        if (arrayList.size() > i16) {
            return ((d) ((b) arrayList.get(i16))).f344126t.right;
        }
        return 0.0f;
    }

    @Override // rb5.a
    public int j(int i16) {
        if (this.I == i16) {
            return this.G;
        }
        return 0;
    }

    @Override // rb5.a
    public int k(int i16, int i17) {
        int i18 = (int) (i16 - this.f344098m);
        int i19 = (int) (i17 - this.f344099n);
        Iterator it = this.f344095j.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (((d) bVar).f344127u.contains(i18, i19)) {
                return ((d) bVar).b(i18, i19);
            }
        }
        return this.f344088c.length;
    }

    @Override // rb5.a
    public int l(int i16) {
        if (this.I == i16) {
            return this.H;
        }
        return 0;
    }

    @Override // rb5.a
    public List m() {
        if (this.E == null) {
            this.E = new LinkedList();
            Iterator it = this.f344096k.iterator();
            while (it.hasNext()) {
                qb5.b bVar = (qb5.b) it.next();
                if (bVar.getClass() == qb5.c.class) {
                    this.E.add((qb5.c) bVar);
                }
            }
        }
        return this.E;
    }

    @Override // rb5.a
    public int n(int i16) {
        Iterator it = this.f344095j.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (((d) bVar).f344115f <= i16 && i16 < ((d) bVar).f344116g) {
                return i17;
            }
            i17++;
        }
        if (i17 > 0) {
            return i17 - 1;
        }
        return 0;
    }

    @Override // rb5.a
    public float o(int i16) {
        ArrayList arrayList = this.f344095j;
        int size = arrayList.size();
        if (size <= 0 || size <= i16) {
            return 0.0f;
        }
        return ((d) ((b) arrayList.get(i16))).f344126t.width();
    }

    public abstract void p(TextPaint textPaint, float[] fArr, float f16, float f17, float f18, int i16, TextUtils.TruncateAt truncateAt, boolean z16);

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(android.text.TextUtils.TruncateAt r8, float r9, android.text.TextPaint r10) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rb5.c.q(android.text.TextUtils$TruncateAt, float, android.text.TextPaint):void");
    }

    public final void r(TextPaint textPaint, float f16, float f17, float f18, float f19, float f26, int i16, TextUtils.TruncateAt truncateAt, float f27, boolean z16, int i17) {
        this.f344089d = new TextPaint(textPaint);
        this.f344101p = f27;
        this.f344097l = f16;
        this.f344098m = f18;
        this.f344099n = f19;
        this.f344103r = i16;
        this.f344102q = truncateAt;
        this.f344100o = f26;
        this.f344106u = null;
        this.f344104s = i17;
        CharSequence charSequence = this.f344086a;
        int length = charSequence.length();
        if (this.f344090e == null) {
            float[] fArr = new float[length];
            this.f344090e = fArr;
            textPaint.getTextWidths(this.f344087b, fArr);
        }
        boolean[] zArr = new boolean[length];
        this.F = zArr;
        t(charSequence, textPaint, zArr);
        u(textPaint);
        p(textPaint, new float[0], f16, f17, f26, i16, truncateAt, z16);
        q(truncateAt, f27, textPaint);
    }

    public float[] s() {
        if (this.f344106u == null) {
            Iterator it = this.f344095j.iterator();
            float f16 = 0.0f;
            float f17 = 0.0f;
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (f16 < ((d) bVar).f344122p) {
                    f16 = ((d) bVar).f344122p;
                }
                f17 += ((d) bVar).f344121o;
            }
            this.f344106u = new float[]{f16, f17};
        }
        return this.f344106u;
    }

    public void t(CharSequence charSequence, TextPaint textPaint, boolean[] zArr) {
        LinkedList linkedList;
        boolean z16 = charSequence instanceof Spanned;
        e eVar = this.B;
        e eVar2 = this.f344111z;
        e eVar3 = this.f344108w;
        e eVar4 = this.f344107v;
        e eVar5 = this.f344110y;
        e eVar6 = this.f344109x;
        if (z16) {
            Spanned spanned = (Spanned) charSequence;
            int length = charSequence.length();
            eVar4.b(spanned, 0, length);
            eVar3.b(spanned, 0, length);
            eVar6.b(spanned, 0, length);
            eVar5.b(spanned, 0, length);
            this.A.b(spanned, 0, length);
            eVar2.b(spanned, 0, length);
            eVar.b(spanned, 0, length);
            this.C.b(spanned, 0, length);
        }
        TextPaint textPaint2 = this.f344105t;
        textPaint2.set(textPaint);
        for (int i16 = 0; i16 < eVar6.f344131b; i16++) {
            ((AbsoluteSizeSpan[]) eVar6.f344132c)[i16].updateMeasureState(textPaint2);
            int i17 = eVar6.f344133d[i16];
            int i18 = eVar6.f344134e[i16];
            int i19 = i18 - i17;
            float[] fArr = new float[i19];
            textPaint2.getTextWidths(charSequence, i17, i18, fArr);
            System.arraycopy(fArr, 0, this.f344090e, i17, i19);
            if (this.f344091f == null) {
                this.f344091f = new float[charSequence.length()];
            }
            float[] fArr2 = this.f344091f;
            fArr2[i17] = Math.max(fArr2[i17], textPaint2.getTextSize());
        }
        for (int i26 = 0; i26 < eVar5.f344131b; i26++) {
            ((RelativeSizeSpan[]) eVar5.f344132c)[i26].updateMeasureState(textPaint2);
            int i27 = eVar5.f344133d[i26];
            int i28 = eVar5.f344134e[i26];
            int i29 = i28 - i27;
            float[] fArr3 = new float[i29];
            textPaint2.getTextWidths(charSequence, i27, i28, fArr3);
            System.arraycopy(fArr3, 0, this.f344090e, i27, i29);
            if (this.f344091f == null) {
                this.f344091f = new float[charSequence.length()];
            }
            float[] fArr4 = this.f344091f;
            fArr4[i27] = Math.max(fArr4[i27], textPaint2.getTextSize());
        }
        for (int i36 = 0; i36 < eVar3.f344131b; i36++) {
            LineHeightSpan lineHeightSpan = ((LineHeightSpan[]) eVar3.f344132c)[i36];
            int i37 = eVar3.f344133d[i36];
            int i38 = eVar3.f344134e[i36];
            if (this.f344091f == null) {
                this.f344091f = new float[charSequence.length()];
            }
            lineHeightSpan.chooseHeight(charSequence, i37, i38, 0, 0, this.f344089d.getFontMetricsInt());
            float[] fArr5 = this.f344091f;
            fArr5[i37] = Math.max(fArr5[i37], r7.descent - r7.ascent);
        }
        for (int i39 = 0; i39 < eVar4.f344131b; i39++) {
            ImageSpan imageSpan = ((ImageSpan[]) eVar4.f344132c)[i39];
            int i46 = eVar4.f344133d[i39];
            int i47 = eVar4.f344134e[i39] - i46;
            Drawable drawable = imageSpan.getDrawable();
            Rect rect = new Rect();
            if (drawable != null) {
                rect.set(drawable.getBounds());
            }
            this.f344090e[i46] = imageSpan.getSize(textPaint, charSequence, i46, r5, null);
            zArr[i46] = true;
            for (int i48 = i46 + 1; i48 < i46 + i47; i48++) {
                float[] fArr6 = this.f344090e;
                if (i48 >= fArr6.length) {
                    break;
                }
                fArr6[i48] = 0.0f;
                zArr[i48] = true;
            }
            if (this.f344091f == null) {
                this.f344091f = new float[charSequence.length()];
            }
            Paint.FontMetrics fontMetrics = this.f344089d.getFontMetrics();
            float f16 = fontMetrics.bottom - fontMetrics.top;
            float[] fArr7 = this.f344091f;
            fArr7[i46] = Math.max(fArr7[i46], Math.max(f16, rect.height()));
        }
        int i49 = 0;
        while (true) {
            int i56 = eVar2.f344131b;
            linkedList = this.f344096k;
            if (i49 >= i56) {
                break;
            }
            linkedList.add(new qb5.a(eVar2.f344133d[i49], eVar2.f344134e[i49], ((BackgroundColorSpan[]) eVar2.f344132c)[i49]));
            i49++;
        }
        for (int i57 = 0; i57 < eVar.f344131b; i57++) {
            linkedList.add(new qb5.c(eVar.f344133d[i57], eVar.f344134e[i57], ((ClickableSpan[]) eVar.f344132c)[i57]));
        }
    }

    public final void u(Paint paint) {
        HashMap map = this.f344094i;
        map.clear();
        Rect rect = new Rect();
        char[] cArr = pb5.a.f326503a;
        int i16 = 0;
        for (int i17 = 0; i17 < 12; i17++) {
            char c16 = cArr[i17];
            float fMeasureText = paint.measureText(c16 + "");
            paint.getTextBounds(c16 + "", 0, 1, rect);
            this.f344092g[i16] = fMeasureText - ((float) rect.right);
            i16++;
        }
        char[] cArr2 = pb5.a.f326504b;
        int i18 = 0;
        for (int i19 = 0; i19 < 6; i19++) {
            paint.getTextBounds(cArr2[i19] + "", 0, 1, rect);
            float fMax = (float) Math.max(rect.left, 0);
            this.f344093h[i18] = fMax;
            map.put(Character.valueOf(cArr2[i18]), Float.valueOf(fMax));
            i18++;
        }
    }
}

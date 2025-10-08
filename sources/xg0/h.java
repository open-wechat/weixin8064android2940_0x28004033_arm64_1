package xg0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class h {

    /* renamed from: a */
    public g f423359a;

    /* renamed from: b */
    public yg0.a f423360b;

    /* renamed from: d */
    public StaticLayout f423362d;

    /* renamed from: f */
    public int f423364f;

    /* renamed from: g */
    public int f423365g;

    /* renamed from: l */
    public final View f423370l;

    /* renamed from: c */
    public CharSequence f423361c = null;

    /* renamed from: e */
    public boolean f423363e = false;

    /* renamed from: h */
    public boolean f423366h = false;

    /* renamed from: i */
    public boolean f423367i = false;

    /* renamed from: j */
    public boolean f423368j = false;

    /* renamed from: k */
    public boolean f423369k = false;

    /* renamed from: m */
    public int f423371m = 0;

    /* renamed from: n */
    public int f423372n = 0;

    public h(View view, yg0.a aVar) {
        this.f423370l = view;
        this.f423360b = aVar;
    }

    public int a() {
        TextPaint paint = this.f423359a.f423358k.getPaint();
        if (paint == null) {
            paint = this.f423360b.f436571d;
        }
        float fontMetricsInt = paint.getFontMetricsInt(null);
        yg0.a aVar = this.f423360b;
        return Math.round((fontMetricsInt * aVar.f436577j) + aVar.f436576i);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.graphics.Canvas r8) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xg0.h.b(android.graphics.Canvas):void");
    }

    public Point c(int i16, int i17) {
        int mode = View.MeasureSpec.getMode(i16);
        int mode2 = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        e(size);
        StaticLayout staticLayout = this.f423362d;
        if (staticLayout == null) {
            return null;
        }
        View view = this.f423370l;
        if (mode != 1073741824) {
            int i18 = 0;
            if (this.f423360b.f436573f == null) {
                int i19 = this.f423371m;
                if (i19 != 0) {
                    i18 = i19;
                } else {
                    int lineCount = staticLayout.getLineCount();
                    CharSequence text = staticLayout.getText();
                    int i26 = 0;
                    while (true) {
                        if (i26 >= lineCount - 1) {
                            float fMax = 0.0f;
                            while (i18 < lineCount) {
                                fMax = Math.max(fMax, staticLayout.getLineWidth(i18));
                                i18++;
                            }
                            int iCeil = (int) Math.ceil(fMax);
                            this.f423371m = iCeil;
                            int paddingLeft = iCeil + view.getPaddingLeft() + view.getPaddingRight();
                            this.f423371m = paddingLeft;
                            i18 = paddingLeft;
                        } else {
                            if (text.charAt(staticLayout.getLineEnd(i26) - 1) != '\n') {
                                i18 = -1;
                                break;
                            }
                            i26++;
                        }
                    }
                }
            }
            int iCeil2 = (int) Math.ceil(Layout.getDesiredWidth(this.f423362d.getText(), this.f423362d.getPaint()));
            if (iCeil2 > i18) {
                i18 = iCeil2;
            }
            size = mode == Integer.MIN_VALUE ? Math.min(size, i18) : i18;
        }
        if (mode2 != 1073741824) {
            StaticLayout staticLayout2 = this.f423362d;
            int i27 = this.f423372n;
            if (i27 == 0) {
                int lineCount2 = staticLayout2.getLineCount();
                int i28 = this.f423359a.f423349b;
                if (i28 > 0 && i28 < lineCount2) {
                    lineCount2 = i28;
                }
                int paddingTop = view.getPaddingTop() + view.getPaddingBottom();
                int lineTop = staticLayout2.getLineTop(lineCount2);
                int i29 = this.f423360b.f436569b;
                if (i29 > 0 && lineCount2 < i29) {
                    lineTop += a() * (this.f423360b.f436569b - lineCount2);
                }
                i27 = lineTop + paddingTop;
                this.f423372n = i27;
            }
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(i27, size2) : i27;
        }
        return new Point(size, size2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xg0.h.d(android.view.MotionEvent):boolean");
    }

    public final boolean e(int i16) {
        if ((!this.f423363e && this.f423359a != null && this.f423362d != null) || this.f423360b == null || i16 <= 0) {
            return false;
        }
        f();
        g gVarA = e.d(this.f423361c, i16, this.f423360b).a();
        this.f423359a = gVarA;
        this.f423362d = gVarA.f423358k;
        this.f423363e = false;
        return true;
    }

    public final void f() {
        this.f423372n = 0;
        this.f423371m = 0;
        this.f423364f = 0;
        this.f423365g = 0;
    }

    public void g(int i16) {
        yg0.a aVar = this.f423360b;
        if (aVar.f436568a == i16 && aVar.f436569b == i16) {
            return;
        }
        this.f423363e = true;
        f();
        yg0.a aVar2 = this.f423360b;
        aVar2.f436568a = i16;
        aVar2.f436569b = i16;
        View view = this.f423370l;
        view.requestLayout();
        view.invalidate();
    }

    public void h(boolean z16) {
        int i16 = z16 ? 1 : Integer.MAX_VALUE;
        yg0.a aVar = this.f423360b;
        if (aVar.f436568a != i16) {
            aVar.f436568a = i16;
            this.f423363e = true;
            f();
            View view = this.f423370l;
            view.requestLayout();
            view.invalidate();
        }
    }

    public void i(CharSequence charSequence, boolean z16) {
        if (charSequence == null) {
            return;
        }
        CharSequence charSequence2 = this.f423361c;
        if (charSequence2 == null || !charSequence.equals(charSequence2) || z16) {
            this.f423361c = charSequence;
            this.f423363e = true;
            View view = this.f423370l;
            view.requestLayout();
            view.invalidate();
        }
    }

    public void j(g gVar) {
        StaticLayout staticLayout;
        if (gVar == null || (staticLayout = gVar.f423358k) == null) {
            this.f423359a = null;
            return;
        }
        if (this.f423360b == null) {
            yg0.a aVar = new yg0.a();
            aVar.f436568a = gVar.f423349b;
            aVar.f436570c = gVar.f423350c;
            TextPaint textPaint = gVar.f423353f;
            aVar.f436571d = textPaint;
            aVar.f436572e = gVar.f423354g;
            aVar.f436573f = gVar.f423355h;
            aVar.f436574g = gVar.f423356i;
            aVar.f436579l = textPaint.getTextSize();
            aVar.f436580m = gVar.f423353f.getColor();
            aVar.f436582o = gVar.f423357j;
            this.f423360b = aVar;
        }
        f();
        View view = this.f423370l;
        view.setWillNotDraw(false);
        this.f423359a = gVar;
        this.f423362d = staticLayout;
        CharSequence charSequence = gVar.f423352e;
        this.f423361c = charSequence;
        boolean z16 = charSequence instanceof Spannable;
        this.f423366h = z16;
        if (z16) {
            this.f423361c = charSequence;
            if (zg0.b.f444632a == null) {
                zg0.b.f444632a = new zg0.b();
            }
            zg0.b bVar = zg0.b.f444632a;
            Spannable spannable = (Spannable) this.f423361c;
            bVar.getClass();
            Selection.removeSelection(spannable);
            spannable.removeSpan(zg0.b.f444633b);
        }
        if (this.f423361c == null) {
            Object[] objArr = new Object[3];
            objArr[0] = Boolean.valueOf(gVar.f423352e == null);
            objArr[1] = Boolean.valueOf(this.f423359a.f423352e == null);
            boolean z17 = x8.f182599a;
            objArr[2] = new c4();
            m2.e("MicroMsg.StaticTextViewHolder", "text is null, [%b, %b, %s]", objArr);
        }
        view.requestLayout();
        view.invalidate();
    }

    public void k(int i16, float f16) {
        yg0.a aVar;
        Context context = a3.f181960a;
        float fApplyDimension = TypedValue.applyDimension(i16, f16, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        if (fApplyDimension == 0.0f || (aVar = this.f423360b) == null || fApplyDimension == aVar.f436579l) {
            return;
        }
        aVar.f436579l = fApplyDimension;
        this.f423363e = true;
    }
}

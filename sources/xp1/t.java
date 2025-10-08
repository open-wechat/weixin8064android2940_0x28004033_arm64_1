package xp1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class t implements LeadingMarginSpan, h, g {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f425827d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f425828e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f425829f;

    /* renamed from: g, reason: collision with root package name */
    public final int f425830g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f425831h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f425832i;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference f425833m;

    public t(boolean z16, int i16, boolean z17, boolean z18, boolean z19) {
        boolean z26 = false;
        this.f425827d = false;
        this.f425828e = false;
        this.f425829f = false;
        this.f425832i = false;
        this.f425830g = i16;
        if (z17 && z19 && !z18) {
            z26 = true;
        }
        this.f425831h = z26;
        this.f425832i = z16;
        this.f425827d = z18;
        this.f425828e = z19;
        this.f425829f = z17;
    }

    @Override // xp1.g
    public g a() {
        return new t(this.f425832i, this.f425830g, this.f425829f, this.f425827d, this.f425828e);
    }

    public void b(TextView textView, Spannable spannable, MotionEvent motionEvent, t tVar) {
        qp1.a aVarL;
        if (motionEvent.getX() > this.f425830g) {
            m2.e("MicroMsg.TodoSpan", "x > mGapWidth", null);
            return;
        }
        int spanStart = spannable.getSpanStart(tVar);
        int spanEnd = spannable.getSpanEnd(tVar);
        Object[] objArr = new Object[1];
        objArr[0] = this.f425832i ? "true" : "false";
        m2.j("MicroMsg.TodoSpan", "current mIsTodoCheck: %s", objArr);
        spannable.removeSpan(this);
        boolean z16 = !this.f425832i;
        this.f425832i = z16;
        spannable.setSpan(new t(z16, this.f425830g, this.f425829f, this.f425827d, this.f425828e), spanStart, spanEnd, 33);
        WXRTEditText wXRTEditText = (WXRTEditText) textView;
        if (wXRTEditText.getEditTextType() == 0 && (aVarL = vp1.d.q().l(wXRTEditText.getRecyclerItemPosition())) != null && aVarL.b() == 1) {
            ((qp1.l) aVarL).f338724s = tp1.c.a(spannable);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i16, int i17, int i18, int i19, int i26, CharSequence charSequence, int i27, int i28, boolean z16, Layout layout) {
        Spanned spanned = (Spanned) charSequence;
        if (this.f425831h || spanned.getSpanStart(this) != i27) {
            return;
        }
        WeakReference weakReference = this.f425833m;
        Drawable drawableB = weakReference != null ? (Drawable) weakReference.get() : null;
        if (drawableB == null) {
            if (this.f425832i) {
                Context context = a3.f181960a;
                Object obj = u3.j.f369215a;
                drawableB = u3.e.b(context, R.drawable.c1h);
            } else {
                Context context2 = a3.f181960a;
                Object obj2 = u3.j.f369215a;
                drawableB = u3.e.b(context2, R.drawable.c1i);
            }
            this.f425833m = new WeakReference(drawableB);
        }
        if (drawableB == null) {
            return;
        }
        drawableB.setBounds(0, 0, drawableB.getIntrinsicWidth(), drawableB.getIntrinsicHeight());
        canvas.save();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.translate(0.0f, ((((fontMetricsInt.descent + i19) + i19) + fontMetricsInt.ascent) / 2) - (drawableB.getBounds().bottom / 2));
        drawableB.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z16) {
        if (this.f425831h) {
            return 0;
        }
        return this.f425830g;
    }

    @Override // xp1.h
    public Object getValue() {
        return Boolean.TRUE;
    }
}

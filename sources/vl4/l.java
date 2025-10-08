package vl4;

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
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class l implements LeadingMarginSpan, h, g {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f384372d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f384373e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f384374f;

    /* renamed from: g, reason: collision with root package name */
    public final int f384375g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f384376h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f384377i;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference f384378m;

    public l(boolean z16, int i16, boolean z17, boolean z18, boolean z19) {
        boolean z26 = false;
        this.f384372d = false;
        this.f384373e = false;
        this.f384374f = false;
        this.f384377i = false;
        this.f384375g = i16;
        if (z17 && z19 && !z18) {
            z26 = true;
        }
        this.f384376h = z26;
        this.f384377i = z16;
        this.f384372d = z18;
        this.f384373e = z19;
        this.f384374f = z17;
    }

    @Override // vl4.g
    public g a() {
        return new l(this.f384377i, this.f384375g, this.f384374f, this.f384372d, this.f384373e);
    }

    public void b(TextView textView, Spannable spannable, MotionEvent motionEvent, l lVar) {
        pl4.c cVarL;
        if (motionEvent.getX() > this.f384375g) {
            m2.e("MicroMsg.NoteTodoSpan", "x > mGapWidth", null);
            return;
        }
        int spanStart = spannable.getSpanStart(lVar);
        int spanEnd = spannable.getSpanEnd(lVar);
        Object[] objArr = new Object[1];
        objArr[0] = this.f384377i ? "true" : "false";
        m2.j("MicroMsg.NoteTodoSpan", "current mIsTodoCheck: %s", objArr);
        spannable.removeSpan(this);
        boolean z16 = !this.f384377i;
        this.f384377i = z16;
        spannable.setSpan(new l(z16, this.f384375g, this.f384374f, this.f384372d, this.f384373e), spanStart, spanEnd, 33);
        WXRTEditText wXRTEditText = (WXRTEditText) textView;
        if (wXRTEditText.getEditTextType() == 0 && (cVarL = wXRTEditText.getRecyclerHolder().f446194e.l(wXRTEditText.getRecyclerItemPosition())) != null && cVarL.c() == 1) {
            pl4.i iVar = (pl4.i) cVarL;
            iVar.f328407s = rl4.c.b(spannable);
            m2.j("MicroMsg.Note.NoteDataManager", "item content = " + iVar.f328407s, null);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i16, int i17, int i18, int i19, int i26, CharSequence charSequence, int i27, int i28, boolean z16, Layout layout) {
        Spanned spanned = (Spanned) charSequence;
        if (this.f384376h || spanned.getSpanStart(this) != i27) {
            return;
        }
        WeakReference weakReference = this.f384378m;
        Drawable drawableB = weakReference != null ? (Drawable) weakReference.get() : null;
        if (drawableB == null) {
            if (this.f384377i) {
                Context context = a3.f181960a;
                Object obj = u3.j.f369215a;
                drawableB = u3.e.b(context, R.drawable.cc9);
            } else {
                Context context2 = a3.f181960a;
                Object obj2 = u3.j.f369215a;
                drawableB = u3.e.b(context2, R.drawable.cc_);
            }
            this.f384378m = new WeakReference(drawableB);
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
        if (this.f384376h) {
            return 0;
        }
        return this.f384375g;
    }

    @Override // vl4.h
    public Object getValue() {
        return Boolean.TRUE;
    }
}

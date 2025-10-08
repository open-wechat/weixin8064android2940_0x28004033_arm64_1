package com.tencent.mm.plugin.emojicapture.ui.editor;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import gv1.e;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\b\u001f\u0010 B\u001d\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001f\u0010!J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/editor/FontTextView;", "Landroid/view/View;", "", "width", "Loh5/f0;", "setMaxWidth", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "Lgv1/e;", "s", "Lgv1/e;", "getTextDrawer", "()Lgv1/e;", "setTextDrawer", "(Lgv1/e;)V", "textDrawer", "", "t", "Z", "getDrawStroke", "()Z", "setDrawStroke", "(Z)V", "drawStroke", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FontTextView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final String f93199d;

    /* renamed from: e, reason: collision with root package name */
    public final Layout.Alignment f93200e;

    /* renamed from: f, reason: collision with root package name */
    public final float f93201f;

    /* renamed from: g, reason: collision with root package name */
    public final TextPaint f93202g;

    /* renamed from: h, reason: collision with root package name */
    public final TextPaint f93203h;

    /* renamed from: i, reason: collision with root package name */
    public StaticLayout f93204i;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f93205m;

    /* renamed from: n, reason: collision with root package name */
    public final int f93206n;

    /* renamed from: o, reason: collision with root package name */
    public float f93207o;

    /* renamed from: p, reason: collision with root package name */
    public float f93208p;

    /* renamed from: q, reason: collision with root package name */
    public float f93209q;

    /* renamed from: r, reason: collision with root package name */
    public final float f93210r;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public e textDrawer;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public boolean drawStroke;

    public FontTextView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        this.f93200e = alignment;
        this.f93201f = 1.0f;
        TextPaint textPaint = new TextPaint();
        this.f93202g = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.f93203h = textPaint2;
        this.f93205m = "";
        o.d(context);
        float dimension = context.getResources().getDimension(R.dimen.f37157v1);
        this.f93209q = context.getResources().getDimension(R.dimen.f37159v3);
        this.f93210r = context.getResources().getDimension(R.dimen.f37160v4);
        String string = context.getResources().getString(R.string.aqm);
        o.f(string, "getString(...)");
        this.f93199d = string;
        this.f93206n = a.b(context, 2);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(dimension);
        textPaint.setColor(Integer.MAX_VALUE);
        float fB = a.b(context, 1);
        textPaint.setShadowLayer(fB, 0.0f, fB, -16777216);
        textPaint2.setStrokeWidth(context.getResources().getDimension(R.dimen.f37161v5));
        textPaint2.setAntiAlias(true);
        textPaint2.setTextSize(textPaint.getTextSize());
        textPaint2.setStyle(Paint.Style.STROKE);
        this.f93204i = new StaticLayout(this.f93205m, textPaint, getWidth(), alignment, 1.0f, 0.0f, false);
        gv1.a aVar = new gv1.a();
        this.textDrawer = aVar;
        this.f93205m = string;
        aVar.setText(string);
    }

    public final void a(Canvas canvas, int i16, float f16) {
        e eVar;
        if (i16 < 0 || i16 >= this.f93204i.getLineCount()) {
            return;
        }
        float lineLeft = this.f93204i.getLineLeft(i16) + getPaddingLeft();
        float paddingTop = getPaddingTop() + this.f93204i.getLineBaseline(i16) + f16;
        boolean z16 = this.f93204i.getEllipsisCount(i16) > 0;
        StaticLayout staticLayout = this.f93204i;
        int lineStart = z16 ? staticLayout.getLineStart(i16) + this.f93204i.getEllipsisStart(i16) : staticLayout.getLineEnd(i16);
        if (this.drawStroke && (eVar = this.textDrawer) != null) {
            eVar.c(canvas, this.f93204i.getLineStart(i16), lineStart, lineLeft, paddingTop, this.f93203h, z16);
        }
        e eVar2 = this.textDrawer;
        if (eVar2 != null) {
            eVar2.c(canvas, this.f93204i.getLineStart(i16), lineStart, lineLeft, paddingTop, this.f93202g, z16);
        }
    }

    public final void b(CharSequence charSequence, int i16, int i17, boolean z16) {
        if (z16) {
            boolean z17 = charSequence == null || charSequence.length() == 0;
            TextPaint textPaint = this.f93202g;
            if (z17) {
                this.drawStroke = false;
                this.f93205m = this.f93199d;
                textPaint.setColor(Integer.MAX_VALUE);
                float fB = a.b(getContext(), 1);
                textPaint.setShadowLayer(fB, 0.0f, fB, -16777216);
            } else {
                this.drawStroke = true;
                o.d(charSequence);
                this.f93205m = charSequence;
                textPaint.setColor(i16);
                textPaint.clearShadowLayer();
            }
            this.f93203h.setColor(i17);
            e eVar = this.textDrawer;
            if (eVar != null) {
                eVar.setText(this.f93205m);
            }
            e eVar2 = this.textDrawer;
            if (eVar2 != null) {
                eVar2.a();
            }
        }
    }

    public final boolean getDrawStroke() {
        return this.drawStroke;
    }

    public final e getTextDrawer() {
        return this.textDrawer;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        canvas.save();
        canvas.translate(-this.f93207o, 0.0f);
        a(canvas, 0, 0.0f);
        a(canvas, 1, this.f93210r);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        int size = View.MeasureSpec.getSize(i16);
        float f16 = size;
        float f17 = this.f93208p;
        if (f16 > f17) {
            size = (int) f17;
        }
        int i18 = this.f93206n;
        int i19 = i18 * 2;
        int i26 = size - i19;
        StaticLayout staticLayoutBuild = this.f93204i;
        if (i26 >= 0) {
            e eVar = this.textDrawer;
            if (eVar != null) {
                eVar.a();
            }
            CharSequence charSequence = this.f93205m;
            staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f93202g, i26).setAlignment(this.f93200e).setIncludePad(false).setMaxLines(2).setLineSpacing(0.0f, this.f93201f).setEllipsize(TextUtils.TruncateAt.END).build();
            o.f(staticLayoutBuild, "build(...)");
        }
        this.f93204i = staticLayoutBuild;
        float lineBottom = staticLayoutBuild.getLineBottom(0) - this.f93204i.getLineTop(0);
        if (lineBottom > this.f93209q) {
            this.f93209q = lineBottom;
        }
        int paddingBottom = ((int) (this.f93204i.getLineCount() <= 1 ? this.f93209q : (2 * this.f93209q) + this.f93210r)) + getPaddingBottom() + getPaddingTop();
        float lineLeft = this.f93204i.getLineLeft(0);
        float lineRight = this.f93204i.getLineRight(0);
        if (this.f93204i.getLineCount() > 1) {
            if (lineLeft > this.f93204i.getLineLeft(1)) {
                lineLeft = this.f93204i.getLineLeft(1);
            }
            if (lineRight < this.f93204i.getLineRight(1)) {
                lineRight = this.f93204i.getLineRight(1);
            }
        }
        this.f93207o = lineLeft - i18;
        setMeasuredDimension((int) ((lineRight - lineLeft) + i19), paddingBottom);
    }

    public final void setDrawStroke(boolean z16) {
        this.drawStroke = z16;
    }

    public final void setMaxWidth(float f16) {
        this.f93208p = f16;
    }

    public final void setTextDrawer(e eVar) {
        this.textDrawer = eVar;
    }

    public final void setTypeface(Typeface typeface) {
        this.f93202g.setTypeface(typeface);
        this.f93203h.setTypeface(typeface);
    }

    public FontTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}

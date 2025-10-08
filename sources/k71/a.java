package k71;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;

/* loaded from: classes12.dex */
public class a implements h {

    /* renamed from: k, reason: collision with root package name */
    public static int f286710k;

    /* renamed from: l, reason: collision with root package name */
    public static int f286711l;

    /* renamed from: a, reason: collision with root package name */
    public final Context f286712a;

    /* renamed from: b, reason: collision with root package name */
    public int f286713b;

    /* renamed from: c, reason: collision with root package name */
    public int f286714c;

    /* renamed from: d, reason: collision with root package name */
    public StaticLayout f286715d;

    /* renamed from: e, reason: collision with root package name */
    public int f286716e;

    /* renamed from: f, reason: collision with root package name */
    public int f286717f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f286718g;

    /* renamed from: h, reason: collision with root package name */
    public final int f286719h;

    /* renamed from: i, reason: collision with root package name */
    public int f286720i;

    /* renamed from: j, reason: collision with root package name */
    public final float f286721j;

    public a(Context context, SpannableString spannableString, int i16, int i17, float f16, int i18) {
        this.f286720i = -1;
        this.f286712a = context;
        if (i17 > 0) {
            this.f286718g = is4.a.b(context, i17);
        } else {
            this.f286718g = is4.a.b(context, 18);
        }
        this.f286720i = i16;
        this.f286721j = f16;
        this.f286719h = i18;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(this.f286720i);
        textPaint.setTextSize(this.f286718g);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        Math.ceil(fontMetrics.descent - fontMetrics.top);
        StaticLayout staticLayout = new StaticLayout(spannableString, textPaint, ((int) Layout.getDesiredWidth(spannableString, 0, spannableString.length(), textPaint)) + 1, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f286715d = staticLayout;
        this.f286716e = staticLayout.getWidth();
    }

    public void a(Canvas canvas, boolean z16) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (width != f286710k || height != f286711l) {
            f286710k = width;
            f286711l = height;
        }
        canvas.save();
        canvas.translate(this.f286713b, this.f286714c);
        this.f286715d.draw(canvas);
        canvas.restore();
        if (z16) {
            return;
        }
        this.f286713b = (int) (this.f286713b - (3 * this.f286721j));
    }

    public boolean b(h hVar) {
        int i16 = ((a) hVar).f286716e;
        a aVar = (a) hVar;
        if (i16 + aVar.f286713b > f286710k) {
            return true;
        }
        if (this.f286717f < 0) {
            this.f286717f = is4.a.b(this.f286712a, 20);
        }
        float f16 = aVar.f286721j;
        float f17 = this.f286721j;
        if (f16 >= f17) {
            return f16 == f17 && ((float) (f286710k - (aVar.f286713b + aVar.f286716e))) < ((float) this.f286717f);
        }
        float f18 = 3;
        return ((double) (((((float) (aVar.f286713b + aVar.f286716e)) / (f16 * f18)) * f17) * f18)) > ((double) f286710k) - (((double) this.f286717f) * 1.5d);
    }
}

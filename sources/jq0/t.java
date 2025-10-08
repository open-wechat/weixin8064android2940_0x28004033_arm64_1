package jq0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.tencent.maas.base.Rect2;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.moviecomposing.w;
import com.tencent.mm.R;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class t extends s implements w {

    /* renamed from: b, reason: collision with root package name */
    public final Context f282089b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect2 f282090c;

    /* renamed from: d, reason: collision with root package name */
    public final String f282091d;

    /* renamed from: e, reason: collision with root package name */
    public final float f282092e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f282093f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f282094g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f282095h;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f282096i;

    /* renamed from: j, reason: collision with root package name */
    public final Paint f282097j;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f282098k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, r drawerAction) {
        super(drawerAction);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(drawerAction, "drawerAction");
        this.f282089b = context;
        Rect2 rect2 = new Rect2(new Vec2(0.0f, 0.0f), new Vec2(0.0f, 0.0f));
        this.f282090c = rect2;
        this.f282091d = is4.a.r(context, R.string.mtr);
        this.f282092e = js4.m.a(context).getDimension(R.dimen.c_);
        rect2.getOrigin().set(0.08000001f, 0.11f);
        rect2.getSize().set(0.84f, 0.76f);
        this.f282093f = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(is4.a.d(context, R.color.f36319ag3));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(js4.m.a(context).getDimension(R.dimen.f36457bh) + js4.m.a(context).getDimension(R.dimen.f36456bg));
        this.f282096i = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(is4.a.d(context, R.color.f36320ag4));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.BUTT);
        paint2.setStrokeWidth(js4.m.a(context).getDimension(R.dimen.f36457bh));
        this.f282097j = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f282098k = paint3;
    }

    @Override // jq0.s
    public void a() {
    }

    @Override // jq0.s
    public void b(Canvas canvas, int i16, int i17) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        if (this.f282095h && this.f282094g) {
            RectF rectF = this.f282093f;
            if (!rectF.isEmpty()) {
                canvas.drawColor(is4.a.d(this.f282089b, R.color.f36321ag5));
                float f16 = 0.0f;
                while (f16 < canvas.getWidth() + canvas.getHeight()) {
                    canvas.drawLine(0.0f, f16, f16, 0.0f, this.f282097j);
                    f16 += this.f282092e;
                }
                canvas.drawRect(rectF, this.f282098k);
                canvas.drawRect(rectF, this.f282096i);
            }
        }
    }

    @Override // jq0.s
    public void c(boolean z16, int i16, int i17, int i18, int i19) {
        float f16 = i18 - i16;
        float f17 = i19 - i17;
        float f18 = 0.625f * f17;
        RectF rectF = this.f282093f;
        Rect2 rect2 = this.f282090c;
        if (f16 < f18) {
            rectF.set(rect2.getOrigin().f29312x * f16, rect2.getOrigin().f29313y * f17, (rect2.getOrigin().f29312x + rect2.getSize().f29312x) * f16, (rect2.getOrigin().f29313y + rect2.getSize().f29313y) * f17);
        } else {
            rectF.setEmpty();
        }
        Objects.toString(rect2);
        Objects.toString(rectF);
    }
}

package jq0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public final class p extends s {

    /* renamed from: b, reason: collision with root package name */
    public final Paint f282080b;

    /* renamed from: c, reason: collision with root package name */
    public o f282081c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, r drawerAction) throws Resources.NotFoundException {
        super(drawerAction);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(drawerAction, "drawerAction");
        int color = js4.m.a(context).getColor(R.color.f36264ad5, null);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(color);
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setStrokeWidth(js4.m.a(a3.f181960a).getDisplayMetrics().density * 2.0f);
        this.f282080b = paint;
        this.f282081c = o.f282077d;
    }

    @Override // jq0.s
    public void a() {
    }

    @Override // jq0.s
    public void b(Canvas canvas, int i16, int i17) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        if (this.f282081c.ordinal() != 1) {
            return;
        }
        canvas.drawRect(0.0f, 0.0f, i16, i17, this.f282080b);
    }
}

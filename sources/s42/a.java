package s42;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f351762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rect f351763e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f351764f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Rect rect, View view, Context context) {
        super(context);
        this.f351763e = rect;
        this.f351764f = view;
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(3.0f);
        paint.setAntiAlias(true);
        this.f351762d = paint;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        Rect rect = this.f351763e;
        int i16 = rect.left;
        View view = this.f351764f;
        canvas.drawRect(new Rect(i16 - ((ViewGroup) view).getLeft(), rect.top - ((ViewGroup) view).getTop(), rect.right - ((ViewGroup) view).getLeft(), rect.bottom - ((ViewGroup) view).getTop()), this.f351762d);
    }
}

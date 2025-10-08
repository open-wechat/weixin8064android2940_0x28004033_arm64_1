package com.tencent.mm.plugin.recordvideo.plugin.progress;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/progress/HorizontalSubProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "style", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class HorizontalSubProgressBar extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f146643d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f146644e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f146645f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalSubProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        int color = Color.parseColor("#FA9D3B");
        int color2 = Color.parseColor("#ffffff");
        int color3 = Color.parseColor("#FA5151");
        Paint paint = new Paint();
        this.f146643d = paint;
        Paint paint2 = new Paint();
        this.f146644e = paint2;
        Paint paint3 = new Paint();
        this.f146645f = new ArrayList();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(color);
        paint.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(color2);
        paint2.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(color3);
        paint3.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        ArrayList arrayList = this.f146645f;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            ((Number) next).floatValue();
            arrayList.size();
            Object obj = arrayList.get(i16);
            o.f(obj, "get(...)");
            float width = getWidth() * ((Number) obj).floatValue();
            float f16 = 100;
            canvas.drawRect(new RectF(i16 == 0 ? 0.0f : (((Number) arrayList.get(i16 - 1)).floatValue() * getWidth()) / f16, 0.0f, width / f16, getHeight()), this.f146643d);
            if (i16 != arrayList.size() - 1) {
                Object obj2 = arrayList.get(i16);
                o.f(obj2, "get(...)");
                float width2 = (getWidth() * ((Number) obj2).floatValue()) / f16;
                canvas.drawRect(new RectF(width2 - (getWidth() * 0.0053f), 0.0f, width2, getHeight()), this.f146644e);
            }
            i16 = i17;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalSubProgressBar(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        int color = Color.parseColor("#FA9D3B");
        int color2 = Color.parseColor("#ffffff");
        int color3 = Color.parseColor("#FA5151");
        Paint paint = new Paint();
        this.f146643d = paint;
        Paint paint2 = new Paint();
        this.f146644e = paint2;
        Paint paint3 = new Paint();
        this.f146645f = new ArrayList();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(color);
        paint.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(color2);
        paint2.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(color3);
        paint3.setAntiAlias(true);
    }
}

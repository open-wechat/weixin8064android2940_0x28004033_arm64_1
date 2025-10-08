package com.tencent.mm.view.item;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import is4.a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/view/item/FloatLayerItem;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "compose-image-query_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FloatLayerItem extends View {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f200256d;

    public FloatLayerItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f200256d = new ArrayList();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        Paint paint = new Paint();
        float f16 = width;
        float f17 = height;
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, f16, f17, null, 31);
        paint.setColor(a.d(getContext(), R.color.UN_BW_0_Alpha_0_3));
        canvas.drawRect(0.0f, 0.0f, f16, f17, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        for (RectF rectF : this.f200256d) {
            m2.j("MicroMsg.FloatLayerItem", "onDraw, " + height + ", " + width + ", " + rectF.left + ", " + rectF.right + ',' + rectF.bottom + ", " + rectF.top, null);
            canvas.drawRect(rectF, paint);
        }
        paint.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    public FloatLayerItem(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f200256d = new ArrayList();
    }
}

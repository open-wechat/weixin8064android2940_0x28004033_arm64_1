package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/LiveEntryBreathAnimView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class LiveEntryBreathAnimView extends View {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveEntryBreathAnimView(Context context, AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36490c9);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36511cs);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36490c9);
        Paint paint = new Paint();
        paint.setColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f35338i));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveEntryBreathAnimView(Context context, AttributeSet attrs, int i16) throws Resources.NotFoundException {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36490c9);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36511cs);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36490c9);
        Paint paint = new Paint();
        paint.setColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f35338i));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
    }
}

package com.tencent.mm.plugin.brandservice.ui.profile;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/profile/BizDragHeaderView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class BizDragHeaderView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Path f88642d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f88643e;

    /* renamed from: f, reason: collision with root package name */
    public final int f88644f;

    /* renamed from: g, reason: collision with root package name */
    public final int f88645g;

    /* renamed from: h, reason: collision with root package name */
    public final int f88646h;

    public BizDragHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f88642d = new Path();
        RectF rectF = new RectF();
        this.f88643e = rectF;
        this.f88644f = a(8);
        int iA = a(40);
        this.f88645g = iA;
        int iA2 = a(4);
        this.f88646h = getContext().getResources().getColor(R.color.BW_0_Alpha_0_1);
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = iA;
        rectF.bottom = iA2;
    }

    public final int a(int i16) {
        return a.b(getContext(), i16);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        Path path = this.f88642d;
        path.reset();
        int i16 = this.f88644f;
        path.addRoundRect(this.f88643e, i16, i16, Path.Direction.CW);
        canvas.clipPath(path);
        canvas.drawColor(this.f88646h);
    }

    public BizDragHeaderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f88642d = new Path();
        RectF rectF = new RectF();
        this.f88643e = rectF;
        this.f88644f = a(8);
        int iA = a(40);
        this.f88645g = iA;
        int iA2 = a(4);
        this.f88646h = getContext().getResources().getColor(R.color.BW_0_Alpha_0_1);
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = iA;
        rectF.bottom = iA2;
    }
}

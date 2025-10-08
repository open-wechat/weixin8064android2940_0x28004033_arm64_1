package eo3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.model.ScanPoint;
import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes13.dex */
public final class k implements e {

    /* renamed from: a, reason: collision with root package name */
    public final f f222510a;

    /* renamed from: b, reason: collision with root package name */
    public float f222511b;

    /* renamed from: c, reason: collision with root package name */
    public final ValueAnimator f222512c;

    /* renamed from: d, reason: collision with root package name */
    public final ValueAnimator f222513d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f222514e;

    /* renamed from: f, reason: collision with root package name */
    public AnimatorSet f222515f;

    /* renamed from: g, reason: collision with root package name */
    public final i f222516g;

    /* renamed from: h, reason: collision with root package name */
    public d f222517h;

    /* renamed from: i, reason: collision with root package name */
    public int f222518i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f222519j;

    /* renamed from: k, reason: collision with root package name */
    public int f222520k;

    /* renamed from: l, reason: collision with root package name */
    public int f222521l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f222522m;

    /* renamed from: n, reason: collision with root package name */
    public long f222523n;

    public k(Context context, f dotsView) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dotsView, "dotsView");
        this.f222510a = dotsView;
        float dimension = context.getResources().getDimension(R.dimen.a9c);
        this.f222511b = dimension;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, dimension);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new j(this));
        this.f222512c = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(-1.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new h(this));
        this.f222513d = valueAnimatorOfFloat2;
        Paint paint = new Paint();
        paint.setColor(context.getResources().getColor(R.color.f35393an));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.f222514e = paint;
        this.f222516g = new i(this);
        this.f222519j = new ArrayList();
        this.f222523n = 700L;
    }

    public void a(int i16, int i17, boolean z16) {
        boolean z17 = ((this.f222520k == i16 && this.f222521l == i17 && !z16) || i16 == 0 || i17 == 0) ? false : true;
        this.f222520k = i16;
        this.f222521l = i17;
        if (z17) {
            int i18 = this.f222518i;
            for (int i19 = 0; i19 < i18; i19++) {
                ArrayList arrayList = this.f222519j;
                ScanPoint scanPoint = (ScanPoint) n0.Y(arrayList, i19);
                if (scanPoint == null) {
                    scanPoint = new ScanPoint();
                    arrayList.add(scanPoint);
                }
                scanPoint.setX(i16 * scanPoint.getXFactor());
                scanPoint.setY(i17 * scanPoint.getYFactor());
                scanPoint.getX();
                scanPoint.getY();
            }
        }
    }
}

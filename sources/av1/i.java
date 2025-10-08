package av1;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class i implements vu1.e {

    /* renamed from: a, reason: collision with root package name */
    public final vu1.f f9555a;

    /* renamed from: b, reason: collision with root package name */
    public final ik3.e f9556b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f9557c;

    /* renamed from: d, reason: collision with root package name */
    public final Path f9558d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f9559e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f9560f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9561g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f9562h;

    /* renamed from: i, reason: collision with root package name */
    public float f9563i;

    /* renamed from: j, reason: collision with root package name */
    public float f9564j;

    /* renamed from: k, reason: collision with root package name */
    public float f9565k;

    /* renamed from: l, reason: collision with root package name */
    public final float f9566l;

    /* renamed from: m, reason: collision with root package name */
    public final float f9567m;

    /* renamed from: n, reason: collision with root package name */
    public final float f9568n;

    /* renamed from: o, reason: collision with root package name */
    public final float[] f9569o;

    /* JADX WARN: Multi-variable type inference failed */
    public i(vu1.f view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f9555a = view;
        ik3.e eVar = new ik3.e();
        this.f9556b = eVar;
        this.f9557c = new RectF();
        this.f9558d = new Path();
        this.f9559e = new Rect();
        Paint paint = new Paint();
        this.f9560f = paint;
        this.f9562h = true;
        this.f9563i = 1.0f;
        this.f9564j = 2.0f;
        this.f9565k = 0.25f;
        this.f9569o = new float[2];
        Resources resources = ((View) view).getContext().getResources();
        eVar.f270605q = this.f9564j;
        eVar.f270606r = this.f9565k;
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(resources.getDimension(R.dimen.f37151uv));
        paint.setStyle(Paint.Style.FILL);
        this.f9566l = resources.getDimension(R.dimen.f37151uv);
        this.f9567m = resources.getDimension(R.dimen.f37149ut);
        this.f9568n = resources.getDimension(R.dimen.f37150uu);
    }

    public final void a() {
        ik3.e eVar = this.f9556b;
        eVar.f270595g.reset();
        Matrix matrix = eVar.f270595g;
        Rect rect = this.f9559e;
        matrix.postTranslate((-rect.width()) / 2.0f, (-rect.height()) / 2.0f);
        RectF rectF = this.f9557c;
        if (!rectF.isEmpty() && !rect.isEmpty()) {
            float fWidth = rectF.width() / Math.max(rect.width(), rect.height());
            this.f9563i = fWidth;
            float f16 = 0.5f * fWidth;
            float f17 = 2.0f * fWidth;
            this.f9564j = f17;
            float f18 = fWidth * 0.25f;
            this.f9565k = f18;
            eVar.f270605q = f17;
            eVar.f270606r = f18;
            eVar.f270595g.postScale(f16, f16);
        }
        float f19 = 2;
        eVar.f270595g.postTranslate((rectF.left + rectF.right) / f19, (rectF.top + rectF.bottom) / f19);
    }
}

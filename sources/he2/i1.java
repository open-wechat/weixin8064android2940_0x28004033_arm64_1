package he2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f260821a;

    /* renamed from: b, reason: collision with root package name */
    public final String f260822b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f260823c;

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f260824d;

    /* renamed from: e, reason: collision with root package name */
    public long f260825e;

    /* renamed from: f, reason: collision with root package name */
    public long f260826f;

    /* renamed from: g, reason: collision with root package name */
    public final int f260827g;

    public i1(View container) {
        kotlin.jvm.internal.o.g(container, "container");
        this.f260821a = container;
        this.f260822b = "LightStarProxy";
        oh5.h.a(new g1(this));
        oh5.h.a(h1.f260818d);
        this.f260827g = 1000;
    }

    public final void a(Canvas canvas, float f16, float f17, float f18, float f19) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(f16, f17);
        float f26 = this.f260827g;
        float f27 = (this.f260825e - f19) % f26;
        if (f27 < 0.0f) {
            f27 = 0.0f;
        }
        float f28 = f27 / f26;
        if (f28 > 0.0f) {
            canvas.save();
            if (f28 < 0.5f) {
                float f29 = f18 * (f28 / 0.5f);
                kotlin.jvm.internal.o.d(this.f260824d);
                kotlin.jvm.internal.o.d(this.f260824d);
                matrix.preScale(f29, f29, r4.getWidth() / 2.0f, r5.getHeight() / 2.0f);
            } else {
                float f36 = f18 - ((int) (((f28 - 0.5f) / 0.5f) * f18));
                kotlin.jvm.internal.o.d(this.f260824d);
                kotlin.jvm.internal.o.d(this.f260824d);
                matrix.preScale(f36, f36, r4.getWidth() / 2.0f, r5.getHeight() / 2.0f);
            }
            Bitmap bitmap = this.f260824d;
            kotlin.jvm.internal.o.d(bitmap);
            canvas.drawBitmap(bitmap, matrix, null);
            canvas.restore();
        }
    }

    public final void b(int i16) {
        m2.j(this.f260822b, "stop source:" + i16 + '!', null);
        this.f260823c = false;
        View view = this.f260821a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/LightStarProxy", "stop", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/LightStarProxy", "stop", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

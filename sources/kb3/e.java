package kb3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class e extends m2 {

    /* renamed from: d */
    public final Context f288189d;

    /* renamed from: e */
    public final Paint f288190e;

    /* renamed from: f */
    public final float f288191f;

    /* renamed from: g */
    public final float f288192g;

    /* renamed from: h */
    public final float f288193h;

    /* renamed from: i */
    public final Drawable f288194i;

    /* renamed from: m */
    public final int f288195m;

    /* renamed from: n */
    public long f288196n;

    /* renamed from: o */
    public long f288197o;

    /* renamed from: p */
    public d f288198p;

    public e(Context context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        this.f288189d = context;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.a1);
        Paint paint = new Paint(1);
        this.f288190e = paint;
        this.f288197o = 1000L;
        paint.setColor(-1);
        paint.setTextSize(dimensionPixelSize);
        this.f288191f = paint.measureText("00:00");
        this.f288193h = paint.getFontMetrics().top;
        this.f288192g = paint.getFontMetrics().bottom - paint.getFontMetrics().top;
        Drawable drawable = context.getDrawable(R.drawable.ar3);
        kotlin.jvm.internal.o.d(drawable);
        this.f288194i = drawable;
        int iB = is4.a.b(context, 2);
        this.f288195m = iB;
        drawable.setBounds(0, 0, iB, iB);
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        d dVar = this.f288198p;
        if (dVar == null) {
            return;
        }
        float width = parent.getWidth() / 2;
        float f16 = this.f288191f;
        int iB = fi5.d.b((width + f16) / dVar.f288185c);
        long jB = this.f288196n - fi5.d.b((parent.getWidth() / 2) / dVar.f288185c);
        long j16 = this.f288196n;
        long j17 = iB;
        long j18 = j16 - j17;
        if (j18 < 0) {
            j18 = 0;
        }
        long j19 = j16 + j17;
        long j26 = this.f288197o;
        if (j19 > j26) {
            j19 = j26;
        }
        long j27 = dVar.f288184b;
        long j28 = j18 / j27;
        long j29 = j19 / j27;
        if (j28 > j29) {
            return;
        }
        while (true) {
            long j36 = dVar.f288184b * j28;
            float f17 = (j36 - jB) * dVar.f288185c;
            if (j28 % 2 == 1) {
                int i16 = (int) f17;
                int i17 = this.f288195m;
                int i18 = i16 - (i17 / 2);
                float f18 = this.f288192g;
                int i19 = (((int) f18) - i17) / 2;
                int i26 = i16 + (i17 / 2);
                int i27 = (((int) f18) + i17) / 2;
                Drawable drawable = this.f288194i;
                drawable.setBounds(i18, i19, i26, i27);
                drawable.draw(c16);
            } else {
                c16.drawText(cn5.b.a(j36, "mm:ss", true), f17 - (f16 / 2), -this.f288193h, this.f288190e);
            }
            if (j28 == j29) {
                return;
            } else {
                j28++;
            }
        }
    }
}

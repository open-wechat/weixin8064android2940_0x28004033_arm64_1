package kb3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class a0 extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f288159d;

    /* renamed from: e, reason: collision with root package name */
    public int f288160e;

    /* renamed from: f, reason: collision with root package name */
    public final int f288161f;

    /* renamed from: g, reason: collision with root package name */
    public final List f288162g;

    /* renamed from: h, reason: collision with root package name */
    public final int f288163h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f288164i;

    /* renamed from: m, reason: collision with root package name */
    public final BitmapDrawable f288165m;

    /* renamed from: n, reason: collision with root package name */
    public final Drawable f288166n;

    /* renamed from: o, reason: collision with root package name */
    public final PorterDuffColorFilter f288167o;

    /* renamed from: p, reason: collision with root package name */
    public final PorterDuffColorFilter f288168p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f288169q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f288170r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f288171s;

    public a0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f288159d = context;
        int iB = is4.a.b(context, 22);
        this.f288161f = iB;
        this.f288162g = new ArrayList();
        this.f288163h = is4.a.b(context, 16);
        int iB2 = is4.a.b(context, 3);
        this.f288164i = new Rect();
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), com.tencent.mm.sdk.platformtools.x.Y(R.raw.icons_filled_transform, context.getResources().getDisplayMetrics().density));
        this.f288165m = bitmapDrawable;
        Object obj = u3.j.f369215a;
        Drawable drawableB = u3.e.b(context, R.drawable.asg);
        kotlin.jvm.internal.o.d(drawableB);
        this.f288166n = drawableB;
        this.f288167o = new PorterDuffColorFilter(u3.f.a(context, R.color.f35367a7), PorterDuff.Mode.SRC_ATOP);
        this.f288168p = new PorterDuffColorFilter(u3.f.a(context, R.color.BW_50), PorterDuff.Mode.SRC_ATOP);
        this.f288169q = new LinkedList();
        this.f288170r = true;
        this.f288171s = true;
        drawableB.setBounds(0, 0, iB, iB);
        int i16 = iB - iB2;
        bitmapDrawable.setBounds(iB2, iB2, i16, i16);
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas canvas, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        if (this.f288170r && (!xa3.b.f421870f.isEmpty())) {
            c2 adapter = parent.getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.mv.ui.widget.MvTracksAdapter");
            int size = ((o) adapter).f288237e.getTracks().size();
            this.f288160e = 0;
            int childCount = parent.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = parent.getChildAt(i16);
                int iT0 = parent.t0(childAt) - 1;
                Rect rect = this.f288164i;
                parent.x0(childAt, rect);
                if (!this.f288171s && iT0 == size - 1) {
                    return;
                }
                if (iT0 >= 0 && iT0 < size) {
                    int top = childAt.getTop() + childAt.getBottom();
                    int i17 = this.f288161f;
                    float right = (rect.right + childAt.getRight()) / 2;
                    float f16 = i17;
                    float f17 = right - (f16 / 2.0f);
                    float f18 = f16 + f17;
                    canvas.save();
                    canvas.translate(f17, (top - i17) / 2.0f);
                    this.f288166n.draw(canvas);
                    boolean zContains = this.f288169q.contains(Integer.valueOf(iT0));
                    BitmapDrawable bitmapDrawable = this.f288165m;
                    bitmapDrawable.setColorFilter(zContains ? this.f288167o : this.f288168p);
                    bitmapDrawable.draw(canvas);
                    canvas.restore();
                    int i18 = this.f288160e;
                    ArrayList arrayList = (ArrayList) this.f288162g;
                    int size2 = arrayList.size();
                    int i19 = this.f288163h;
                    if (i18 < size2) {
                        z zVar = (z) arrayList.get(this.f288160e);
                        float f19 = i19;
                        zVar.f288259a = iT0;
                        zVar.f288260b = f17 - f19;
                        zVar.f288261c = f18 + f19;
                    } else {
                        float f26 = i19;
                        arrayList.add(new z(this, iT0, f17 - f26, f18 + f26));
                    }
                    this.f288160e++;
                }
            }
        }
    }
}

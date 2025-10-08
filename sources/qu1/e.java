package qu1;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class e extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f340191d;

    /* renamed from: e, reason: collision with root package name */
    public final int f340192e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f340193f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f340194g;

    /* renamed from: h, reason: collision with root package name */
    public final float f340195h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f340196i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f340197m;

    /* renamed from: n, reason: collision with root package name */
    public final int f340198n;

    public e(RecyclerView recyclerView, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f340191d = recyclerView;
        this.f340192e = i16;
        this.f340193f = z16;
        Paint paint = new Paint(1);
        this.f340194g = paint;
        float fA = s65.x.a(recyclerView.getContext(), 2.0f);
        this.f340195h = fA;
        this.f340198n = s65.x.a(recyclerView.getContext(), 4.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fA);
        paint.setPathEffect(new DashPathEffect(new float[]{fA, fA}, 1.0f));
        Context context = recyclerView.getContext();
        Object obj = u3.j.f369215a;
        paint.setColor(u3.f.a(context, R.color.BW_0_Alpha_0_1));
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        int i16 = this.f340192e;
        int i17 = iT0 % i16;
        boolean z16 = this.f340193f;
        int i18 = this.f340198n;
        if (z16) {
            outRect.left = i18 - ((i17 * i18) / i16);
            outRect.right = ((i17 + 1) * i18) / i16;
            if (iT0 < i16) {
                outRect.top = i18;
            }
            outRect.bottom = i18;
            return;
        }
        outRect.left = (i17 * i18) / i16;
        outRect.right = i18 - (((i17 + 1) * i18) / i16);
        if (iT0 >= i16) {
            outRect.top = i18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    @Override // androidx.recyclerview.widget.m2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(android.graphics.Canvas r10, androidx.recyclerview.widget.RecyclerView r11, androidx.recyclerview.widget.e3 r12) {
        /*
            r9 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.o.g(r12, r0)
            boolean r12 = r9.f340196i
            if (r12 != 0) goto L15
            return
        L15:
            r12 = 13
            float r12 = (float) r12
            float r0 = r9.f340195h
            float r0 = r0 * r12
            int r12 = r11.getChildCount()
            r1 = 0
            ji5.k r12 = ji5.p.l(r1, r12)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r12 = r12.iterator()
        L2d:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L44
            r3 = r12
            ph5.x0 r3 = (ph5.x0) r3
            int r3 = r3.b()
            android.view.View r3 = r11.getChildAt(r3)
            if (r3 == 0) goto L2d
            r2.add(r3)
            goto L2d
        L44:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r2 = r2.iterator()
        L4d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L80
            java.lang.Object r3 = r2.next()
            r4 = r3
            android.view.View r4 = (android.view.View) r4
            int r4 = r11.t0(r4)
            boolean r5 = r9.f340197m
            r6 = 1
            if (r5 != 0) goto L72
            androidx.recyclerview.widget.c2 r5 = r11.getAdapter()
            kotlin.jvm.internal.o.d(r5)
            int r5 = r5.getItemCount()
            int r5 = r5 - r6
            if (r4 != r5) goto L72
            goto L79
        L72:
            int r5 = r9.f340192e
            int r4 = r4 % r5
            int r5 = r5 - r6
            if (r4 >= r5) goto L79
            goto L7a
        L79:
            r6 = r1
        L7a:
            if (r6 == 0) goto L4d
            r12.add(r3)
            goto L4d
        L80:
            java.util.Iterator r11 = r12.iterator()
        L84:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lb8
            java.lang.Object r12 = r11.next()
            android.view.View r12 = (android.view.View) r12
            int r1 = r12.getRight()
            float r1 = (float) r1
            int r2 = r9.f340198n
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r6 = r1 + r2
            int r1 = r12.getBottom()
            int r12 = r12.getHeight()
            r2 = 2
            int r12 = r12 / r2
            int r1 = r1 - r12
            float r12 = (float) r1
            float r1 = (float) r2
            float r1 = r0 / r1
            float r5 = r12 - r1
            float r7 = r5 + r0
            android.graphics.Paint r8 = r9.f340194g
            r3 = r10
            r4 = r6
            r3.drawLine(r4, r5, r6, r7, r8)
            goto L84
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qu1.e.g(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.e3):void");
    }

    public final void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFreeSortingItemDec", "switchToFixedMode: ", null);
        this.f340196i = false;
        this.f340191d.C0();
    }
}

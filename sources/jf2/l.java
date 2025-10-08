package jf2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.member.mine.FinderMemberCardListContract$FinderMemberCardListLoader;
import com.tencent.mm.sdk.platformtools.a3;
import sf2.e3;

/* loaded from: classes2.dex */
public final class l extends m2 {

    /* renamed from: d */
    public final Rect f279631d;

    /* renamed from: e */
    public final Paint f279632e;

    /* renamed from: f */
    public final String f279633f;

    /* renamed from: g */
    public final String f279634g;

    /* renamed from: h */
    public final int f279635h;

    /* renamed from: i */
    public final int f279636i;

    /* renamed from: m */
    public final /* synthetic */ p f279637m;

    public l(p pVar) {
        this.f279637m = pVar;
        Rect rect = new Rect();
        this.f279631d = rect;
        Paint paint = new Paint();
        this.f279632e = paint;
        String strR = is4.a.r(a3.f181960a, R.string.lra);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        this.f279633f = strR;
        String strR2 = is4.a.r(a3.f181960a, R.string.lrh);
        kotlin.jvm.internal.o.f(strR2, "getString(...)");
        this.f279634g = strR2;
        paint.setColor(a3.a(R.color.FG_0));
        paint.setTextSize(is4.a.b(a3.f181960a, 15));
        paint.setAntiAlias(true);
        paint.getTextBounds(strR, 0, 1, rect);
        this.f279635h = is4.a.f(a3.f181960a, R.dimen.cz) + rect.height();
        this.f279636i = is4.a.f(a3.f181960a, R.dimen.dv) + (rect.height() / 2);
    }

    @Override // androidx.recyclerview.widget.m2
    public void d(Rect outRect, int i16, RecyclerView parent) {
        e3 e3Var;
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(parent, "parent");
        p pVar = this.f279637m;
        FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader = pVar.f279642b.f279627d;
        if (finderMemberCardListContract$FinderMemberCardListLoader.f114234e) {
            if (i16 > 0) {
                Object obj = finderMemberCardListContract$FinderMemberCardListLoader.getDataListJustForAdapter().get(i16 - 1);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderMemberCardData");
                e3Var = (e3) obj;
            } else {
                e3Var = null;
            }
            Object obj2 = pVar.f279642b.f279627d.getDataListJustForAdapter().get(i16);
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderMemberCardData");
            e3 e3Var2 = (e3) obj2;
            if (e3Var == null || (!e3Var.a() && e3Var2.a())) {
                outRect.top = this.f279635h;
            }
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas c16, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        e3 e3Var;
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        p pVar = this.f279637m;
        if (pVar.f279642b.f279627d.f114234e) {
            int childCount = parent.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = parent.getChildAt(i16);
                int iT0 = parent.t0(childAt);
                Object obj = pVar.f279642b.f279627d.getDataListJustForAdapter().get(iT0);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderMemberCardData");
                e3 e3Var2 = (e3) obj;
                if (iT0 > 0) {
                    Object obj2 = pVar.f279642b.f279627d.getDataListJustForAdapter().get(iT0 - 1);
                    kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderMemberCardData");
                    e3Var = (e3) obj2;
                } else {
                    e3Var = null;
                }
                if (e3Var == null || (!e3Var.a() && e3Var2.a())) {
                    kotlin.jvm.internal.o.d(childAt);
                    String str = e3Var2.a() ? this.f279633f : this.f279634g;
                    Paint paint = this.f279632e;
                    paint.getTextBounds(str, 0, 1, this.f279631d);
                    Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                    float f16 = fontMetrics.bottom;
                    c16.drawText(str, childAt.getPaddingLeft(), (childAt.getTop() + (((f16 - fontMetrics.top) / 2) - f16)) - this.f279636i, paint);
                    if (e3Var2.a()) {
                        return;
                    }
                }
            }
        }
    }
}

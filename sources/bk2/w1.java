package bk2;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.replay.widget.FinderLiveReplaySeekbar;
import pp2.qa;
import tw4.d5;
import yc2.f3;

/* loaded from: classes3.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f16805d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(y1 y1Var) {
        super(1);
        this.f16805d = y1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ek2.v vVar = (ek2.v) obj;
        if (vVar != null) {
            qa qaVar = (qa) bv4.n0.c(qa.class);
            f3[] f3VarArr = f3.f433863d;
            String string = yc2.x0.b(yc2.x0.f434680a, null, 1, null).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((yc2.h0) qaVar).sd("watch_live_point_click", string);
            y1 y1Var = this.f16805d;
            View fragmentView = y1Var.f16814q.getFragmentView();
            ek2.h hVar = fragmentView instanceof ek2.h ? (ek2.h) fragmentView : null;
            if (hVar != null) {
                hVar.setFragment(vVar.f221937b);
            }
            FinderLiveReplaySeekbar finderLiveReplaySeekbar = y1Var.f16814q;
            finderLiveReplaySeekbar.getClass();
            tb2.e eVar = xj2.k1.f424159r.a().f424164c;
            boolean z16 = eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).D1;
            d5 d5Var = finderLiveReplaySeekbar.f118034q;
            if (d5Var != null && !z16) {
                View contentView = d5Var.getContentView();
                if (contentView != null) {
                    contentView.measure(0, 0);
                }
                Drawable drawable = vVar.f221938c;
                float intrinsicWidth = drawable.getBounds().left + (drawable.getIntrinsicWidth() / 2.0f);
                kotlin.jvm.internal.o.d(finderLiveReplaySeekbar.f118034q);
                int measuredWidth = (int) (intrinsicWidth - (r6.getContentView().getMeasuredWidth() / 2));
                int height = finderLiveReplaySeekbar.getHeight();
                kotlin.jvm.internal.o.d(finderLiveReplaySeekbar.f118034q);
                int i16 = (int) (-(height + r2.getContentView().getMeasuredHeight() + finderLiveReplaySeekbar.getContext().getResources().getDimension(R.dimen.f36526d7)));
                d5 d5Var2 = finderLiveReplaySeekbar.f118034q;
                if (d5Var2 != null) {
                    d5Var2.showAsDropDown(finderLiveReplaySeekbar, measuredWidth, i16);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

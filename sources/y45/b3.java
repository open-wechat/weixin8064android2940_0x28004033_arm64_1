package y45;

import android.view.View;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes12.dex */
public class b3 extends j25.b implements tw4.d {

    /* renamed from: a */
    public int f429776a = 0;

    /* renamed from: b */
    public int f429777b = 0;

    /* renamed from: c */
    public int f429778c = 0;

    /* renamed from: d */
    public final /* synthetic */ SwipeBackLayout f429779d;

    public b3(SwipeBackLayout swipeBackLayout, r2 r2Var) {
        this.f429779d = swipeBackLayout;
    }

    @Override // j25.b
    public void a(View view, int i16, int i17, int i18, int i19) {
        SwipeBackLayout swipeBackLayout = this.f429779d;
        if (!swipeBackLayout.f198042t) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SwipeBackLayout", "[onViewPositionChanged] mHasTranslucent is false", null);
            return;
        }
        swipeBackLayout.f198036n = Math.abs(i16 / ((swipeBackLayout.f198034i.getWidth() + swipeBackLayout.f198037o.getIntrinsicWidth()) + 10));
        swipeBackLayout.f198031f = i16;
        swipeBackLayout.f198032g = i17;
        swipeBackLayout.getClass();
        swipeBackLayout.invalidate();
        v2 v2Var = swipeBackLayout.f198047y;
        if (v2Var != null) {
            v2Var.E(i16, i17, i18, i19, swipeBackLayout.f198036n);
        }
        t2 t2Var = swipeBackLayout.A;
        if (t2Var != null) {
            t2Var.b(i16, i17, i18, i19, swipeBackLayout.f198036n);
        }
        float f16 = swipeBackLayout.f198036n;
        float f17 = swipeBackLayout.f198036n;
        boolean z16 = swipeBackLayout.f198043u;
        boolean z17 = swipeBackLayout.f198042t;
        int i26 = swipeBackLayout.f198035m.f276461a;
        swipeBackLayout.f198034i.getTranslationZ();
        float f18 = swipeBackLayout.f198038p;
        if (Float.compare(swipeBackLayout.f198036n, 0.99f) >= 0 && !swipeBackLayout.f198043u) {
            swipeBackLayout.f198043u = true;
            com.tencent.mm.sdk.platformtools.f4.f182064b.f182065a.d(new w2(this));
        } else if (Float.compare(swipeBackLayout.f198036n, 1.0E-5f) <= 0) {
            swipeBackLayout.f198044v = false;
            if (this.f429778c != 1) {
                t2 t2Var2 = swipeBackLayout.A;
                if (t2Var2 != null) {
                    t2Var2.c();
                }
                if (swipeBackLayout.C) {
                    swipeBackLayout.post(new s2(swipeBackLayout));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SwipeBackLayout", "[onViewPositionChanged] mScrollPercent:%s mHasCallPopOut:%s currentDragState:%s", Float.valueOf(swipeBackLayout.f198036n), Boolean.valueOf(swipeBackLayout.f198043u), Integer.valueOf(this.f429778c));
        }
        if (swipeBackLayout.B) {
            p2.b(swipeBackLayout.f198036n);
        } else if (swipeBackLayout.f198035m.f276461a == 1) {
            p2.b(swipeBackLayout.f198036n);
        }
    }

    @Override // tw4.d
    public void onComplete(boolean z16) {
        com.tencent.mm.sdk.platformtools.x3.h(new a3(this, z16));
    }
}

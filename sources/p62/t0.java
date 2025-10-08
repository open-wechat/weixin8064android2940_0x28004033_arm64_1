package p62;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import qb2.be;

/* loaded from: classes3.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f325136d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(p1 p1Var) {
        super(3);
        this.f325136d = p1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        int[] iArr;
        com.tencent.mm.plugin.finder.live.widget.u5 u5Var;
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        be musicItem = (be) obj3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        p1 p1Var = this.f325136d;
        k0 k0Var = p1Var.f325035h;
        if (k0Var == null || (u5Var = ((q1) k0Var).f325072i) == null || (iArr = u5Var.f113279p1) == null) {
            iArr = new int[2];
        }
        if (iArr[0] == 0 || iArr[1] == 0) {
            view.getLocationOnScreen(iArr);
        }
        k0 k0Var2 = p1Var.f325035h;
        if (k0Var2 != null) {
            int i16 = iArr[0];
            int i17 = iArr[1];
            com.tencent.mm.plugin.finder.live.widget.u5 u5Var2 = ((q1) k0Var2).f325072i;
            if (u5Var2 != null) {
                o55.r rVar = u5Var2.f113277l1;
                rVar.a();
                rVar.h(view, new com.tencent.mm.plugin.finder.live.widget.s5(u5Var2), new com.tencent.mm.plugin.finder.live.widget.t5(u5Var2, musicItem, iIntValue), i16, i17);
                rVar.k(R.drawable.c5k);
                rVar.T = true;
                rVar.S = R.color.BW_100_Alpha_0_8;
            }
        }
        return oh5.f0.f319900a;
    }
}

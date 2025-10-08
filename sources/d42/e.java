package d42;

import ah0.v;
import android.content.res.Resources;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.r0;
import com.tencent.mm.plugin.finder.view.FinderCountDownTextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r1;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.bj2;

/* loaded from: classes2.dex */
public final class e extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f208082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bj2 f208083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f208084f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, bj2 bj2Var, long j16) {
        super(1);
        this.f208082d = gVar;
        this.f208083e = bj2Var;
        this.f208084f = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        g gVar = this.f208082d;
        gVar.getClass();
        long j16 = this.f208084f;
        m2.j(gVar.f101243r, "unlockSuccess ".concat(v.t(j16)), null);
        r0 r0Var = gVar.f101373g;
        l lVar = r0Var instanceof l ? (l) r0Var : null;
        if (lVar != null) {
            bj2 adGating = this.f208083e;
            kotlin.jvm.internal.o.g(adGating, "adGating");
            s0 s0VarW = lVar.w();
            FinderCountDownTextView finderCountDownTextView = s0VarW != null ? (FinderCountDownTextView) s0VarW.n(R.id.f42781tq2) : null;
            if (finderCountDownTextView != null) {
                finderCountDownTextView.setFinishWordingResId(R.string.npf);
            }
            MMActivity mMActivity = lVar.f103030d;
            r1 r1Var = new r1(mMActivity);
            r1Var.t(mMActivity.getString(R.string.npg));
            r1Var.j(mMActivity.getString(R.string.aq7));
            r1Var.n(mMActivity.getString(R.string.f46516y3));
            r1Var.b(new k(lVar, adGating, j16));
            r1Var.o();
        }
        return f0.f319900a;
    }
}

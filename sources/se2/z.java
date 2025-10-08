package se2;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import dz0.w6;
import md2.j4;
import pp2.f5;
import qb2.dd;
import qb2.e4;
import qe2.z2;
import wq4.tr1;

/* loaded from: classes3.dex */
public abstract class z extends com.tencent.mm.plugin.finder.live.plugin.i {

    /* renamed from: z */
    public static final s f355175z = new s(null);

    /* renamed from: p */
    public final aj0.c f355176p;

    /* renamed from: q */
    public FrameLayout f355177q;

    /* renamed from: r */
    public MMPAGView f355178r;

    /* renamed from: s */
    public volatile boolean f355179s;

    /* renamed from: t */
    public r f355180t;

    /* renamed from: u */
    public View f355181u;

    /* renamed from: v */
    public View f355182v;

    /* renamed from: w */
    public WeImageView f355183w;

    /* renamed from: x */
    public di5.l f355184x;

    /* renamed from: y */
    public tr1 f355185y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f355176p = statusMonitor;
        this.f355185y = new tr1();
        j4.f304079a.P("FinderLiveLotteryCardPlugin");
        u1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x005e  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K0(int r12) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: se2.z.K0(int):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 145) {
            boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_LOTTERY_CARD_SHOW_STATUS") : true;
            xd2.x xVar = ((z2) P0(z2.class)).f336339m;
            if ((xVar != null ? xVar.f422778d : null) != null) {
                v1(z16, xVar);
                return;
            }
            K0(8);
            m2.j("FinderLiveLotteryCardPlugin", "openCard statusChange:" + z16 + " but lotteryInfo is empty!", null);
            return;
        }
        if (iOrdinal == 146) {
            K0(4);
            return;
        }
        if (iOrdinal == 148 && u0() == 0) {
            xd2.x xVar2 = ((z2) P0(z2.class)).f336339m;
            if ((xVar2 != null ? xVar2.f422778d : null) != null) {
                v1(false, xVar2);
            } else {
                K0(8);
                m2.j("FinderLiveLotteryCardPlugin", "updateCard lotteryInfo is empty!", null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0018  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void O0() {
        /*
            r2 = this;
            super.O0()
            android.view.View r0 = r2.f355182v
            if (r0 != 0) goto L8
            goto Lc
        L8:
            r1 = 0
            r0.setBackground(r1)
        Lc:
            com.tencent.mm.view.MMPAGView r0 = r2.f355178r
            if (r0 == 0) goto L18
            boolean r0 = r0.f()
            r1 = 1
            if (r0 != r1) goto L18
            goto L19
        L18:
            r1 = 0
        L19:
            if (r1 == 0) goto L22
            com.tencent.mm.view.MMPAGView r0 = r2.f355178r
            if (r0 == 0) goto L22
            r0.n()
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: se2.z.O0():void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public void s1() {
        m2.j("FinderLiveLotteryCardPlugin", "changeToUnvisible", null);
    }

    public final void t1(di5.a callback) {
        String string;
        tr1 tr1Var;
        kotlin.jvm.internal.o.g(callback, "callback");
        dd ddVarV0 = V0();
        if (ddVarV0 != null) {
            xd2.x xVar = ((z2) P0(z2.class)).f336339m;
            if (xVar == null || (tr1Var = xVar.f422778d) == null || (string = tr1Var.getString(0)) == null) {
                string = "";
            }
            ((e4) ddVarV0).K(string, null, new t(this, callback));
        }
    }

    public void u1() {
        u uVar = new u(this);
        ViewGroup viewGroup = this.f3734d;
        viewGroup.setOnClickListener(uVar);
        this.f355181u = viewGroup.findViewById(R.id.b98);
        this.f355182v = viewGroup.findViewById(R.id.b6y);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(this.f355182v, "finder_live_lucky_result_card");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this.f355182v, 32, 25561);
        this.f355177q = (FrameLayout) viewGroup.findViewById(R.id.f83);
        WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.bys);
        this.f355183w = weImageView;
        if (weImageView != null) {
            weImageView.setOnClickListener(new v(this));
        }
        if (!v0()) {
            View view = this.f355182v;
            if (view != null) {
                view.setScaleX(1.0f);
            }
            View view2 = this.f355182v;
            if (view2 != null) {
                view2.setScaleY(1.0f);
            }
            WeImageView weImageView2 = this.f355183w;
            if (weImageView2 == null) {
                return;
            }
            weImageView2.setTranslationY(0.0f);
            return;
        }
        float f16 = nk.b(viewGroup.getContext()).y * 0.81f;
        int iA = s65.x.a(a3.f181960a, 424.0f);
        float f17 = iA;
        float f18 = f16 / f17;
        if (f18 <= 0.0f) {
            m2.j("FinderLiveLotteryCardPlugin", "adjustLayout invalid scale:" + f18 + ",targetHeight:" + f16 + ",sourceHeight:" + iA, null);
            return;
        }
        int iA2 = s65.x.a(a3.f181960a, 320.0f);
        float f19 = iA2;
        float f26 = f19 * f18;
        float f27 = f17 - f16;
        float f28 = f19 - f26;
        float f29 = 2;
        float f36 = f27 / f29;
        float f37 = -(f28 / f29);
        m2.j("FinderLiveLotteryCardPlugin", "adjustLayout targetHeight:" + f16 + ",targetWidth:" + f26 + ",sourceHeight:" + iA + ",sourceWidth:" + iA2 + ",scale:" + f18 + ",diffHeight:" + f27 + ",translationY:" + f36 + ",diffWidth:" + f28 + ',' + f37, null);
        View view3 = this.f355182v;
        if (view3 != null) {
            view3.setScaleX(f18);
        }
        View view4 = this.f355182v;
        if (view4 != null) {
            view4.setScaleY(f18);
        }
        WeImageView weImageView3 = this.f355183w;
        if (weImageView3 != null) {
            weImageView3.setTranslationY(f36);
        }
        WeImageView weImageView4 = this.f355183w;
        if (weImageView4 == null) {
            return;
        }
        weImageView4.setTranslationX(f37);
    }

    public void v1(boolean z16, xd2.x lotteryInfoWrapper) {
        kotlin.jvm.internal.o.g(lotteryInfoWrapper, "lotteryInfoWrapper");
        int i16 = lotteryInfoWrapper.f422775a;
        aj0.c cVar = this.f355176p;
        if (i16 == 2) {
            aj0.b bVar = aj0.b.f3760g3;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_LOTTERY_VISIBILITY_CACHE", true);
            cVar.statusChange(bVar, bundle);
            return;
        }
        if (i16 != 3) {
            return;
        }
        aj0.b bVar2 = aj0.b.f3760g3;
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("PARAM_FINDER_LIVE_LOTTERY_VISIBILITY_CACHE", true);
        cVar.statusChange(bVar2, bundle2);
        z2 z2Var = (z2) P0(z2.class);
        tr1 tr1Var = lotteryInfoWrapper.f422778d;
        z2Var.Q3(tr1Var != null ? tr1Var.getString(0) : null);
    }

    public final void w1(xd2.x lotteryInfoWrapper, tr1 lotteryInfo, int i16, di5.l callback) {
        kotlin.jvm.internal.o.g(lotteryInfoWrapper, "lotteryInfoWrapper");
        kotlin.jvm.internal.o.g(lotteryInfo, "lotteryInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f355184x = callback;
        this.f355185y = lotteryInfo;
        boolean z16 = lotteryInfoWrapper.f422777c;
        boolean z17 = u0() == 0;
        ((w6) ((f5) bv4.n0.c(f5.class))).Ze();
        StringBuilder sb6 = new StringBuilder("playLotteringAnim id:");
        sb6.append(lotteryInfo.getString(0));
        sb6.append(" status:");
        sb6.append(i16);
        sb6.append(", haveLottering:");
        sb6.append(z16);
        sb6.append(", isCardShowing:");
        sb6.append(z17);
        sb6.append(", lottering:");
        sb6.append(this.f355179s);
        sb6.append(",callback:");
        di5.l lVar = this.f355184x;
        sb6.append(lVar != null ? Integer.valueOf(lVar.hashCode()) : null);
        sb6.append(",isPagEnable:true");
        m2.j("FinderLiveLotteryCardPlugin", sb6.toString(), null);
        if (this.f355179s) {
            return;
        }
        if (z16) {
            di5.l lVar2 = this.f355184x;
            if (lVar2 != null) {
                lVar2.invoke(this.f355185y);
                return;
            }
            return;
        }
        lotteryInfoWrapper.f422777c = true;
        if (!z17) {
            this.f355179s = true;
            ld2.u.n(this, null, null, new y(this, new w(this, lotteryInfo, i16), null), 3, null);
        } else {
            di5.l lVar3 = this.f355184x;
            if (lVar3 != null) {
                lVar3.invoke(this.f355185y);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        Context context;
        Resources resources;
        super.y0();
        View view = this.f355182v;
        if (view == null) {
            return;
        }
        view.setBackground((view == null || (context = view.getContext()) == null || (resources = context.getResources()) == null) ? null : resources.getDrawable(R.drawable.icon_live_lottery_card_bg));
    }
}

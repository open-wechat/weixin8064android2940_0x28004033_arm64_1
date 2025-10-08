package ei1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.view.ContentFloatBallCollapseView;
import com.tencent.mm.plugin.ball.view.FloatBallRoundCornerFrameLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.shadow.layout.WxShadowLinearLayout;
import ji1.c0;
import ji1.e0;
import ji1.g0;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b extends s0 {

    /* renamed from: v */
    public static final int f221528v = e0.a(a3.f181960a.getResources().getDimensionPixelSize(R.dimen.dv));

    /* renamed from: n */
    public final WxShadowLinearLayout f221529n;

    /* renamed from: o */
    public final FrameLayout f221530o;

    /* renamed from: p */
    public final RoundCornerRelativeLayout f221531p;

    /* renamed from: q */
    public final FloatBallRoundCornerFrameLayout f221532q;

    /* renamed from: r */
    public final WeImageView f221533r;

    /* renamed from: s */
    public final RelativeLayout f221534s;

    /* renamed from: t */
    public final View f221535t;

    /* renamed from: u */
    public Boolean f221536u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View view) {
        super(view);
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.sf2);
        o.f(viewFindViewById, "findViewById(...)");
        WxShadowLinearLayout wxShadowLinearLayout = (WxShadowLinearLayout) viewFindViewById;
        this.f221529n = wxShadowLinearLayout;
        View viewFindViewById2 = view.findViewById(R.id.ad3);
        o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = view.findViewById(R.id.acy);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f221530o = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.sez);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f221531p = (RoundCornerRelativeLayout) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.sf0);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f221532q = (FloatBallRoundCornerFrameLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.ad1);
        o.f(viewFindViewById6, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById6;
        this.f221533r = weImageView;
        View viewFindViewById7 = view.findViewById(R.id.ad2);
        o.f(viewFindViewById7, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById7;
        this.f221534s = relativeLayout;
        View viewFindViewById8 = view.findViewById(R.id.sf1);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f221535t = viewFindViewById8;
        wxShadowLinearLayout.setBlurRadius(ii1.b.f270190d);
        ((FloatBallRoundCornerFrameLayout) viewFindViewById2).setRadius(ii1.b.f270194h);
        Context context = view.getContext();
        g0.e(weImageView, e0.a(context.getResources().getDimensionPixelSize(R.dimen.c9)), e0.a(context.getResources().getDimensionPixelSize(R.dimen.cz)));
        w();
        g0.e(relativeLayout, c0.f280157i, c0.f280158j);
        wxShadowLinearLayout.a(false);
    }

    public final void v() {
        RelativeLayout relativeLayout = this.f221534s;
        if (relativeLayout.getVisibility() != 8) {
            relativeLayout.setVisibility(8);
        }
        relativeLayout.setAlpha(0.0f);
    }

    public final void w() {
        int i16 = f221528v;
        this.f221531p.setRadius(i16);
        FloatBallRoundCornerFrameLayout floatBallRoundCornerFrameLayout = this.f221532q;
        floatBallRoundCornerFrameLayout.setRadius(i16);
        int i17 = ContentFloatBallCollapseView.f87968q;
        floatBallRoundCornerFrameLayout.a(ContentFloatBallCollapseView.f87970s, this.f20431e.getResources().getColor(R.color.aig));
    }

    public final void x(View view, boolean z16) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = null;
        } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
            if (z16) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.removeRule(20);
                layoutParams2.addRule(21);
            } else {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams3.removeRule(21);
                layoutParams3.addRule(20);
            }
        }
        view.setLayoutParams(layoutParams);
    }
}

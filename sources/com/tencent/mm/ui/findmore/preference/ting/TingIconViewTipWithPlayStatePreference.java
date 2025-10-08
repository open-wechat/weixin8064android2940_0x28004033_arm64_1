package com.tencent.mm.ui.findmore.preference.ting;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxTingSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.FinderIconViewTipPreference;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.view.MMPAGView;
import f74.u4;
import gf5.kb0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import v55.c1;
import vj.ka;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0004\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/ui/findmore/preference/ting/TingIconViewTipWithPlayStatePreference;", "Lcom/tencent/mm/ui/FinderIconViewTipPreference;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingIconViewTipWithPlayStatePreference extends FinderIconViewTipPreference {

    /* renamed from: e3, reason: collision with root package name */
    public TextView f195500e3;

    /* renamed from: f3, reason: collision with root package name */
    public MMRoundCornerImageView f195501f3;

    /* renamed from: g3, reason: collision with root package name */
    public MMRoundCornerImageView f195502g3;

    /* renamed from: h3, reason: collision with root package name */
    public MMPAGView f195503h3;

    /* renamed from: i3, reason: collision with root package name */
    public kb0 f195504i3;

    /* renamed from: j3, reason: collision with root package name */
    public ka f195505j3;

    /* renamed from: k3, reason: collision with root package name */
    public boolean f195506k3;

    public TingIconViewTipWithPlayStatePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.ui.FinderIconViewTipPreference, com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws JSONException, Resources.NotFoundException {
        ka kaVar;
        super.F(view);
        view.toString();
        kb0 kb0Var = this.f195504i3;
        if (kb0Var != null) {
            u4.j(kb0Var);
        }
        kb0 kb0Var2 = this.f195504i3;
        if (kb0Var2 == null || (kaVar = this.f195505j3) == null) {
            return;
        }
        boolean z16 = this.f195506k3;
        o.d(kaVar);
        f1(kb0Var2, z16, kaVar);
    }

    @Override // com.tencent.mm.ui.FinderIconViewTipPreference, com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.ui.base.preference.NormalIconPreference, com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        return super.G(viewGroup);
    }

    public final void e1() {
        TextView textView = this.f195500e3;
        if (textView != null) {
            textView.setVisibility(8);
        }
        MMRoundCornerImageView mMRoundCornerImageView = this.f195501f3;
        if (mMRoundCornerImageView != null) {
            mMRoundCornerImageView.setVisibility(8);
        }
        MMRoundCornerImageView mMRoundCornerImageView2 = this.f195502g3;
        if (mMRoundCornerImageView2 != null) {
            mMRoundCornerImageView2.setVisibility(8);
        }
        MMPAGView mMPAGView = this.f195503h3;
        if (mMPAGView == null) {
            return;
        }
        mMPAGView.setVisibility(8);
    }

    public final void f1(kb0 kb0Var, boolean z16, ka tingPlayState) {
        boolean z17;
        o.g(tingPlayState, "tingPlayState");
        if (kb0Var != null) {
            u4.j(kb0Var);
        }
        tingPlayState.toString();
        View view = this.O1;
        View viewFindViewById = view == null ? null : view.findViewById(R.id.widget_frame);
        ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
        O0();
        if (viewGroup == null) {
            m2.e("MicroMsg.TingIconViewTipWithPlayStatePreference", "initWidgetFrame fail, widgetFrame null", null);
            z17 = false;
        } else {
            this.f185102c2 = viewGroup;
            if (viewGroup.getChildCount() != 1 || !o.b("tingPlayView", viewGroup.getChildAt(0).getTag())) {
                viewGroup.removeAllViews();
                View.inflate(this.Q1, com.tencent.mm.R.layout.dvh, viewGroup).findViewById(com.tencent.mm.R.id.s8t).setTag("tingPlayView");
            }
            this.f195500e3 = (TextView) viewGroup.findViewById(com.tencent.mm.R.id.s8r);
            this.f195501f3 = (MMRoundCornerImageView) viewGroup.findViewById(com.tencent.mm.R.id.s8q);
            this.f195502g3 = (MMRoundCornerImageView) viewGroup.findViewById(com.tencent.mm.R.id.s8p);
            MMPAGView mMPAGView = (MMPAGView) viewGroup.findViewById(com.tencent.mm.R.id.s8s);
            this.f195503h3 = mMPAGView;
            if (mMPAGView != null) {
                mMPAGView.o(c1.f378898a.g(new RepairerConfigRfxTingSwitch()) == 1);
            }
            z17 = true;
        }
        if (!z17) {
            m2.e("MicroMsg.TingIconViewTipWithPlayStatePreference", "showTingPlayStateView initWidgetFrame failed", null);
            return;
        }
        this.f195504i3 = kb0Var;
        this.f195506k3 = z16;
        this.f195505j3 = tingPlayState;
        if (kb0Var == null) {
            z0(true);
            e1();
            b1(this.f185102c2, 8);
        } else if (z16) {
            z0(false);
            h1(kb0Var, true, tingPlayState);
        } else {
            z0(true);
            h1(kb0Var, false, tingPlayState);
        }
        StringBuilder sb6 = new StringBuilder("showTingPlayStateView tingItem: ");
        sb6.append(kb0Var != null ? u4.j(kb0Var) : null);
        sb6.append(", show: ");
        sb6.append(z16);
        sb6.append(", widgetFrame: ");
        sb6.append(this.f185102c2.getVisibility() == 0);
        m2.j("MicroMsg.TingIconViewTipWithPlayStatePreference", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h1(gf5.kb0 r7, boolean r8, vj.ka r9) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.findmore.preference.ting.TingIconViewTipWithPlayStatePreference.h1(gf5.kb0, boolean, vj.ka):void");
    }

    @Override // com.tencent.mm.ui.FinderIconViewTipPreference
    public void z0(boolean z16) {
        ViewGroup viewGroup;
        super.z0(z16);
        if (z16 || (viewGroup = this.f185102c2) == null) {
            return;
        }
        b1(viewGroup.findViewById(com.tencent.mm.R.id.s8t), 0);
    }

    public TingIconViewTipWithPlayStatePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    public TingIconViewTipWithPlayStatePreference(Context context) {
        super(context, null);
    }
}

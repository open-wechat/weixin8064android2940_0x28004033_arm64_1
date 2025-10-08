package com.tencent.mm.plugin.finder.widget.pref;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e9;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o53.a;
import p53.u0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\nB\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\b\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/widget/pref/FinderLocationPreference;", "Lcom/tencent/mm/ui/base/preference/Preference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLocationPreference extends Preference {
    public View K;
    public boolean L;
    public boolean M;
    public String N;
    public String P;
    public String Q;

    public FinderLocationPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N = "";
        this.P = "";
        this.Q = "";
        this.G = R.layout.byv;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        o.g(view, "view");
        super.F(view);
        M(8);
        View viewFindViewById = view.findViewById(R.id.nh8);
        o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        ((WeImageView) viewFindViewById).setVisibility(this.L ? 0 : 8);
        View viewFindViewById2 = view.findViewById(R.id.in7);
        o.e(viewFindViewById2, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        ((WeImageView) viewFindViewById2).setVisibility(this.M ? 0 : 8);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup parent) {
        o.g(parent, "parent");
        View viewG = super.G(parent);
        View viewFindViewById = viewG.findViewById(R.id.cgi);
        o.e(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        viewGroup.removeAllViews();
        View.inflate(this.f186180d, R.layout.b28, viewGroup);
        this.K = viewG;
        return viewG;
    }

    public final void T() {
        if (!o.b(this.N, "unshow")) {
            if (!(this.N.length() == 0)) {
                String strL = e9.k().l(this.N);
                String strM = e9.k().m(this.N, this.P);
                String strF = e9.k().f(this.N, this.P, this.Q);
                if (!x8.K0(strF)) {
                    S(((a) ((u0) n0.c(u0.class))).ma(strM) + ' ' + strF);
                    return;
                }
                if (x8.K0(strM)) {
                    if (x8.K0(strL)) {
                        return;
                    }
                    S(strL);
                    return;
                } else {
                    S(strL + ' ' + strM);
                    return;
                }
            }
        }
        S(this.f186180d.getString(R.string.f4f));
    }

    public FinderLocationPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N = "";
        this.P = "";
        this.Q = "";
    }

    public FinderLocationPreference(Context context) {
        super(context);
        this.N = "";
        this.P = "";
        this.Q = "";
    }
}

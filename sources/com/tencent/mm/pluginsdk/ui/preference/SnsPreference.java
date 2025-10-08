package com.tencent.mm.pluginsdk.ui.preference;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.s;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.QDisFadeImageView;
import cw3.q0;
import dq4.d0;
import dq4.e0;
import eo.i;
import is4.a;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import nt0.w1;
import rd5.t0;
import wq4.q84;

/* loaded from: classes4.dex */
public final class SnsPreference extends Preference implements s {
    public final String K;
    public LinearLayout L;
    public QDisFadeImageView M;
    public QDisFadeImageView N;
    public QDisFadeImageView P;
    public QDisFadeImageView Q;
    public ImageView R;
    public ImageView S;
    public ImageView T;
    public ImageView U;
    public w6 V;
    public final int W;
    public final MMActivity X;
    public final List Y;
    public final e0 Z;

    /* renamed from: p0 */
    public View f180637p0;

    public SnsPreference(Context context) {
        this(context, null);
        this.X = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        super.F(view);
        this.L = (LinearLayout) view.findViewById(R.id.t_6);
        QDisFadeImageView qDisFadeImageView = (QDisFadeImageView) view.findViewById(R.id.h9p);
        this.M = qDisFadeImageView;
        int i16 = this.W;
        qDisFadeImageView.setAlpha(i16);
        QDisFadeImageView qDisFadeImageView2 = this.M;
        e0 e0Var = this.Z;
        qDisFadeImageView2.setImageDrawable(e0Var);
        QDisFadeImageView qDisFadeImageView3 = (QDisFadeImageView) view.findViewById(R.id.h9q);
        this.N = qDisFadeImageView3;
        qDisFadeImageView3.setAlpha(i16);
        this.N.setImageDrawable(e0Var);
        QDisFadeImageView qDisFadeImageView4 = (QDisFadeImageView) view.findViewById(R.id.h9r);
        this.P = qDisFadeImageView4;
        qDisFadeImageView4.setAlpha(i16);
        this.P.setImageDrawable(e0Var);
        QDisFadeImageView qDisFadeImageView5 = (QDisFadeImageView) view.findViewById(R.id.h9s);
        this.Q = qDisFadeImageView5;
        qDisFadeImageView5.setAlpha(i16);
        this.Q.setImageDrawable(e0Var);
        TextView textView = (TextView) view.findViewById(R.id.rt);
        String str = this.K;
        boolean zK0 = x8.K0(str);
        Context context = this.f186180d;
        if (!zK0) {
            textView.setText(str);
            sj.b(textView);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = a.h(context, R.dimen.f7);
            textView.setLayoutParams(layoutParams);
        }
        this.R = (ImageView) view.findViewById(R.id.nat);
        this.S = (ImageView) view.findViewById(R.id.nau);
        this.T = (ImageView) view.findViewById(R.id.nav);
        this.U = (ImageView) view.findViewById(R.id.naw);
        this.R.setVisibility(8);
        this.S.setVisibility(8);
        this.T.setVisibility(8);
        this.U.setVisibility(8);
        List list = this.Y;
        V(list);
        if (list == null) {
            return;
        }
        String string = context.getString(R.string.hng, Integer.valueOf(((LinkedList) list).size()));
        if (str == null) {
            view.setContentDescription(string);
            return;
        }
        view.setContentDescription(str + string);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        if (this.f180637p0 == null) {
            View viewG = super.G(viewGroup);
            LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
            ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
            viewGroup2.removeAllViews();
            layoutInflater.inflate(R.layout.bz_, viewGroup2);
            this.f180637p0 = viewG;
        }
        return this.f180637p0;
    }

    public void T(String str) {
        if (str == null) {
            return;
        }
        d3 d3VarN = ((o3) n8.b().r()).n(str, true);
        w6 w6Var = w6.f183861g;
        if ((d3VarN == null || ((int) d3VarN.f61774x2) <= 0 || !d3VarN.u2()) && !str.equals(w1.s())) {
            this.V = w6.f183862h;
        } else {
            this.V = w6Var;
        }
        ((t0) t0.f344539d).g(new d0(this, str));
    }

    public void V(List list) throws Resources.NotFoundException {
        if (this.L != null) {
            if (list.isEmpty()) {
                this.L.setVisibility(8);
            } else {
                this.L.setVisibility(0);
            }
        }
        QDisFadeImageView qDisFadeImageView = this.M;
        if (qDisFadeImageView != null) {
            qDisFadeImageView.setImageResource(R.color.aaw);
            this.M.setVisibility(8);
        }
        QDisFadeImageView qDisFadeImageView2 = this.N;
        if (qDisFadeImageView2 != null) {
            qDisFadeImageView2.setImageResource(R.color.aaw);
            this.N.setVisibility(8);
        }
        QDisFadeImageView qDisFadeImageView3 = this.P;
        if (qDisFadeImageView3 != null) {
            qDisFadeImageView3.setImageResource(R.color.aaw);
            this.P.setVisibility(8);
        }
        QDisFadeImageView qDisFadeImageView4 = this.Q;
        if (qDisFadeImageView4 != null) {
            qDisFadeImageView4.setImageResource(R.color.aaw);
            this.Q.setVisibility(8);
        }
        QDisFadeImageView qDisFadeImageView5 = this.M;
        MMActivity mMActivity = this.X;
        if (qDisFadeImageView5 != null && list.size() >= 1) {
            this.M.setVisibility(0);
            if (i.b()) {
                ((i1) q0.d()).g0((q84) list.get(0), this.M, mMActivity.hashCode(), this.V);
                this.R.setVisibility(((q84) list.get(0)).f408100e == 6 ? 0 : 8);
            } else {
                this.M.setImageResource(R.drawable.bkq);
                this.R.setVisibility(8);
            }
        }
        if (this.N != null && list.size() >= 2) {
            this.N.setVisibility(0);
            if (i.b()) {
                ((i1) q0.d()).g0((q84) list.get(1), this.N, mMActivity.hashCode(), this.V);
                this.S.setVisibility(((q84) list.get(1)).f408100e == 6 ? 0 : 8);
            } else {
                this.N.setImageResource(R.drawable.bkq);
            }
        }
        if (this.P != null && list.size() >= 3) {
            this.P.setVisibility(0);
            if (i.b()) {
                ((i1) q0.d()).g0((q84) list.get(2), this.P, mMActivity.hashCode(), this.V);
                this.T.setVisibility(((q84) list.get(2)).f408100e == 6 ? 0 : 8);
            } else {
                this.P.setImageResource(R.drawable.bkq);
            }
        }
        if (this.Q == null || list.size() < 4) {
            return;
        }
        this.Q.setVisibility(0);
        if (!i.b()) {
            this.Q.setImageResource(R.drawable.bkq);
        } else {
            ((i1) q0.d()).g0((q84) list.get(3), this.Q, mMActivity.hashCode(), this.V);
            this.U.setVisibility(((q84) list.get(3)).f408100e == 6 ? 0 : 8);
        }
    }

    public SnsPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.X = (MMActivity) context;
    }

    public SnsPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
        this.L = null;
        this.M = null;
        this.N = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.W = 255;
        this.Y = new LinkedList();
        this.Z = new e0();
        this.X = (MMActivity) context;
        this.K = context.getString(R.string.bhd);
        this.G = R.layout.byv;
    }
}

package com.tencent.mm.ui.pref;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.NormalIconTipPreference;
import dz0.a8;
import dz0.w6;
import java.util.LinkedHashMap;
import k00.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l00.e;
import lq1.v;
import n35.a;
import nt0.kc;
import pp2.f5;
import pp2.i9;
import pp2.z8;
import s65.a1;
import wq4.kr2;
import wq4.wh4;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\nB\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\b\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/ui/pref/MoreTabFinderPreference;", "Lcom/tencent/mm/ui/base/preference/NormalIconTipPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MoreTabFinderPreference extends NormalIconTipPreference {
    public int S1;
    public TextView T1;
    public boolean U1;
    public boolean V1;
    public View W1;

    public MoreTabFinderPreference(Context context) {
        super(context, null);
        this.S1 = -1;
    }

    @Override // com.tencent.mm.ui.base.preference.NormalIconTipPreference, com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        StringBuilder sb6 = new StringBuilder("[onBindView] view:");
        sb6.append(view != null ? view.hashCode() : 0);
        m2.j("MoreTabFinderPreference", sb6.toString(), null);
        if (view != null) {
            a1.h(view, new a(this));
        }
        super.F(view);
        this.W1 = view;
        this.T1 = (TextView) view.findViewById(R.id.title);
        u0();
    }

    public final String n0() {
        wh4 wh4VarMa = ((f) ((e) n0.c(e.class))).ma(((f) ((e) n0.c(e.class))).sa(this.f186180d), 0);
        String string = wh4VarMa != null ? wh4VarMa.getString(1) : null;
        return string == null ? "" : string;
    }

    public final void o0() {
        m2.j("MoreTabFinderPreference", "[handleClick] mShowingFinderWording:" + this.V1, null);
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        kr2 kr2VarG0 = z8VarKe.G0("FinderMyTab");
        ra raVarI0 = z8VarKe.I0("FinderMyTab");
        if (kr2VarG0 != null && raVarI0 != null) {
            ((a8) ((i9) n0.c(i9.class))).sa("12", raVarI0, kr2VarG0, 3, "", 0, 0, 0);
        }
        z8VarKe.Q("FinderMyTab");
        View view = this.O1;
        if (view == null) {
            view = this.W1;
        }
        if (view != null) {
            p0(view, "view_clk");
        }
        if (this.V1) {
            ((f) ((e) n0.c(e.class))).Fa(((f) ((e) n0.c(e.class))).sa(this.f186180d), kc.a(), 0);
            h0(8);
            this.V1 = false;
        }
    }

    public final void p0(View view, String eventId) {
        o.g(view, "view");
        o.g(eventId, "eventId");
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.pe(view, "wx_profile_finder_entrance");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("if_yesterday_play", Integer.valueOf(n0().length() > 0 ? 1 : 0));
        aVar.hc(eventId, view, linkedHashMap, 25496);
    }

    public final void r0() {
        m2.j("MoreTabFinderPreference", "[updateFinderWording] mShowingFinderWording:" + this.V1, null);
        if (this.V1) {
            return;
        }
        String strN0 = n0();
        boolean z16 = true;
        if (strN0.length() > 0) {
            j0(strN0, -1, -7566196);
            h0(0);
        } else {
            h0(8);
            z16 = false;
        }
        this.V1 = z16;
    }

    public final void t0(int i16) {
        this.f186187n = i16;
        Context context = this.f186180d;
        Drawable drawable = context.getResources().getDrawable(i16);
        if ((drawable == null && this.f186189p != null) || (drawable != null && this.f186189p != drawable)) {
            this.f186189p = drawable;
        }
        Drawable drawable2 = context.getResources().getDrawable(i16);
        this.T = drawable2;
        ImageView imageView = this.D1;
        if (imageView != null) {
            imageView.setImageDrawable(drawable2);
        }
    }

    public final void u0() {
        ImageView imageView;
        Drawable drawable;
        Drawable drawable2;
        int i16 = this.S1;
        if (i16 == -1) {
            return;
        }
        if (i16 != 0) {
            ImageView imageView2 = this.D1;
            if (imageView2 == null || (drawable2 = imageView2.getDrawable()) == null) {
                return;
            }
            drawable2.setColorFilter(this.S1, PorterDuff.Mode.SRC_ATOP);
            return;
        }
        ImageView imageView3 = this.D1;
        if ((imageView3 != null ? imageView3.getDrawable() : null) == null || (imageView = this.D1) == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        drawable.clearColorFilter();
    }

    public final void v0(String title) {
        o.g(title, "title");
        S(title);
        TextView textView = this.T1;
        if (textView == null) {
            return;
        }
        textView.setText(title);
    }

    public MoreTabFinderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.S1 = -1;
    }

    public MoreTabFinderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.S1 = -1;
    }
}

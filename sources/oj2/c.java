package oj2;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.uic.lb;
import com.tencent.mm.plugin.finder.profile.uic.n2;
import com.tencent.mm.plugin.finder.view.CollapsibleTextView;
import com.tencent.mm.plugin.finder.view.EllipsizedTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.neattextview.textview.view.NeatTextView;
import d05.z;
import java.util.List;
import jm2.d0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c extends e {
    public final Drawable A;

    /* renamed from: d */
    public final boolean f320223d;

    /* renamed from: e */
    public View f320224e;

    /* renamed from: f */
    public View f320225f;

    /* renamed from: g */
    public TextView f320226g;

    /* renamed from: h */
    public TextView f320227h;

    /* renamed from: i */
    public WeImageView f320228i;

    /* renamed from: j */
    public View f320229j;

    /* renamed from: k */
    public View f320230k;

    /* renamed from: l */
    public View f320231l;

    /* renamed from: m */
    public NeatTextView f320232m;

    /* renamed from: n */
    public NeatTextView f320233n;

    /* renamed from: o */
    public TextView f320234o;

    /* renamed from: p */
    public TextView f320235p;

    /* renamed from: q */
    public CollapsibleTextView f320236q;

    /* renamed from: r */
    public CheckBox f320237r;

    /* renamed from: s */
    public View f320238s;

    /* renamed from: t */
    public final int f320239t;

    /* renamed from: u */
    public final int f320240u;

    /* renamed from: v */
    public final int f320241v;

    /* renamed from: w */
    public final int f320242w;

    /* renamed from: x */
    public final int f320243x;

    /* renamed from: y */
    public final Drawable f320244y;

    /* renamed from: z */
    public final Drawable f320245z;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(AppCompatActivity activity, Fragment fragment, boolean z16, String name, List list, int i16, i iVar) throws Resources.NotFoundException {
        z16 = (i16 & 4) != 0 ? false : z16;
        list = (i16 & 16) != 0 ? null : list;
        o.g(activity, "activity");
        o.g(name, "name");
        super(activity, fragment, list, null, name, 8, null);
        this.f320223d = z16;
        this.f320239t = c(R.color.an);
        c(R.color.BW_0_Alpha_0_5_Night_Mode);
        this.f320240u = activity.getResources().getColor(R.color.BW_0_Alpha_0_9_Night_Mode);
        c(R.color.FG_1);
        this.f320241v = c(R.color.FG_0);
        this.f320242w = activity.getResources().getColor(R.color.ql);
        this.f320243x = activity.getResources().getColor(R.color.qk);
        Drawable drawable = activity.getResources().getDrawable(R.drawable.a6c);
        o.f(drawable, "getDrawable(...)");
        this.f320244y = drawable;
        Drawable drawable2 = activity.getResources().getDrawable(R.drawable.av5);
        o.f(drawable2, "getDrawable(...)");
        this.f320245z = drawable2;
        Drawable drawable3 = activity.getResources().getDrawable(R.drawable.abh);
        o.f(drawable3, "getDrawable(...)");
        this.A = drawable3;
    }

    @Override // oj2.b
    public void a() {
        boolean z16 = this.f320223d;
        AppCompatActivity appCompatActivity = this.f320247a;
        if (z16) {
            if (d0.c(d0.f281076e, d(), false, false, 6, null)) {
                View view = this.f320225f;
                if (view == null) {
                    o.o("profileFollowBtn");
                    throw null;
                }
                view.setBackgroundResource(R.drawable.av4);
                View view2 = this.f320229j;
                if (view2 == null) {
                    o.o("actionBarFollowBtn");
                    throw null;
                }
                view2.setBackgroundResource(R.drawable.av4);
            } else {
                View view3 = this.f320225f;
                if (view3 == null) {
                    o.o("profileFollowBtn");
                    throw null;
                }
                view3.setBackgroundResource(R.drawable.abg);
                View view4 = this.f320229j;
                if (view4 == null) {
                    o.o("actionBarFollowBtn");
                    throw null;
                }
                view4.setBackgroundResource(R.drawable.abg);
            }
            TextView textView = this.f320226g;
            if (textView == null) {
                o.o("profileFollowTv");
                throw null;
            }
            textView.setTextColor(c(R.color.an));
            View view5 = this.f320231l;
            if (view5 == null) {
                o.o("profileMsgBtn");
                throw null;
            }
            view5.setBackground(appCompatActivity.getResources().getDrawable(R.drawable.av4));
            View view6 = this.f320230k;
            if (view6 == null) {
                o.o("enterpriseBtn");
                throw null;
            }
            view6.setBackground(appCompatActivity.getResources().getDrawable(R.drawable.av4));
            CheckBox checkBox = this.f320237r;
            if (checkBox == null) {
                o.o("eduCheckBox");
                throw null;
            }
            checkBox.setBackground(appCompatActivity.getDrawable(R.drawable.aah));
            View view7 = this.f320238s;
            if (view7 == null) {
                o.o("tabLayoutOuterContainer");
                throw null;
            }
            view7.setBackgroundColor(c(R.color.a9e));
            NeatTextView neatTextView = this.f320232m;
            if (neatTextView == null) {
                o.o("liveNoticeDescText");
                throw null;
            }
            int i16 = this.f320240u;
            neatTextView.setTextColor(i16);
            NeatTextView neatTextView2 = this.f320233n;
            if (neatTextView2 == null) {
                o.o("liveNoticeExpandText");
                throw null;
            }
            int i17 = this.f320242w;
            neatTextView2.setTextColor(i17);
            TextView textView2 = this.f320234o;
            if (textView2 == null) {
                o.o("profileMsgTextView");
                throw null;
            }
            int i18 = this.f320239t;
            textView2.setTextColor(i18);
            TextView textView3 = this.f320235p;
            if (textView3 == null) {
                o.o("enterpriseTextView");
                throw null;
            }
            textView3.setTextColor(i18);
            CollapsibleTextView collapsibleTextView = this.f320236q;
            if (collapsibleTextView == null) {
                o.o("descTextView");
                throw null;
            }
            collapsibleTextView.f123043p.setTextColor(i16);
            collapsibleTextView.f123044q.setTextColor(i17);
            z zVar = z.f207384a;
            ((lb) zVar.a(appCompatActivity).a(lb.class)).r4(true, i17);
            ((lb) zVar.a(appCompatActivity).a(lb.class)).getClass();
            TextView textView4 = this.f320227h;
            if (textView4 == null) {
                o.o("friendFollowTv");
                throw null;
            }
            textView4.setTextColor(i16);
            WeImageView weImageView = this.f320228i;
            if (weImageView != null) {
                weImageView.setIconColor(i16);
                return;
            } else {
                o.o("friendFollowIcon");
                throw null;
            }
        }
        if (d0.c(d0.f281076e, d(), false, false, 6, null)) {
            View view8 = this.f320225f;
            if (view8 == null) {
                o.o("profileFollowBtn");
                throw null;
            }
            view8.setBackgroundResource(R.drawable.abh);
            View view9 = this.f320229j;
            if (view9 == null) {
                o.o("actionBarFollowBtn");
                throw null;
            }
            view9.setBackgroundResource(R.drawable.abh);
            TextView textView5 = this.f320226g;
            if (textView5 == null) {
                o.o("profileFollowTv");
                throw null;
            }
            textView5.setTextColor(c(R.color.mc));
        } else {
            View view10 = this.f320225f;
            if (view10 == null) {
                o.o("profileFollowBtn");
                throw null;
            }
            view10.setBackgroundResource(R.drawable.abg);
            View view11 = this.f320229j;
            if (view11 == null) {
                o.o("actionBarFollowBtn");
                throw null;
            }
            view11.setBackgroundResource(R.drawable.abg);
            TextView textView6 = this.f320226g;
            if (textView6 == null) {
                o.o("profileFollowTv");
                throw null;
            }
            textView6.setTextColor(c(R.color.an));
        }
        View view12 = this.f320231l;
        if (view12 == null) {
            o.o("profileMsgBtn");
            throw null;
        }
        view12.setBackground(appCompatActivity.getResources().getDrawable(R.drawable.abh));
        View view13 = this.f320230k;
        if (view13 == null) {
            o.o("enterpriseBtn");
            throw null;
        }
        view13.setBackground(appCompatActivity.getResources().getDrawable(R.drawable.abh));
        CheckBox checkBox2 = this.f320237r;
        if (checkBox2 == null) {
            o.o("eduCheckBox");
            throw null;
        }
        checkBox2.setBackground(appCompatActivity.getDrawable(R.drawable.aai));
        View view14 = this.f320238s;
        if (view14 == null) {
            o.o("tabLayoutOuterContainer");
            throw null;
        }
        view14.setBackgroundColor(c(R.color.f));
        CollapsibleTextView collapsibleTextView2 = this.f320236q;
        if (collapsibleTextView2 == null) {
            o.o("descTextView");
            throw null;
        }
        EllipsizedTextView ellipsizedTextView = collapsibleTextView2.f123043p;
        int i19 = this.f320241v;
        ellipsizedTextView.setTextColor(i19);
        TextView textView7 = collapsibleTextView2.f123044q;
        int i26 = this.f320243x;
        textView7.setTextColor(i26);
        z zVar2 = z.f207384a;
        ((lb) zVar2.a(appCompatActivity).a(lb.class)).r4(false, i26);
        NeatTextView neatTextView3 = this.f320232m;
        if (neatTextView3 == null) {
            o.o("liveNoticeDescText");
            throw null;
        }
        neatTextView3.setTextColor(i19);
        NeatTextView neatTextView4 = this.f320233n;
        if (neatTextView4 == null) {
            o.o("liveNoticeExpandText");
            throw null;
        }
        neatTextView4.setTextColor(i26);
        TextView textView8 = this.f320234o;
        if (textView8 == null) {
            o.o("profileMsgTextView");
            throw null;
        }
        textView8.setTextColor(c(R.color.mc));
        TextView textView9 = this.f320235p;
        if (textView9 == null) {
            o.o("enterpriseTextView");
            throw null;
        }
        textView9.setTextColor(c(R.color.mc));
        ((lb) zVar2.a(appCompatActivity).a(lb.class)).getClass();
        WeImageView weImageView2 = this.f320228i;
        if (weImageView2 == null) {
            o.o("friendFollowIcon");
            throw null;
        }
        weImageView2.setIconColor(c(R.color.FG_1));
        TextView textView10 = this.f320227h;
        if (textView10 != null) {
            textView10.setTextColor(c(R.color.FG_1));
        } else {
            o.o("friendFollowTv");
            throw null;
        }
    }

    @Override // oj2.e
    public void b(List list, List list2) {
        AppCompatActivity appCompatActivity = this.f320247a;
        View viewFindViewById = appCompatActivity.findViewById(R.id.fy_);
        o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = appCompatActivity.findViewById(R.id.fzn);
        o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = appCompatActivity.findViewById(R.id.l_a);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f320224e = viewFindViewById3;
        View viewFindViewById4 = appCompatActivity.findViewById(R.id.fyk);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f320225f = viewFindViewById4;
        View viewFindViewById5 = appCompatActivity.findViewById(R.id.fyl);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f320226g = (TextView) viewFindViewById5;
        View viewFindViewById6 = appCompatActivity.findViewById(R.id.fyr);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f320227h = (TextView) viewFindViewById6;
        View viewFindViewById7 = appCompatActivity.findViewById(R.id.fyg);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f320228i = (WeImageView) viewFindViewById7;
        View viewFindViewById8 = appCompatActivity.findViewById(R.id.gq);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f320229j = viewFindViewById8;
        View viewFindViewById9 = appCompatActivity.findViewById(R.id.mld);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f320231l = viewFindViewById9;
        View viewFindViewById10 = appCompatActivity.findViewById(R.id.fyc);
        o.f(viewFindViewById10, "findViewById(...)");
        this.f320230k = viewFindViewById10;
        View viewFindViewById11 = appCompatActivity.findViewById(R.id.c1_);
        o.f(viewFindViewById11, "findViewById(...)");
        this.f320232m = (NeatTextView) viewFindViewById11;
        View viewFindViewById12 = appCompatActivity.findViewById(R.id.c19);
        o.f(viewFindViewById12, "findViewById(...)");
        this.f320233n = (NeatTextView) viewFindViewById12;
        View viewFindViewById13 = appCompatActivity.findViewById(R.id.g03);
        o.f(viewFindViewById13, "findViewById(...)");
        this.f320234o = (TextView) viewFindViewById13;
        View viewFindViewById14 = appCompatActivity.findViewById(R.id.fyd);
        o.f(viewFindViewById14, "findViewById(...)");
        this.f320235p = (TextView) viewFindViewById14;
        View viewFindViewById15 = appCompatActivity.findViewById(R.id.fy8);
        o.f(viewFindViewById15, "findViewById(...)");
        this.f320236q = (CollapsibleTextView) viewFindViewById15;
        View viewFindViewById16 = appCompatActivity.findViewById(R.id.d9k);
        o.f(viewFindViewById16, "findViewById(...)");
        this.f320237r = (CheckBox) viewFindViewById16;
        View viewFindViewById17 = appCompatActivity.findViewById(R.id.nur);
        o.f(viewFindViewById17, "findViewById(...)");
        this.f320238s = viewFindViewById17;
    }

    public final int c(int i16) {
        return this.f320247a.getResources().getColor(i16);
    }

    public final String d() {
        String username;
        AppCompatActivity activity = this.f320247a;
        o.g(activity, "activity");
        n2 n2Var = (n2) z.f207384a.a(activity).e(n2.class);
        return (n2Var == null || (username = n2Var.getUsername()) == null) ? "" : username;
    }
}

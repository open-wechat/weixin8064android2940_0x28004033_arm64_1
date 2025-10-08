package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WeChatTabRedDotEvent;
import dl.f20;

/* loaded from: classes9.dex */
public class LauncherUIBottomTabView extends RelativeLayout implements v1 {
    public static final int K = (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.c9);
    public static final int L = (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.xu);
    public static final Long M = Long.valueOf(System.currentTimeMillis());
    public final Context A;
    public final View.OnClickListener B;
    public final com.tencent.mm.sdk.platformtools.q3 C;
    public LinearLayout D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public int I;

    /* renamed from: J */
    public boolean f185249J;

    /* renamed from: d */
    public int f185250d;

    /* renamed from: e */
    public u1 f185251e;

    /* renamed from: f */
    public i8 f185252f;

    /* renamed from: g */
    public i8 f185253g;

    /* renamed from: h */
    public i8 f185254h;

    /* renamed from: i */
    public i8 f185255i;

    /* renamed from: m */
    public int f185256m;

    /* renamed from: n */
    public int f185257n;

    /* renamed from: o */
    public int f185258o;

    /* renamed from: p */
    public int f185259p;

    /* renamed from: q */
    public int f185260q;

    /* renamed from: r */
    public int f185261r;

    /* renamed from: s */
    public int f185262s;

    /* renamed from: t */
    public int f185263t;

    /* renamed from: u */
    public int f185264u;

    /* renamed from: v */
    public int f185265v;

    /* renamed from: w */
    public int f185266w;

    /* renamed from: x */
    public long f185267x;

    /* renamed from: y */
    public int f185268y;

    /* renamed from: z */
    public int f185269z;

    public LauncherUIBottomTabView(Context context) throws Resources.NotFoundException {
        super(context);
        this.f185250d = 0;
        this.f185256m = 0;
        this.f185260q = 0;
        this.f185267x = 0L;
        this.f185268y = -1;
        this.f185269z = 0;
        this.B = new g8(this);
        this.C = new h8(this);
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = false;
        this.I = 0;
        this.f185249J = false;
        this.A = context;
        d();
    }

    private void setFriendUnreadMargin(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUITabView", "setFriendUnreadMargin: leftMargin:" + i16, null);
        TextView textView = this.f185253g.f195742g;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.leftMargin != i16) {
                    marginLayoutParams.leftMargin = i16;
                    this.f185253g.f195742g.setLayoutParams(layoutParams);
                }
            }
        }
    }

    private void setTextBold(boolean z16) {
        TextView textView;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUITabView", "setTextBold: isBold:" + z16, null);
        i8 i8Var = this.f185253g;
        if (i8Var == null || (textView = i8Var.f195742g) == null) {
            return;
        }
        if (z16) {
            oj.o0(textView.getPaint(), 0.8f);
        } else {
            oj.q0(textView.getPaint());
        }
    }

    @Override // com.tencent.mm.ui.v1
    public void a() {
        this.f185252f.f195741f.setText(R.string.gqz);
    }

    @Override // com.tencent.mm.ui.v1
    public void b(boolean z16) {
        i8 i8Var = this.f185255i;
        i8Var.getClass();
        if (com.tencent.mm.plugin.newtips.model.i.l(z16, i8Var)) {
            return;
        }
        d24.d dVar = d24.d.f207627a;
        d24.d.f207641o = z16 ? 1L : 0L;
        this.f185249J = z16;
        this.f185255i.f195742g.setVisibility(4);
        this.f185255i.f195743h.setVisibility(z16 ? 0 : 4);
        i8 i8Var2 = this.f185255i;
        com.tencent.mm.plugin.newtips.model.q qVar = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT;
        i8Var2.getClass();
        com.tencent.mm.plugin.newtips.model.i.b(i8Var2, qVar, z16);
    }

    public final i8 c(int i16, ViewGroup viewGroup) {
        i8 i8Var = new i8(this);
        if (is4.a.E(getContext())) {
            i8Var.f195739d = LayoutInflater.from((Activity) getContext()).inflate(R.layout.by6, (ViewGroup) null);
        } else {
            i8Var.f195739d = LayoutInflater.from((Activity) getContext()).inflate(R.layout.by5, (ViewGroup) null);
        }
        i8Var.f195740e = (TabIconView) i8Var.f195739d.findViewById(R.id.h6y);
        i8Var.f195741f = (TextView) i8Var.f195739d.findViewById(R.id.icon_tv);
        TextView textView = (TextView) i8Var.f195739d.findViewById(R.id.osw);
        i8Var.f195742g = textView;
        textView.setBackgroundResource(com.tencent.mm.ui.tools.tb.a(getContext()));
        i8Var.f195743h = (ImageView) i8Var.f195739d.findViewById(R.id.d2h);
        i8Var.f195739d.setTag(Integer.valueOf(i16));
        i8Var.f195739d.setOnClickListener(this.B);
        i8Var.f195741f.setTextSize(0, is4.a.f(getContext(), R.dimen.ja) * is4.a.m(getContext()));
        i8Var.f195740e.setImportantForAccessibility(2);
        i8Var.f195743h.setImportantForAccessibility(2);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        ((kq1.a) vVar).pe(i8Var.f195742g, "tab_red_dot_" + i16);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(i8Var.f195742g, "red_dot_shape", 1);
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        TextView textView2 = i8Var.f195742g;
        StringBuilder sb6 = new StringBuilder();
        Long l16 = M;
        sb6.append(l16);
        sb6.append("_tab_red_dot_unreaad_");
        sb6.append(i16);
        ((kq1.a) vVar2).Fe(textView2, sb6.toString());
        lq1.v vVar3 = (lq1.v) bv4.n0.c(lq1.v.class);
        TextView textView3 = i8Var.f195742g;
        ((kq1.a) vVar3).getClass();
        Boolean bool = Boolean.TRUE;
        br1.a.q(textView3, "link4TabPage", bool);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).le(i8Var.f195742g, 2000L);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(i8Var.f195742g, 128, 0);
        lq1.v vVar4 = (lq1.v) bv4.n0.c(lq1.v.class);
        ((kq1.a) vVar4).pe(i8Var.f195743h, "tab_red_dot_" + i16);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(i8Var.f195743h, "red_dot_shape", 0);
        lq1.v vVar5 = (lq1.v) bv4.n0.c(lq1.v.class);
        ((kq1.a) vVar5).Fe(i8Var.f195743h, l16 + "_tab_red_dot_" + i16);
        lq1.v vVar6 = (lq1.v) bv4.n0.c(lq1.v.class);
        ImageView imageView = i8Var.f195743h;
        ((kq1.a) vVar6).getClass();
        br1.a.q(imageView, "link4TabPage", bool);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).le(i8Var.f195743h, 2000L);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(i8Var.f195743h, 128, 0);
        return i8Var;
    }

    public final void d() throws Resources.NotFoundException {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.D = linearLayout;
        linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.tencent.mm.ui.LauncherUIBottomTabView$$a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
                int i36 = LauncherUIBottomTabView.K;
                LauncherUIBottomTabView launcherUIBottomTabView = this.f185270d;
                if (launcherUIBottomTabView.getPaddingBottom() == 0) {
                    t3 t3Var = t3.f196665a;
                    Context context = launcherUIBottomTabView.A;
                    if (t3Var.a(context)) {
                        launcherUIBottomTabView.D.setPadding(0, 0, 0, nk.c(context));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUITabView", "add padding px=%d", Integer.valueOf(nk.c(context)));
                    }
                }
            }
        });
        if (t3.f196665a.a(this.A)) {
            this.D.setBackgroundColor(getResources().getColor(R.color.a9e));
        } else {
            this.D.setBackgroundColor(getResources().getColor(R.color.b));
        }
        this.D.setOrientation(0);
        addView(this.D, new RelativeLayout.LayoutParams(-1, -2));
        this.f185269z = (int) (is4.a.f(getContext(), R.dimen.b2) * is4.a.m(getContext()));
        ViewGroup viewGroup = this.D;
        i8 i8VarC = c(0, viewGroup);
        i8VarC.f195741f.setText(R.string.gqz);
        i8VarC.f195741f.setTextColor(getResources().getColor(R.color.FG_0));
        i8VarC.f195740e.a(R.raw.icons_filled_chats_hl, R.raw.icons_outlined_chats_middle, R.raw.icons_outlined_chats, is4.a.E(getContext()));
        i8VarC.f195742g.setVisibility(4);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, this.f185269z);
        layoutParams.weight = 1.0f;
        viewGroup.addView(i8VarC.f195739d, layoutParams);
        this.f185252f = i8VarC;
        ViewGroup viewGroup2 = this.D;
        i8 i8VarC2 = c(1, viewGroup2);
        i8VarC2.f195741f.setText(R.string.gpx);
        i8VarC2.f195741f.setTextColor(getResources().getColor(R.color.FG_0));
        i8VarC2.f195740e.a(R.raw.icons_filled_contacts_hl, R.raw.icons_outlined_contacts_middle, R.raw.icons_outlined_contacts, is4.a.E(getContext()));
        i8VarC2.f195742g.setVisibility(4);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, this.f185269z);
        layoutParams2.weight = 1.0f;
        viewGroup2.addView(i8VarC2.f195739d, layoutParams2);
        this.f185254h = i8VarC2;
        ViewGroup viewGroup3 = this.D;
        i8 i8VarC3 = c(2, viewGroup3);
        i8VarC3.f195741f.setText(R.string.gpv);
        i8VarC3.f195741f.setTextColor(getResources().getColor(R.color.FG_0));
        i8VarC3.f195740e.a(R.raw.icons_filled_discover_hl, R.raw.icons_outlined_discover_middle, R.raw.icons_outlined_discover, is4.a.E(getContext()));
        i8VarC3.f195742g.setVisibility(4);
        i8VarC3.f195744i = "discovery";
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(i8VarC3);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, this.f185269z);
        layoutParams3.weight = 1.0f;
        viewGroup3.addView(i8VarC3.f195739d, layoutParams3);
        this.f185253g = i8VarC3;
        ViewGroup viewGroup4 = this.D;
        i8 i8VarC4 = c(3, viewGroup4);
        i8VarC4.f195741f.setText(R.string.gqv);
        i8VarC4.f195741f.setTextColor(getResources().getColor(R.color.FG_0));
        i8VarC4.f195740e.a(R.raw.icons_filled_me_hl, R.raw.icons_outlined_me, R.raw.icons_outlined_me, is4.a.E(getContext()));
        i8VarC4.f195742g.setVisibility(4);
        i8VarC4.f195744i = "me";
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(i8VarC4);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, this.f185269z);
        layoutParams4.weight = 1.0f;
        viewGroup4.addView(i8VarC4.f195739d, layoutParams4);
        this.f185255i = i8VarC4;
        int color = getResources().getColor(R.color.zw);
        this.f185256m = color;
        this.f185257n = (color & 16711680) >> 16;
        this.f185258o = (color & 65280) >> 8;
        this.f185259p = color & 255;
        int color2 = getResources().getColor(R.color.FG_0);
        this.f185260q = color2;
        int i16 = (16711680 & color2) >> 16;
        this.f185261r = i16;
        int i17 = (65280 & color2) >> 8;
        this.f185262s = i17;
        int i18 = color2 & 255;
        this.f185263t = i18;
        this.f185264u = this.f185257n - i16;
        this.f185265v = this.f185258o - i17;
        this.f185266w = this.f185259p - i18;
    }

    public final void e(int i16) {
        i8 i8Var;
        int i17;
        boolean z16 = true;
        if (i16 == 0) {
            i8Var = this.f185252f;
            i17 = this.E;
        } else if (i16 == 1) {
            i8Var = this.f185254h;
            i17 = this.F;
        } else if (i16 == 2) {
            i8Var = this.f185253g;
            i17 = this.G;
        } else if (i16 != 3) {
            i8Var = null;
            i17 = 0;
        } else {
            i8Var = this.f185255i;
            i17 = this.I;
        }
        if (i8Var != null) {
            try {
                String strTrim = i8Var.f195742g.getText().toString().trim();
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.O(strTrim, 0) == 0 && !com.tencent.mm.sdk.platformtools.x8.K0(strTrim);
                boolean z18 = i8Var.f195743h.getVisibility() == 0;
                WeChatTabRedDotEvent weChatTabRedDotEvent = new WeChatTabRedDotEvent();
                f20 f20Var = weChatTabRedDotEvent.f52320g;
                f20Var.f212778a = i16;
                f20Var.f212780c = i17;
                f20Var.f212779b = z18 || z17;
                if (i17 == 0) {
                    f20Var.f212781d = strTrim;
                }
                if (!z18 && !z17) {
                    z16 = false;
                }
                sr.c.f357999a = z16;
                sr.c.f358003e = i17;
                weChatTabRedDotEvent.e();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LauncherUITabView", e16, "notify tab reddot tabIndex [%d]", Integer.valueOf(i16));
            }
        }
    }

    public final void f() {
        View view = this.f185252f.f195739d;
        Boolean bool = Boolean.FALSE;
        view.setTag(R.id.hui, bool);
        this.f185252f.f195739d.setSelected(false);
        this.f185253g.f195739d.setTag(R.id.hui, bool);
        this.f185253g.f195739d.setSelected(false);
        this.f185254h.f195739d.setTag(R.id.hui, bool);
        this.f185254h.f195739d.setSelected(false);
        this.f185255i.f195739d.setTag(R.id.hui, bool);
        this.f185255i.f195739d.setSelected(false);
    }

    public void g(boolean z16) {
        i8 i8Var = this.f185253g;
        i8Var.getClass();
        if (com.tencent.mm.plugin.newtips.model.i.l(z16, i8Var)) {
            return;
        }
        if (z16 && this.f185253g.f195742g.getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUITabView", "unreadTV is VISIBLE just return!", null);
            return;
        }
        this.H = z16;
        setFriendUnreadMargin(-K);
        setTextBold(false);
        this.f185253g.f195742g.setVisibility(4);
        this.f185253g.f195743h.setVisibility(z16 ? 0 : 4);
        i8 i8Var2 = this.f185253g;
        com.tencent.mm.plugin.newtips.model.q qVar = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT;
        i8Var2.getClass();
        com.tencent.mm.plugin.newtips.model.i.b(i8Var2, qVar, z16);
        e(2);
    }

    @Override // com.tencent.mm.ui.v1
    public int getContactTabUnread() {
        return this.F;
    }

    @Override // com.tencent.mm.ui.v1
    public int getCurIdx() {
        return this.f185250d;
    }

    @Override // com.tencent.mm.ui.v1
    public int getFriendTabUnread() {
        return this.G;
    }

    public TextView getFriendUnreadCountView() {
        return this.f185253g.f195742g;
    }

    @Override // com.tencent.mm.ui.v1
    public int getMainTabUnread() {
        return this.E;
    }

    @Override // com.tencent.mm.ui.v1
    public boolean getSettingsPoint() {
        return this.f185249J;
    }

    @Override // com.tencent.mm.ui.v1
    public int getSettingsTabUnread() {
        return this.I;
    }

    @Override // com.tencent.mm.ui.v1
    public boolean getShowFriendPoint() {
        return this.H;
    }

    public void h(boolean z16, String str) {
        i8 i8Var = this.f185253g;
        i8Var.getClass();
        if (com.tencent.mm.plugin.newtips.model.i.l(z16, i8Var)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUITabView", "showFriendTextPoint show:" + z16 + " text:" + str, null);
        com.tencent.mm.plugin.newtips.model.q qVar = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_COUNTER;
        if (!z16 || TextUtils.isEmpty(str)) {
            setTextBold(false);
            this.f185253g.f195742g.setText("");
            this.f185253g.f195742g.setVisibility(4);
            int i16 = this.G;
            if (i16 > 0) {
                j(i16);
            } else {
                i8 i8Var2 = this.f185253g;
                i8Var2.getClass();
                com.tencent.mm.plugin.newtips.model.i.b(i8Var2, qVar, false);
                boolean z17 = this.H;
                if (z17) {
                    g(z17);
                }
            }
        } else {
            this.f185253g.f195742g.setText(str);
            this.f185253g.f195742g.setTextSize(0, is4.a.f(getContext(), R.dimen.ad3) * is4.a.m(getContext()));
            this.f185253g.f195742g.setVisibility(0);
            this.f185253g.f195742g.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(getContext(), 20));
            this.f185253g.f195743h.setVisibility(4);
            if (is4.a.E(this.A)) {
                setFriendUnreadMargin(-L);
            } else {
                setFriendUnreadMargin(-K);
            }
            setTextBold(true);
            i8 i8Var3 = this.f185253g;
            i8Var3.getClass();
            com.tencent.mm.plugin.newtips.model.i.b(i8Var3, qVar, true);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this.f185253g.f195742g, "red_dot_content", str);
        e(2);
    }

    public void i(int i16) {
        this.F = i16;
        if (i16 <= 0) {
            this.f185254h.f195742g.setText("");
            this.f185254h.f195742g.setVisibility(4);
        } else if (i16 > 99) {
            this.f185254h.f195742g.setText("");
            this.f185254h.f195742g.setBackgroundResource(R.raw.badge_count_more);
            this.f185254h.f195742g.setTextSize(0, is4.a.f(getContext(), R.dimen.ad3));
            this.f185254h.f195742g.setVisibility(0);
            this.f185254h.f195743h.setVisibility(4);
        } else {
            this.f185254h.f195742g.setText(String.valueOf(i16));
            this.f185254h.f195742g.setTextSize(0, is4.a.f(getContext(), R.dimen.ad3) * is4.a.m(getContext()));
            this.f185254h.f195742g.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(getContext(), i16));
            this.f185254h.f195742g.setVisibility(0);
            this.f185254h.f195743h.setVisibility(4);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this.f185254h.f195742g, "red_dot_content", Integer.valueOf(i16));
        e(1);
    }

    public void j(int i16) {
        this.G = i16;
        i8 i8Var = this.f185253g;
        boolean z16 = i16 > 0;
        i8Var.getClass();
        if (com.tencent.mm.plugin.newtips.model.i.l(z16, i8Var)) {
            return;
        }
        setFriendUnreadMargin(-K);
        setTextBold(false);
        com.tencent.mm.plugin.newtips.model.q qVar = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_COUNTER;
        if (i16 > 0) {
            if (i16 > 99) {
                this.f185253g.f195742g.setText("");
                this.f185253g.f195742g.setBackgroundResource(R.raw.badge_count_more);
                this.f185253g.f195742g.setTextSize(0, is4.a.f(getContext(), R.dimen.ad3));
                this.f185253g.f195742g.setVisibility(0);
                this.f185253g.f195743h.setVisibility(4);
            } else {
                this.f185253g.f195742g.setText(String.valueOf(i16));
                this.f185253g.f195742g.setTextSize(0, is4.a.f(getContext(), R.dimen.ad3) * is4.a.m(getContext()));
                this.f185253g.f195742g.setVisibility(0);
                this.f185253g.f195742g.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(getContext(), i16));
                this.f185253g.f195743h.setVisibility(4);
            }
            i8 i8Var2 = this.f185253g;
            i8Var2.getClass();
            com.tencent.mm.plugin.newtips.model.i.b(i8Var2, qVar, true);
        } else {
            this.f185253g.f195742g.setText("");
            this.f185253g.f195742g.setVisibility(4);
            i8 i8Var3 = this.f185253g;
            i8Var3.getClass();
            com.tencent.mm.plugin.newtips.model.i.b(i8Var3, qVar, false);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this.f185253g.f195742g, "red_dot_content", Integer.valueOf(i16));
        e(2);
    }

    public void k(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUITabView", "updateMainTabUnread %d", Integer.valueOf(i16));
        this.E = i16;
        if (i16 <= 0) {
            this.f185252f.f195742g.setText("");
            this.f185252f.f195742g.setVisibility(4);
        } else if (i16 > 99) {
            this.f185252f.f195742g.setText("");
            this.f185252f.f195742g.setBackgroundResource(R.raw.badge_count_more);
            this.f185252f.f195742g.setTextSize(0, is4.a.f(getContext(), R.dimen.ad3));
            this.f185252f.f195742g.setVisibility(0);
            this.f185252f.f195742g.setContentDescription(getContext().getString(R.string.k31));
            this.f185252f.f195743h.setVisibility(4);
        } else {
            this.f185252f.f195742g.setText(String.valueOf(i16));
            this.f185252f.f195742g.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(getContext(), i16));
            this.f185252f.f195742g.setTextSize(0, is4.a.f(getContext(), R.dimen.ad3) * is4.a.m(getContext()));
            this.f185252f.f195742g.setVisibility(0);
            this.f185252f.f195742g.setContentDescription(null);
            this.f185252f.f195743h.setVisibility(4);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this.f185252f.f195742g, "red_dot_content", Integer.valueOf(i16));
        e(0);
    }

    public void l(int i16) {
        this.I = i16;
        i8 i8Var = this.f185255i;
        boolean z16 = i16 > 0;
        i8Var.getClass();
        if (com.tencent.mm.plugin.newtips.model.i.l(z16, i8Var)) {
            return;
        }
        com.tencent.mm.plugin.newtips.model.q qVar = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_COUNTER;
        if (i16 > 0) {
            if (i16 > 99) {
                this.f185255i.f195742g.setText("");
                this.f185255i.f195742g.setBackgroundResource(R.raw.badge_count_more);
                this.f185255i.f195742g.setTextSize(0, is4.a.f(getContext(), R.dimen.ad3));
                this.f185255i.f195742g.setVisibility(0);
                this.f185255i.f195743h.setVisibility(4);
            } else {
                this.f185255i.f195742g.setText(String.valueOf(i16));
                this.f185255i.f195742g.setTextSize(0, is4.a.f(getContext(), R.dimen.ad3) * is4.a.m(getContext()));
                this.f185255i.f195742g.setVisibility(0);
                this.f185255i.f195742g.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(getContext(), i16));
                this.f185255i.f195743h.setVisibility(4);
            }
            i8 i8Var2 = this.f185255i;
            i8Var2.getClass();
            com.tencent.mm.plugin.newtips.model.i.b(i8Var2, qVar, true);
        } else {
            this.f185255i.f195742g.setText("");
            this.f185255i.f195742g.setVisibility(4);
            i8 i8Var3 = this.f185255i;
            i8Var3.getClass();
            com.tencent.mm.plugin.newtips.model.i.b(i8Var3, qVar, false);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(this.f185255i.f195742g, "red_dot_content", Integer.valueOf(i16));
        e(3);
    }

    @Override // com.tencent.mm.ui.v1
    public void setOnTabClickListener(u1 u1Var) {
        this.f185251e = u1Var;
    }

    @Override // com.tencent.mm.ui.v1
    public void setTo(int i16) {
        this.f185250d = i16;
        if (i16 == 0) {
            this.f185252f.f195740e.setFocusAlpha(255);
            this.f185253g.f195740e.setFocusAlpha(0);
            this.f185254h.f195740e.setFocusAlpha(0);
            this.f185255i.f195740e.setFocusAlpha(0);
            this.f185252f.f195741f.setTextColor(this.f185256m);
            this.f185253g.f195741f.setTextColor(this.f185260q);
            this.f185254h.f195741f.setTextColor(this.f185260q);
            this.f185255i.f195741f.setTextColor(this.f185260q);
            f();
            this.f185252f.f195739d.setTag(R.id.hui, Boolean.TRUE);
            this.f185252f.f195739d.setSelected(true);
        } else if (i16 == 1) {
            this.f185252f.f195740e.setFocusAlpha(0);
            this.f185253g.f195740e.setFocusAlpha(0);
            this.f185254h.f195740e.setFocusAlpha(255);
            this.f185255i.f195740e.setFocusAlpha(0);
            this.f185252f.f195741f.setTextColor(this.f185260q);
            this.f185253g.f195741f.setTextColor(this.f185260q);
            this.f185254h.f195741f.setTextColor(this.f185256m);
            this.f185255i.f195741f.setTextColor(this.f185260q);
            f();
            this.f185254h.f195739d.setTag(R.id.hui, Boolean.TRUE);
            this.f185254h.f195739d.setSelected(true);
        } else if (i16 == 2) {
            this.f185252f.f195740e.setFocusAlpha(0);
            this.f185253g.f195740e.setFocusAlpha(255);
            this.f185254h.f195740e.setFocusAlpha(0);
            this.f185255i.f195740e.setFocusAlpha(0);
            this.f185252f.f195741f.setTextColor(this.f185260q);
            this.f185253g.f195741f.setTextColor(this.f185256m);
            this.f185254h.f195741f.setTextColor(this.f185260q);
            this.f185255i.f195741f.setTextColor(this.f185260q);
            f();
            this.f185253g.f195739d.setTag(R.id.hui, Boolean.TRUE);
            this.f185253g.f195739d.setSelected(true);
        } else if (i16 == 3) {
            this.f185252f.f195740e.setFocusAlpha(0);
            this.f185253g.f195740e.setFocusAlpha(0);
            this.f185254h.f195740e.setFocusAlpha(0);
            this.f185255i.f195740e.setFocusAlpha(255);
            this.f185252f.f195741f.setTextColor(this.f185260q);
            this.f185253g.f195741f.setTextColor(this.f185260q);
            this.f185254h.f195741f.setTextColor(this.f185260q);
            this.f185255i.f195741f.setTextColor(this.f185256m);
            f();
            this.f185255i.f195739d.setTag(R.id.hui, Boolean.TRUE);
            this.f185255i.f195739d.setSelected(true);
        }
        this.f185267x = System.currentTimeMillis();
        this.f185268y = this.f185250d;
    }

    public LauncherUIBottomTabView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f185250d = 0;
        this.f185256m = 0;
        this.f185260q = 0;
        this.f185267x = 0L;
        this.f185268y = -1;
        this.f185269z = 0;
        this.B = new g8(this);
        this.C = new h8(this);
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = false;
        this.I = 0;
        this.f185249J = false;
        this.A = context;
        d();
    }

    public LauncherUIBottomTabView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f185250d = 0;
        this.f185256m = 0;
        this.f185260q = 0;
        this.f185267x = 0L;
        this.f185268y = -1;
        this.f185269z = 0;
        this.B = new g8(this);
        this.C = new h8(this);
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = false;
        this.I = 0;
        this.f185249J = false;
        this.A = context;
        d();
    }
}

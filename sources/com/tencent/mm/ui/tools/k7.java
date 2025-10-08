package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.graphics.Color;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.search.RepairerConfigVoiceSearchNewStyle;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes12.dex */
public class k7 {

    /* renamed from: b */
    public final boolean f197209b;

    /* renamed from: i */
    public j7 f197216i;

    /* renamed from: j */
    public final boolean f197217j;

    /* renamed from: o */
    public i7 f197222o;

    /* renamed from: p */
    public com.tencent.mm.ui.y9 f197223p;

    /* renamed from: q */
    public h7 f197224q;

    /* renamed from: c */
    public boolean f197210c = false;

    /* renamed from: d */
    public boolean f197211d = false;

    /* renamed from: e */
    public boolean f197212e = true;

    /* renamed from: f */
    public MenuItem f197213f = null;

    /* renamed from: g */
    public final com.tencent.mm.sdk.platformtools.q3 f197214g = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: h */
    public v2 f197215h = null;

    /* renamed from: k */
    public int f197218k = R.string.tj;

    /* renamed from: l */
    public boolean f197219l = false;

    /* renamed from: m */
    public boolean f197220m = false;

    /* renamed from: n */
    public boolean f197221n = false;

    /* renamed from: a */
    public final String f197208a = "MicroMsg.SearchViewHelper-" + String.valueOf(System.currentTimeMillis());

    public k7() {
        this.f197209b = false;
        this.f197217j = true;
        this.f197217j = true;
        this.f197209b = false;
    }

    public void a() {
        v2 v2Var = this.f197215h;
        if (v2Var != null) {
            v2Var.b();
        }
    }

    public void b() {
        MenuItem menuItem;
        if (!this.f197210c || (menuItem = this.f197213f) == null) {
            return;
        }
        if (!this.f197209b) {
            h7 h7Var = this.f197224q;
            if (h7Var != null) {
                h7Var.collapseActionView();
                return;
            }
            return;
        }
        try {
            ViewGroup viewGroup = (ViewGroup) menuItem.getActionView().getParent();
            if (viewGroup != null) {
                viewGroup.removeView(viewGroup.findViewById(R.id.cob));
            }
        } catch (Exception unused) {
        }
        h7 h7Var2 = this.f197224q;
        if (h7Var2 != null) {
            h7Var2.collapseActionView();
        }
    }

    public void c(boolean z16) {
        if (this.f197210c) {
            return;
        }
        this.f197212e = z16;
        if (this.f197213f != null) {
            this.f197214g.post(new f7(this));
        } else {
            this.f197211d = true;
        }
    }

    public void d(FragmentActivity fragmentActivity, boolean z16, Menu menu) {
        MenuItem menuItem;
        ViewGroup viewGroup;
        boolean z17 = this.f197210c;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f197214g;
        if (z17) {
            this.f197210c = false;
            try {
                if (qt4.b.c() && oj.s0() && (menuItem = this.f197213f) != null && (viewGroup = (ViewGroup) menuItem.getActionView().getParent()) != null) {
                    viewGroup.removeView(viewGroup.findViewById(R.id.cob));
                }
            } catch (Exception unused) {
            }
            n(menu);
            i7 i7Var = this.f197222o;
            if (i7Var != null) {
                ((rz2.d) i7Var).f351163a.finish();
            }
            v2 v2Var = this.f197215h;
            if (v2Var != null) {
                v2Var.f(false);
            }
            q3Var.post(new u6(this, fragmentActivity, z16));
            if (this.f197216i != null) {
                q3Var.post(new v6(this));
            }
        }
        q3Var.post(new w6(this, fragmentActivity));
    }

    public void e(FragmentActivity fragmentActivity, boolean z16, Menu menu) {
        if (this.f197210c) {
            return;
        }
        this.f197210c = true;
        o();
        k(fragmentActivity, menu);
        this.f197214g.post(new g7(this, fragmentActivity, z16));
        j7 j7Var = this.f197216i;
        if (j7Var != null) {
            j7Var.O5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.Menu f(android.view.Menu r4, android.app.Activity r5) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof tw4.g4
            java.lang.String r1 = r3.f197208a
            r2 = 0
            if (r0 != 0) goto L28
            com.tencent.mm.ui.y9 r0 = r3.f197223p
            if (r0 == 0) goto L1d
            java.lang.String r5 = "getCurrentMenu, mActivityController."
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
            com.tencent.mm.ui.y9 r5 = r3.f197223p
            com.tencent.mm.ui.tools.e r5 = r5.D
            if (r5 == 0) goto L28
            boolean r0 = r5.f197094c
            if (r0 == 0) goto L28
            tw4.g4 r5 = r5.f197095d
            goto L29
        L1d:
            boolean r0 = r5 instanceof com.tencent.mm.ui.MMActivity
            if (r0 == 0) goto L28
            com.tencent.mm.ui.MMActivity r5 = (com.tencent.mm.ui.MMActivity) r5
            tw4.g4 r5 = r5.getMenu()
            goto L29
        L28:
            r5 = r2
        L29:
            if (r5 == 0) goto L3e
            int r4 = r5.size()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r0 = "getCurrentMenu, localmenu size = %s."
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r4)
            r4 = r5
            goto L43
        L3e:
            java.lang.String r5 = "getCurrentMenu, localmenu is null."
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
        L43:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.k7.f(android.view.Menu, android.app.Activity):android.view.Menu");
    }

    public String g() {
        v2 v2Var = this.f197215h;
        return v2Var != null ? v2Var.getSearchContent() : "";
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return this.f197212e;
    }

    public void j(FragmentActivity fragmentActivity, Menu menu) {
        if (fragmentActivity == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f197208a, "on add search menu, activity is null", null);
            return;
        }
        if (this.f197215h == null) {
            if (this.f197217j) {
                ActionBarSearchView actionBarSearchView = new ActionBarSearchView(fragmentActivity);
                this.f197215h = actionBarSearchView;
                if (this.f197219l) {
                    actionBarSearchView.findViewById(R.id.h7).setBackgroundColor(actionBarSearchView.getResources().getColor(R.color.u));
                    actionBarSearchView.findViewById(R.id.mes).setBackgroundResource(R.drawable.is);
                    ((TextView) actionBarSearchView.f196739d).setTextColor(Color.parseColor("#7D90A9"));
                    ((WeImageView) actionBarSearchView.findViewById(R.id.meb)).setIconColor(Color.parseColor("#6B6B6B"));
                    actionBarSearchView.f196740e.setTextColor(Color.parseColor("#CCFFFFFF"));
                    actionBarSearchView.f196740e.setHintTextColor(Color.parseColor("#4DFFFFFF"));
                }
            } else {
                SearchViewNotRealTimeHelper searchViewNotRealTimeHelper = new SearchViewNotRealTimeHelper(fragmentActivity);
                this.f197215h = searchViewNotRealTimeHelper;
                searchViewNotRealTimeHelper.setNotRealCallBack(null);
            }
            this.f197215h.setAutoMatchKeywords(false);
            this.f197215h.setKeywords(null);
        }
        this.f197215h.setCallBack(new x6(this));
        this.f197215h.e(h() && !(qy1.d.g().c(new RepairerConfigVoiceSearchNewStyle()) == 1 && !oj.T()));
        this.f197215h.setOnEditorActionListener(new y6(this));
        MenuItem menuItemAdd = menu.add(0, R.id.jha, 0, this.f197218k);
        this.f197213f = menuItemAdd;
        menuItemAdd.setEnabled(true);
        if (!this.f197221n) {
            if (this.f197219l) {
                this.f197213f.setIcon(gk.e(fragmentActivity, R.raw.actionbar_icon_dark_search, fragmentActivity.getResources().getColor(R.color.BW_100_Alpha_0_8)));
            } else {
                this.f197213f.setIcon(gk.e(fragmentActivity, R.raw.actionbar_icon_dark_search, fragmentActivity.getResources().getColor(R.color.FG_0)));
            }
        }
        if (!this.f197215h.d()) {
            this.f197213f.setActionView((View) this.f197215h);
        } else if (((View) this.f197215h).getParent() == null) {
            ((ViewGroup) fragmentActivity.findViewById(R.id.tbb)).addView((View) this.f197215h);
        }
        boolean z16 = this.f197209b;
        if (z16) {
            this.f197213f.setShowAsAction(9);
        } else {
            this.f197213f.setShowAsAction(2);
        }
        if (z16) {
            this.f197224q = new z6(this, fragmentActivity, menu);
        } else {
            this.f197224q = new a7(this, fragmentActivity, menu);
        }
        this.f197215h.setBackClickCallback(new b7(this));
    }

    public final void k(Activity activity, Menu menu) {
        if (this.f197210c || this.f197211d) {
            this.f197211d = false;
            if ((activity instanceof MMActivity) && !this.f197220m) {
                if (this.f197219l) {
                    ((MMActivity) activity).setActionbarColor(activity.getResources().getColor(R.color.u));
                } else {
                    ((MMActivity) activity).setActionbarColor(activity.getResources().getColor(R.color.a));
                }
            }
            if (menu != null) {
                for (int i16 = 0; i16 < menu.size(); i16++) {
                    MenuItem item = menu.getItem(i16);
                    if (item.getItemId() != R.id.jha) {
                        item.setVisible(false);
                    }
                }
            }
            this.f197214g.postDelayed(new e7(this, activity), 128L);
        }
    }

    public boolean l(int i16, KeyEvent keyEvent) {
        if (4 != i16 || !this.f197210c) {
            return false;
        }
        b();
        return true;
    }

    public void m(Activity activity, Menu menu) {
        String str = this.f197208a;
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "on hanle status fail, activity is null", null);
            return;
        }
        Menu menuF = f(menu, activity);
        MenuItem menuItem = this.f197213f;
        if (menuItem == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "can not find search menu, error", null);
        } else {
            menuItem.setOnMenuItemClickListener(new c7(this));
            k(activity, menuF);
        }
    }

    public void n(Menu menu) {
        if (menu != null) {
            for (int i16 = 0; i16 < menu.size(); i16++) {
                MenuItem item = menu.getItem(i16);
                if (item.getItemId() != R.id.jha) {
                    item.setVisible(true);
                }
            }
        }
    }

    public void o() {
    }

    public void p() {
    }

    public void q(CharSequence charSequence) {
        v2 v2Var = this.f197215h;
        if (v2Var == null) {
            return;
        }
        v2Var.setHint(charSequence);
    }

    public void r(String str) {
        v2 v2Var = this.f197215h;
        if (v2Var == null) {
            return;
        }
        v2Var.setSearchContent(str);
    }

    public k7(boolean z16, boolean z17) {
        this.f197209b = false;
        this.f197217j = true;
        this.f197217j = z16;
        this.f197209b = z17;
    }
}

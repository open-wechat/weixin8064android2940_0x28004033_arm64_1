package com.tencent.mm.pluginsdk.ui.applet;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.patmsg.ui.AvatarPatTipImageView;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import java.util.ArrayList;
import java.util.List;
import xp4.c2;
import xp4.f2;
import xp4.g2;
import xp4.h2;
import xp4.i2;
import xp4.j2;
import xp4.t1;
import xp4.u1;
import yw.a;
import zw.f;
import zw.j;
import zw.k;

/* loaded from: classes7.dex */
public class ContactListExpandPreference extends Preference {
    public int K;
    public f L;
    public j M;

    public ContactListExpandPreference(Context context, int i16) {
        super(context);
        this.K = -1;
        if (i16 == 0) {
            T();
        } else if (i16 == 1) {
            this.K = 1;
            ((a) ((k) n0.c(k.class))).getClass();
            this.M = new j2();
        }
        this.G = R.layout.bz7;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void E() {
        f fVar = this.L;
        if (fVar != null) {
            ((t1) fVar).b();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        View childAt;
        if (this.K == 1) {
            j2 j2Var = (j2) this.M;
            j2Var.f426009e = view;
            ViewGroup viewGroup = view.getId() == R.id.ceh ? (ViewGroup) view : (ViewGroup) view.findViewById(R.id.ceh);
            int i16 = j2Var.f426006b;
            if (i16 == 0) {
                viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getResources().getDimensionPixelSize(R.dimen.hp), viewGroup.getPaddingRight(), viewGroup.getResources().getDimensionPixelSize(R.dimen.hx));
            } else if (i16 == (j2Var.f426005a.getCount() / u1.M) - 1) {
                viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getResources().getDimensionPixelSize(R.dimen.hp));
            } else {
                viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getResources().getDimensionPixelSize(R.dimen.hx), viewGroup.getPaddingRight(), viewGroup.getResources().getDimensionPixelSize(R.dimen.hx));
            }
            u1 u1Var = j2Var.f426005a;
            int i17 = u1Var.f426147u;
            int i18 = u1.M;
            int i19 = i17 % i18;
            if ((i19 == i18 - 1 || i19 == 0) && j2Var.f426008d && j2Var.f426006b == (u1Var.getCount() / u1.M) - 1) {
                viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), 0);
            } else if (!j2Var.f426008d) {
                u1 u1Var2 = j2Var.f426005a;
                if (u1Var2.f426147u % u1.M == 0 && j2Var.f426006b == (u1Var2.getCount() / u1.M) - 1) {
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), (int) viewGroup.getContext().getResources().getDimension(R.dimen.j3));
                }
            }
            if (j2Var.f426005a != null) {
                viewGroup.setOnClickListener(j2Var.f426012h);
                if (viewGroup.getChildCount() > u1.M) {
                    viewGroup.removeViews(0, viewGroup.getChildCount() - u1.M);
                    viewGroup.requestLayout();
                }
                for (int i26 = 0; i26 < j2Var.f426007c; i26++) {
                    if (viewGroup.getChildAt(i26) == null) {
                        childAt = View.inflate(viewGroup.getContext(), R.layout.chc, null);
                        viewGroup.addView(childAt);
                    } else {
                        childAt = viewGroup.getChildAt(i26);
                    }
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 49;
                    if (u1.M == 4) {
                        int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(R.dimen.i_);
                        layoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
                    } else {
                        int dimensionPixelSize2 = viewGroup.getResources().getDimensionPixelSize(R.dimen.hx);
                        layoutParams.setMargins(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
                    }
                    u1 u1Var3 = j2Var.f426005a;
                    if (!(u1Var3.f426140n ? u1Var3.f426142p : d3.E4(u1Var3.C)) && j2Var.f426005a.f426147u == 1) {
                        int dimensionPixelSize3 = viewGroup.getResources().getDimensionPixelSize(R.dimen.p);
                        layoutParams.setMargins(dimensionPixelSize3, 0, dimensionPixelSize3, 0);
                    }
                    childAt.setLayoutParams(layoutParams);
                    int i27 = (j2Var.f426006b * j2Var.f426007c) + i26;
                    j2Var.f426005a.getView(i27, childAt, viewGroup);
                    if (j2Var.f426010f != null) {
                        childAt.setOnClickListener(new f2(j2Var, viewGroup, i27));
                    }
                    if (j2Var.f426011g != null) {
                        childAt.setOnLongClickListener(new g2(j2Var, viewGroup, i27));
                    }
                    AvatarPatTipImageView avatarPatTipImageView = (AvatarPatTipImageView) childAt.findViewById(R.id.m7e);
                    avatarPatTipImageView.setOnDoubleClickListener(new h2(j2Var));
                    avatarPatTipImageView.setOnClickListener(new i2(j2Var, viewGroup, i27));
                }
                u1 u1Var4 = j2Var.f426005a;
                if ((u1Var4.f426140n ? u1Var4.f426142p : d3.E4(u1Var4.C)) || j2Var.f426005a.f426147u > 1) {
                    ((LinearLayout) viewGroup).setGravity(17);
                } else {
                    ((LinearLayout) viewGroup).setGravity(19);
                }
            }
        }
        super.F(view);
    }

    public final void T() {
        this.K = 0;
        ((a) ((k) n0.c(k.class))).getClass();
        this.L = new t1(this.f186180d);
    }

    public void V() {
        f fVar = this.L;
        if (fVar != null) {
            u1 u1Var = ((t1) fVar).f426119f;
            u1Var.f426138i = false;
            u1Var.h();
        }
    }

    public void W(String str, List list, boolean z16) {
        f fVar = this.L;
        if (fVar != null) {
            t1 t1Var = (t1) fVar;
            t1Var.f426123j = str;
            if (list == null) {
                list = new ArrayList(0);
            }
            u1 u1Var = t1Var.f426119f;
            u1Var.f426152z = true;
            u1Var.f426135f = list;
            u1Var.F = z16;
            u1Var.f426134e = null;
            t1Var.a(str);
        }
    }

    public void X(List list) {
        W(null, list, true);
    }

    public void Y(r rVar, String str) {
        f fVar = this.L;
        if (fVar != null) {
            t1 t1Var = (t1) fVar;
            t1Var.getClass();
            if (rVar == null || str == null) {
                return;
            }
            t1Var.f426115b = rVar;
            t1Var.f426116c = str;
            ((h0) rVar).m(str, true);
        }
    }

    public void Z(List list) {
        f fVar = this.L;
        if (fVar != null) {
            u1 u1Var = ((t1) fVar).f426119f;
            u1Var.f426152z = true;
            u1Var.f426135f = list;
            u1Var.h();
        }
    }

    public ContactListExpandPreference a0(boolean z16) {
        f fVar = this.L;
        if (fVar != null) {
            ((t1) fVar).f426119f.f426150x = z16;
        }
        return this;
    }

    public ContactListExpandPreference b0(boolean z16) {
        f fVar = this.L;
        if (fVar != null) {
            ((t1) fVar).f426119f.f426149w = z16;
        }
        return this;
    }

    public void c0(boolean z16) {
        f fVar = this.L;
        if (fVar != null) {
            ((t1) fVar).c(z16);
        }
    }

    public ContactListExpandPreference d0(boolean z16) {
        f fVar = this.L;
        if (fVar != null) {
            ((t1) fVar).f426119f.f426151y = z16;
        }
        return this;
    }

    public void f0(c2 c2Var) {
        f fVar = this.L;
        if (fVar != null) {
            ((t1) fVar).f426122i = c2Var;
        }
    }

    public ContactListExpandPreference(Context context) {
        super(context);
        this.K = -1;
        T();
        this.G = R.layout.bz7;
    }

    public ContactListExpandPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = -1;
        T();
        this.G = R.layout.bz7;
    }

    public ContactListExpandPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = -1;
        T();
        this.G = R.layout.bz7;
    }
}

package com.tencent.mm.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.f96;

/* loaded from: classes9.dex */
public class i8 implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public View f195739d;

    /* renamed from: e, reason: collision with root package name */
    public TabIconView f195740e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f195741f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f195742g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f195743h;

    /* renamed from: i, reason: collision with root package name */
    public String f195744i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ LauncherUIBottomTabView f195745m;

    public i8(LauncherUIBottomTabView launcherUIBottomTabView) {
        this.f195745m = launcherUIBottomTabView;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return this.f195744i;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f195739d;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        this.f195742g.setVisibility(4);
        this.f195743h.setVisibility(z16 ? 0 : 4);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        if (!z16) {
            this.f195742g.setText("");
            this.f195742g.setVisibility(4);
            return true;
        }
        int i16 = f96Var.f398894d;
        LauncherUIBottomTabView launcherUIBottomTabView = this.f195745m;
        if (i16 > 99) {
            this.f195742g.setText("");
            this.f195742g.setBackgroundResource(R.raw.badge_count_more);
            this.f195742g.setTextSize(0, is4.a.f(launcherUIBottomTabView.getContext(), R.dimen.f37437ad3));
            this.f195742g.setVisibility(0);
            this.f195743h.setVisibility(4);
            return true;
        }
        this.f195742g.setText(String.valueOf(i16));
        this.f195742g.setTextSize(0, is4.a.f(launcherUIBottomTabView.getContext(), R.dimen.f37437ad3) * is4.a.m(launcherUIBottomTabView.getContext()));
        this.f195742g.setVisibility(0);
        this.f195742g.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(launcherUIBottomTabView.getContext(), f96Var.f398894d));
        this.f195743h.setVisibility(4);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        if (!z16) {
            this.f195742g.setText("");
            this.f195742g.setVisibility(4);
            return true;
        }
        this.f195742g.setText(this.f195745m.getResources().getString(R.string.k29));
        this.f195742g.setBackgroundResource(R.drawable.asx);
        this.f195742g.setTextSize(0, is4.a.f(r1.getContext(), R.dimen.f36452bc));
        this.f195742g.setVisibility(0);
        this.f195743h.setVisibility(4);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
        com.tencent.mm.plugin.newtips.model.i.b(this, qVar, z16);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}

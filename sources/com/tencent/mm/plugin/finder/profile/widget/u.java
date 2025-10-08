package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.s72;

/* loaded from: classes2.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f117891a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f117892b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f117893c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f117894d;

    public u(View header, AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(header, "header");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f117891a = activity;
        this.f117892b = oh5.h.a(new t(header));
        this.f117893c = oh5.h.a(new r(this));
        this.f117894d = oh5.h.a(new s(this));
    }

    public final void a(String username) {
        String string;
        s72 s72Var;
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) com.tencent.mm.plugin.finder.profile.uic.n2.f117144s.get(username);
        String str = "";
        if (j2Var == null || (s72Var = j2Var.f116973p) == null || (string = s72Var.getString(0)) == null) {
            string = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "[handleIPAndMcn] agencyName:".concat(string), null);
        if (((Number) ((o32.g) ((oh5.n) a20.f119277w8).getValue()).p()).intValue() == 1 && !x8.K0(string)) {
            str = "" + this.f117891a.getResources().getString(R.string.ez7, string);
        }
        boolean z16 = str.length() > 0;
        oh5.g gVar = this.f117893c;
        if (!z16) {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
        } else {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(0);
            ((TextView) ((oh5.n) this.f117894d).getValue()).setText(wk5.n0.q0(str).toString());
        }
    }
}

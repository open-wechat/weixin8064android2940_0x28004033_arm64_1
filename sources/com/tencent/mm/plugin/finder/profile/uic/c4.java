package com.tencent.mm.plugin.finder.profile.uic;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.AppBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f116651d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f116652e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(g4 g4Var, Long l16) {
        super(0);
        this.f116651d = g4Var;
        this.f116652e = l16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        g4 g4Var = this.f116651d;
        g4Var.D3();
        AppCompatActivity activity = g4Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        AppBarLayout appBarLayoutK3 = ((i0) d05.z.f207384a.a(activity).a(i0.class)).K3();
        kotlin.jvm.internal.o.f(appBarLayoutK3, "<get-appBarLayout>(...)");
        ViewGroup.LayoutParams layoutParams = appBarLayoutK3.getLayoutParams();
        androidx.coordinatorlayout.widget.c cVar = layoutParams instanceof androidx.coordinatorlayout.widget.c ? (androidx.coordinatorlayout.widget.c) layoutParams : null;
        Object obj = cVar != null ? cVar.f6681a : null;
        AppBarLayout.Behavior behavior = obj instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) obj : null;
        if (behavior != null) {
            behavior.z(appBarLayoutK3.getHeight() * (-1));
        }
        g4Var.S3();
        g4Var.N3().postDelayed(new b4(g4Var), 200L);
        if (this.f116652e == null) {
            g4Var.Q3("channel_profile_recentviewed", 1, 1);
        } else {
            g4Var.R3("view_clk");
        }
        return oh5.f0.f319900a;
    }
}

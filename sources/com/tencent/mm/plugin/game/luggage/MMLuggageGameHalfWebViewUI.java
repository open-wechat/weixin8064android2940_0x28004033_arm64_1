package com.tencent.mm.plugin.game.luggage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import java.util.Objects;
import kotlin.Metadata;

@tw4.a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/MMLuggageGameHalfWebViewUI;", "Lcom/tencent/mm/plugin/game/luggage/MMLuggageGameWebViewUI;", "<init>", "()V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MMLuggageGameHalfWebViewUI extends MMLuggageGameWebViewUI {

    /* renamed from: m, reason: collision with root package name */
    public int f131090m;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f131089i = oh5.h.a(new w0(this));

    /* renamed from: n, reason: collision with root package name */
    public boolean f131091n = true;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f131092o = oh5.h.a(new z0(this));

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f131093p = oh5.h.a(new a1(this));

    @Override // com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI
    public com.tencent.mm.plugin.game.luggage.page.x0 L6(Bundle params, String url) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(url, "url");
        zc.o0 o0VarG = p1.g(this, url);
        StringBuilder sb6 = new StringBuilder("createPage, wc : ");
        sb6.append(o0VarG != null);
        m2.j("MicroMsg.MMLuggageGameHalfWebViewUI", sb6.toString(), null);
        if (o0VarG == null) {
            zc.x xVar = this.f131094e.f443465j;
            kotlin.jvm.internal.o.f(xVar, "getCtrl(...)");
            return new com.tencent.mm.plugin.game.luggage.page.d(xVar, null, params);
        }
        com.tencent.mm.plugin.game.luggage.page.b0 b0Var = (com.tencent.mm.plugin.game.luggage.page.b0) o0VarG.h();
        if ((b0Var != null ? b0Var.getParent() : null) instanceof ViewGroup) {
            ViewParent parent = b0Var.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(b0Var);
        }
        zc.x xVar2 = this.f131094e.f443465j;
        kotlin.jvm.internal.o.f(xVar2, "getCtrl(...)");
        return new com.tencent.mm.plugin.game.luggage.page.c(xVar2, o0VarG, params);
    }

    @Override // com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI
    public void O6(View view) {
    }

    public final double P6() {
        return ((Number) ((oh5.n) this.f131089i).getValue()).doubleValue();
    }

    public final void Q6(ViewGroup viewGroup) {
        Objects.toString(viewGroup);
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof ViewGroup) {
                childAt.setBackgroundResource(0);
                Q6((ViewGroup) childAt);
            } else if (!kotlin.jvm.internal.o.b(childAt, (View) ((oh5.n) this.f131092o).getValue())) {
                Objects.toString(childAt);
                childAt.setBackgroundColor(0);
            }
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bga;
    }

    @Override // com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(R.anim.f34630bc, R.anim.f34631bd);
        float floatExtra = getIntent().getFloatExtra("KHalfScreenHeightPercent", -1.0f);
        if (floatExtra <= 0.0f || floatExtra > 1.0f) {
            int intExtra = getIntent().getIntExtra("KHalfScreenHeight", (int) P6());
            this.f131090m = intExtra;
            this.f131090m = lk.a(this, intExtra);
            this.f131091n = true;
        } else {
            this.f131090m = (int) (floatExtra * P6());
            this.f131091n = false;
        }
        if (this.f131090m > P6()) {
            this.f131090m = (int) P6();
        }
        boolean zC = oj.C();
        oh5.g gVar = this.f131092o;
        if (zC) {
            ((View) ((oh5.n) gVar).getValue()).setBackgroundResource(R.color.f36055td);
        }
        ((View) ((oh5.n) gVar).getValue()).setOnClickListener(new y0(this));
        this.f131094e.f443458c.setAnimation(AnimationUtils.loadAnimation(this, R.anim.f34657c4));
        ((GameRoundContainerView) ((oh5.n) this.f131093p).getValue()).addView(this.f131094e.f443458c, new ViewGroup.LayoutParams(-1, this.f131090m));
        if (this.f131091n) {
            return;
        }
        try {
            if (getWindow() != null) {
                View viewFindViewById = getWindow().getDecorView().findViewById(android.R.id.content);
                kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                View childAt = ((ViewGroup) viewFindViewById).getChildAt(0);
                kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                Q6((ViewGroup) childAt);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}

package p62;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class v1 extends FinderLiveAnchorUIC {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC
    public com.tencent.mm.plugin.finder.live.view.k0 B3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return new com.tencent.mm.plugin.finder.live.view.y1((MMActivity) activity, getFragment(), null);
    }

    @Override // com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC
    public void C3() {
        if (getActivity() instanceof MMActivity) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).setSelfNavigationBarVisible(8);
        }
        getContext().getWindow().addFlags(2097280);
        getContext().getWindow().addFlags(67108864);
        getContext().getWindow().getDecorView().setSystemUiVisibility(1792);
        getContext().getWindow().clearFlags(67108864);
        getContext().getWindow().addFlags(Integer.MIN_VALUE);
        getContext().getWindow().setStatusBarColor(0);
        getContext().getWindow().setNavigationBarColor(0);
        getContext().getWindow().setFormat(-3);
        getContext().getWindow().setSoftInputMode(51);
    }

    @Override // com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC
    public void E3() {
        tb2.e eVar = tb2.e.f363001m;
        boolean z16 = false;
        if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).E1) {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.plugin.finder.live.view.b9 b9Var = this.f105692h;
            if (b9Var != null) {
                b9Var.F1();
            }
            ji1.h0.b();
            com.tencent.mm.sdk.platformtools.m2.j(this.f105688d, "tryShowFloatBallWhenExitPage resumeFloatBall", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        String str = this.f105688d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[LiveLifecycler]onStop " + this, null);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f105690f;
        if (k0Var != null) {
            k0Var.stop();
        }
        tb2.e eVar = tb2.e.f363001m;
        boolean z16 = false;
        if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).E1) {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.plugin.finder.live.view.b9 b9Var = this.f105692h;
            if (b9Var != null) {
                b9Var.F1();
            }
            ji1.h0.b();
            com.tencent.mm.sdk.platformtools.m2.j(str, "onStop resumeFloatBall", null);
        }
    }
}

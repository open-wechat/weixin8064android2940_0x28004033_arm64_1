package com.tencent.mm.plugin.finder.profile.uic;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TingFinderProfileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.pigeon.ting.TingEmbedCallbackApi;
import com.tencent.pigeon.ting.TingEmbedPageType;
import dl.xy;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class FinderProfileTingMusicFlutterUIC extends kl {

    /* renamed from: i, reason: collision with root package name */
    public bd0.p1 f116561i;

    /* renamed from: m, reason: collision with root package name */
    public bd0.r1 f116562m;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f116563n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderProfileTingMusicFlutterUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f116563n = new IListener<TingFinderProfileEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileTingMusicFlutterUIC$tingFinderProfileEvent$1
            {
                this.__eventId = 1837692789;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                TingFinderProfileEvent event = (TingFinderProfileEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("tingFinderProfileEvent type ");
                xy xyVar = event.f52234g;
                sb6.append(xyVar.f214608a);
                sb6.append(", listType = ");
                sb6.append(xyVar.f214609b);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTIngMusicFlutterUIC", sb6.toString(), null);
                if (!kotlin.jvm.internal.o.b(xyVar.f214608a, "refreshList") || !kotlin.jvm.internal.o.b(xyVar.f214609b, "music")) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTIngMusicFlutterUIC", "tingFinderProfileEvent reloadPage!!", null);
                ((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).getClass();
                TingEmbedCallbackApi tingEmbedCallbackApi = v84.b.f380241g;
                if (tingEmbedCallbackApi == null) {
                    return false;
                }
                tingEmbedCallbackApi.onReloadPage(TingEmbedPageType.FINDER_PROFILE_MUSIC.ordinal(), mj.f117138d);
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.df8;
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Fragment fragment = getFragment();
        FinderProfileTingMusicFragment finderProfileTingMusicFragment = fragment instanceof FinderProfileTingMusicFragment ? (FinderProfileTingMusicFragment) fragment : null;
        if (finderProfileTingMusicFragment != null && finderProfileTingMusicFragment.f116564t != null) {
            View viewFindViewById = findViewById(R.id.j8p);
            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewFindViewById;
            View viewFindViewById2 = findViewById(R.id.q5y);
            if (viewFindViewById2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingMusicFlutterUIC", "initLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileTingMusicFlutterUIC", "initLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            kotlinx.coroutines.l.d(getMainScope(), null, null, new lj(this, viewGroup, null), 3, null);
        }
        if (isSelf() && isSelfFlag()) {
            this.f116563n.alive();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (isSelf() && isSelfFlag()) {
            this.f116563n.dead();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        bd0.r1 r1Var = this.f116562m;
        if (r1Var != null) {
            r1Var.a();
        }
    }
}

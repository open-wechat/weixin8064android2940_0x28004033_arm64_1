package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderFriendLikeLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderFriendLikeFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderBaseGridFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/fb;", "Lcom/tencent/mm/plugin/finder/feed/eb;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFriendLikeFeedUI extends FinderBaseGridFeedUI<com.tencent.mm.plugin.finder.feed.fb, com.tencent.mm.plugin.finder.feed.eb> {

    /* renamed from: q, reason: collision with root package name */
    public final String f103429q = "Finder.FinderFriendLikeFeedUI";

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.eb f103430r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.fb f103431s;

    /* renamed from: t, reason: collision with root package name */
    public String f103432t;

    /* renamed from: u, reason: collision with root package name */
    public String f103433u;

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.t0 T6() {
        com.tencent.mm.plugin.finder.feed.eb ebVar = this.f103430r;
        if (ebVar != null) {
            return ebVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.j1 U6() {
        com.tencent.mm.plugin.finder.feed.fb fbVar = this.f103431s;
        if (fbVar != null) {
            return fbVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void V6() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void W6() throws Resources.NotFoundException {
        String stringExtra = getIntent().getStringExtra("KEY_USERNAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f103432t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_NICKNAME");
        this.f103433u = stringExtra2 != null ? stringExtra2 : "";
        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.pa paVar = (dz0.pa) mVarC;
        String strX6 = X6();
        String str = this.f103433u;
        if (str == null) {
            kotlin.jvm.internal.o.o("targetNickname");
            throw null;
        }
        this.f103433u = dz0.pa.q4(paVar, strX6, str, false, 4, null);
        StringBuilder sb6 = new StringBuilder("initOnCreate ");
        sb6.append(X6());
        sb6.append(", ");
        String str2 = this.f103433u;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("targetNickname");
            throw null;
        }
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j(this.f103429q, sb6.toString(), null);
        if (X6().length() > 0) {
            wg0.a aVarS = rg0.j1.s(r53.i3.class);
            kotlin.jvm.internal.o.e(aVarS, "null cannot be cast to non-null type com.tencent.mm.plugin.messenger.foundation.api.IMessengerStorage");
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) aVarS)).fa().n(X6(), true);
            String string = getContext().getResources().getString(R.string.d0p);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = getContext().getResources().getString(R.string.f57);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            if (d3VarN != null) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity context = getContext();
                Object[] objArr = new Object[1];
                if (d3VarN.I != 1) {
                    string = string2;
                }
                objArr[0] = string;
                String string3 = getString(R.string.cvm, objArr);
                ((w90.e) xVar).getClass();
                setMMTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string3));
            } else {
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity context2 = getContext();
                String string4 = getString(R.string.cvm, string);
                ((w90.e) xVar2).getClass();
                setMMTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, string4));
            }
        }
        FinderFriendLikeLoader finderFriendLikeLoader = new FinderFriendLikeLoader(X6(), ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderFriendLikeLoader.f101595e = new i3(finderFriendLikeLoader, this);
        this.f103430r = new com.tencent.mm.plugin.finder.feed.eb(this, 0, 0, finderFriendLikeLoader);
        com.tencent.mm.plugin.finder.feed.fb fbVar = new com.tencent.mm.plugin.finder.feed.fb(this, 0, 0, true);
        this.f103431s = fbVar;
        com.tencent.mm.plugin.finder.feed.eb ebVar = this.f103430r;
        if (ebVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        fbVar.f101168p = ebVar;
        if (com.tencent.mm.sdk.platformtools.x8.K0(X6())) {
            finish();
        }
    }

    public final String X6() {
        String str = this.f103432t;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.o.o("targetUsername");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aj6;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }
}

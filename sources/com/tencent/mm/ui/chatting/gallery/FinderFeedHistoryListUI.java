package com.tencent.mm.ui.chatting.gallery;

import android.content.Intent;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.conv.FinderConvSearchFeedFragment;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/ui/chatting/gallery/FinderFeedHistoryListUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lox4/b;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderFeedHistoryListUI extends MMActivity implements ox4.b {

    /* renamed from: m */
    public static final /* synthetic */ int f188589m = 0;

    /* renamed from: e */
    public ox4.a f188590e;

    /* renamed from: g */
    public q00.e f188592g;

    /* renamed from: f */
    public String f188591f = "";

    /* renamed from: h */
    public String f188593h = "";

    /* renamed from: i */
    public final oh5.g f188594i = oh5.h.a(z.f189554d);

    public final iw0.r K6() {
        return (iw0.r) ((oh5.n) this.f188594i).getValue();
    }

    public void L6(boolean z16, List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        q00.e eVar = this.f188592g;
        if (eVar != null) {
            FinderConvSearchFeedFragment finderConvSearchFeedFragment = (FinderConvSearchFeedFragment) eVar;
            if (finderConvSearchFeedFragment.f121329v) {
                com.tencent.mm.plugin.finder.ui.conv.k kVar = finderConvSearchFeedFragment.f121333z;
                if (kVar == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                FrameLayout frameLayout = kVar.f121354j;
                if (frameLayout == null) {
                    kotlin.jvm.internal.o.o("loadingLayout");
                    throw null;
                }
                frameLayout.setVisibility(8);
                View view = kVar.f121357m;
                if (view == null) {
                    kotlin.jvm.internal.o.o("retryView");
                    throw null;
                }
                view.setOnClickListener(null);
            }
        }
        q00.e eVar2 = this.f188592g;
        if (eVar2 != null) {
            ((FinderConvSearchFeedFragment) eVar2).d0(this.f188593h, dataList);
        }
    }

    @Override // com.tencent.mm.ui.chatting.view.a
    public void f2(com.tencent.mm.ui.chatting.presenter.t tVar) {
        this.f188590e = (ox4.a) tVar;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ahl;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(android.R.transition.fade);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        transitionInflateTransition.excludeTarget(decorView.findViewById(R.id.ei), true);
        transitionInflateTransition.excludeTarget(android.R.id.statusBarBackground, true);
        getWindow().setEnterTransition(transitionInflateTransition);
        Intent intent = getIntent();
        kotlin.jvm.internal.o.f(intent, "getIntent(...)");
        String stringExtra = intent.getStringExtra("kintent_talker");
        String string = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f188591f = stringExtra;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.ui.chatting.presenter.k0 k0Var = new com.tencent.mm.ui.chatting.presenter.k0(context, this.f188591f);
        k0Var.f189946h = this;
        this.f188590e = k0Var;
        AppCompatActivity context2 = getContext();
        Object obj = u3.j.f369215a;
        setActionbarColor(u3.f.a(context2, R.color.a07));
        hideActionbarLine();
        getIntent().getBooleanExtra("detail_user_dismiss", false);
        K6().c(false);
        iw0.r rVarK6 = K6();
        ox4.a aVar = this.f188590e;
        com.tencent.mm.ui.chatting.presenter.g0 g0Var = aVar != null ? new com.tencent.mm.ui.chatting.presenter.g0((com.tencent.mm.ui.chatting.presenter.k0) aVar) : null;
        rVarK6.f273177u = g0Var;
        rVarK6.f197216i = g0Var;
        K6().f273174r = false;
        q00.f fVar = (q00.f) bv4.n0.c(q00.f.class);
        String conversation = this.f188591f;
        ((com.tencent.mm.plugin.finder.service.z2) fVar).getClass();
        kotlin.jvm.internal.o.g(conversation, "conversation");
        FinderConvSearchFeedFragment finderConvSearchFeedFragment = new FinderConvSearchFeedFragment(conversation);
        this.f188592g = finderConvSearchFeedFragment;
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.k(R.id.eh8, finderConvSearchFeedFragment, null);
        i2VarBeginTransaction.f();
        ox4.a aVar2 = this.f188590e;
        if (aVar2 != null) {
            string = ((com.tencent.mm.ui.chatting.presenter.k0) aVar2).f189942d.getString(R.string.ho);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        setMMTitle(string);
        k0Var.a(true);
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        String string;
        kotlin.jvm.internal.o.g(menu, "menu");
        K6().j(this, menu);
        iw0.r rVarK6 = K6();
        ox4.a aVar = this.f188590e;
        if (aVar != null) {
            string = ((com.tencent.mm.ui.chatting.presenter.k0) aVar).f189942d.getString(R.string.ho);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        } else {
            string = "";
        }
        if (rVarK6.f197215h != null && !com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            rVarK6.f197215h.setSelectedTag(string);
        }
        getContentView().postDelayed(new y(this), 200L);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ox4.a aVar = this.f188590e;
        if (aVar != null) {
            com.tencent.mm.ui.chatting.presenter.k0 k0Var = (com.tencent.mm.ui.chatting.presenter.k0) aVar;
            ox4.b bVar = k0Var.f189946h;
            if (bVar != null) {
                ((FinderFeedHistoryListUI) bVar).f188590e = null;
            }
            k0Var.f189946h = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getAction() != 4) {
            return super.onKeyDown(i16, event);
        }
        finish();
        overridePendingTransition(0, 0);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onKeyboardStateChanged() {
        super.onKeyboardStateChanged();
        if (keyboardState() == 2) {
            K6().a();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        kotlin.jvm.internal.o.g(menu, "menu");
        K6().m(this, menu);
        return true;
    }
}

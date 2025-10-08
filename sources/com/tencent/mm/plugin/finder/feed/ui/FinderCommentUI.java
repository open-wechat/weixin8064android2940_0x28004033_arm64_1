package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderTouchLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.Metadata;
import org.json.JSONException;

@tw4.a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderCommentUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderCommentUI extends MMFinderUI {
    public static final /* synthetic */ int D = 0;
    public long A;
    public int B;
    public boolean C;

    /* renamed from: q, reason: collision with root package name */
    public final String f103380q = "Finder.FinderCommentUI";

    /* renamed from: r, reason: collision with root package name */
    public final long f103381r = 300;

    /* renamed from: s, reason: collision with root package name */
    public final int f103382s = 50;

    /* renamed from: t, reason: collision with root package name */
    public final int f103383t = 300;

    /* renamed from: u, reason: collision with root package name */
    public final float f103384u = 0.3f;

    /* renamed from: v, reason: collision with root package name */
    public FinderTouchLayout f103385v;

    /* renamed from: w, reason: collision with root package name */
    public FinderCommentDrawer f103386w;

    /* renamed from: x, reason: collision with root package name */
    public oh5.l f103387x;

    /* renamed from: y, reason: collision with root package name */
    public tn2.n f103388y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f103389z;

    public final FinderTouchLayout T6() {
        FinderTouchLayout finderTouchLayout = this.f103385v;
        if (finderTouchLayout != null) {
            return finderTouchLayout;
        }
        kotlin.jvm.internal.o.o("containerView");
        throw null;
    }

    public final FinderCommentDrawer U6() {
        FinderCommentDrawer finderCommentDrawer = this.f103386w;
        if (finderCommentDrawer != null) {
            return finderCommentDrawer;
        }
        kotlin.jvm.internal.o.o("drawer");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        hideVKB();
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.afe;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(R.style.f49916lx);
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            androidx.appcompat.app.b supportActionBar = getSupportActionBar();
            kotlin.jvm.internal.o.d(supportActionBar);
            supportActionBar.w(new ColorDrawable(0));
            androidx.appcompat.app.b supportActionBar2 = getSupportActionBar();
            kotlin.jvm.internal.o.d(supportActionBar2);
            supportActionBar2.o();
        }
        com.tencent.mm.plugin.finder.view.q4 q4Var = com.tencent.mm.plugin.finder.view.s4.f124977i;
        Intent intent = getIntent();
        kotlin.jvm.internal.o.g(intent, "intent");
        oh5.l lVar = (oh5.l) com.tencent.mm.plugin.finder.view.s4.f124978j.remove(Long.valueOf(intent.getLongExtra("COMMENT_REQUEST_KEY", 0L)));
        if (lVar == null) {
            finish();
            return;
        }
        this.f103387x = lVar;
        Intent intent2 = getIntent();
        kotlin.jvm.internal.o.g(intent2, "intent");
        this.f103389z = intent2.getBooleanExtra("FROM_MSG", false);
        Intent intent3 = getIntent();
        kotlin.jvm.internal.o.g(intent3, "intent");
        this.A = intent3.getLongExtra("MENTION_ID", 0L);
        Intent intent4 = getIntent();
        kotlin.jvm.internal.o.g(intent4, "intent");
        this.B = intent4.getIntExtra("MENTION_CREATE_TIME", 0);
        oh5.l lVar2 = this.f103387x;
        if (lVar2 == null) {
            kotlin.jvm.internal.o.o("requestData");
            throw null;
        }
        com.tencent.mm.plugin.finder.view.n4 n4Var = (com.tencent.mm.plugin.finder.view.n4) lVar2.f319907d;
        if (lVar2 == null) {
            kotlin.jvm.internal.o.o("requestData");
            throw null;
        }
        com.tencent.mm.plugin.finder.view.o4 o4Var = (com.tencent.mm.plugin.finder.view.o4) lVar2.f319908e;
        View viewFindViewById = findViewById(R.id.c87);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f103385v = (FinderTouchLayout) viewFindViewById;
        this.f103388y = new x1(this.f103389z, o4Var.f124714a, this.A, this.B, this, new com.tencent.mm.plugin.finder.feed.b7(this));
        d05.z zVar = d05.z.f207384a;
        ((jz) zVar.a(this).a(jz.class)).f126830m = ((jz) zVar.a(this).a(jz.class)).f126828i;
        com.tencent.mm.plugin.finder.view.v4 v4Var = FinderCommentDrawer.V;
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        tn2.n nVar = this.f103388y;
        if (nVar == null) {
            kotlin.jvm.internal.o.o("builder");
            throw null;
        }
        this.f103386w = com.tencent.mm.plugin.finder.view.v4.a(v4Var, this, decorView, nVar, n4Var.f124661b, true, 0, 32, null);
        U6().setInterceptClose(y1.f104907d);
        U6().setOnCloseDrawerCallback(new a2(this));
        T6().post(new b2(this, o4Var));
        T6().setTouchListener(new c2(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        U6().b();
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}

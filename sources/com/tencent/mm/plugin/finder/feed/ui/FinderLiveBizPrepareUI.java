package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveBizPrepareUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderLiveBizPrepareUI extends MMLiveFinderUI {

    /* renamed from: s, reason: collision with root package name */
    public String f103546s = "";

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.plugin.webview.ui.tools.widget.y1 f103547t;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aoo;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        String string2 = extras != null ? extras.getString("finder_biz_live_article_url") : null;
        String str = "";
        if (string2 == null) {
            string2 = "";
        }
        this.f103546s = string2;
        View viewFindViewById = findViewById(R.id.f40005a54);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f103547t = ((xb0.a) ((yb0.n2) bv4.n0.c(yb0.n2.class))).aa(this, this.f103546s, null, new com.tencent.mm.plugin.webview.ui.tools.widget.e0(0.0f, null, false, 0, null, true, null, null, null, false, 987, null));
        if (getContext().getResources().getConfiguration().orientation == 2 && isFragmentMode()) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.height = (com.tencent.mm.ui.ok.d(this).y - com.tencent.mm.ui.nk.h(getContext())) - getContext().getResources().getDimensionPixelOffset(R.dimen.f36466bo);
            viewGroup.setLayoutParams(layoutParams);
            View viewFindViewById2 = findViewById(R.id.ngc);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            viewFindViewById2.getLayoutParams().height = -2;
        }
        com.tencent.mm.plugin.webview.ui.tools.widget.y1 y1Var = this.f103547t;
        if (y1Var != null) {
            com.tencent.mm.plugin.webview.ui.tools.widget.y1.t6(y1Var, null, 1, null);
            WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = ((com.tencent.mm.plugin.webview.ui.tools.widget.n4) y1Var).f177285i;
            Object parent = webViewKeyboardLinearLayout != null ? webViewKeyboardLinearLayout.getParent() : null;
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            viewGroup.addView(webViewKeyboardLinearLayout, new ViewGroup.LayoutParams(-1, -1));
        }
        View viewFindViewById3 = findViewById(R.id.ngc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        viewFindViewById3.setOnClickListener(new k8(this));
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null && (string = extras2.getString("finder_biz_live_article_title")) != null) {
            str = string;
        }
        setMMTitle(str);
        setBackBtn(new l8(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.plugin.webview.ui.tools.widget.y1 y1Var = this.f103547t;
        if (y1Var != null) {
            ((com.tencent.mm.plugin.webview.ui.tools.widget.n4) y1Var).r();
        }
    }
}

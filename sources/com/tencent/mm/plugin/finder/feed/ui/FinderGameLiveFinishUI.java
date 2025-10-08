package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderGameLiveFinishUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderGameLiveFinishUI extends MMLiveFinderUI {

    /* renamed from: s, reason: collision with root package name */
    public boolean f103469s = true;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ajr;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.o1.a(com.tencent.mm.plugin.finder.live.viewmodel.b.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(67108864);
        getWindow().clearFlags(67108864);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().setFormat(-3);
        getWindow().setSoftInputMode(51);
        com.tencent.mm.plugin.finder.assist.b3.f96532a.a(findViewById(R.id.gl9));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f103469s) {
            boolean booleanExtra = getIntent().getBooleanExtra("SUCC", false);
            String stringExtra = getIntent().getStringExtra("TITLE");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String stringExtra2 = getIntent().getStringExtra("DESC");
            String str = stringExtra2 != null ? stringExtra2 : "";
            boolean booleanExtra2 = getIntent().getBooleanExtra("IS_MINI_GAME", false);
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.b.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            com.tencent.mm.plugin.finder.live.viewmodel.b bVar = (com.tencent.mm.plugin.finder.live.viewmodel.b) c1VarA;
            bVar.D3(booleanExtra, stringExtra, str);
            bVar.E3();
            if (!booleanExtra) {
                View viewFindViewById = bVar.B3().findViewById(R.id.g6a);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
                AppCompatActivity context = getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ((TextView) viewFindViewById).setText(b3Var.h(context, R.string.l4w, booleanExtra2));
            }
            getContentView().postDelayed(x4.f104876d, 500L);
            this.f103469s = false;
        }
    }
}

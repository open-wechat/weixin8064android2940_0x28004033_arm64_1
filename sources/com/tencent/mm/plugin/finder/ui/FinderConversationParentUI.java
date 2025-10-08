package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderConversationParentUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class FinderConversationParentUI extends MMFinderUI {

    /* renamed from: q, reason: collision with root package name */
    public FinderBaseConversationFragment f120839q;

    public Fragment T6() {
        if (this.f120839q == null) {
            this.f120839q = new FinderBaseConversationFragment();
        }
        FinderBaseConversationFragment finderBaseConversationFragment = this.f120839q;
        kotlin.jvm.internal.o.d(finderBaseConversationFragment);
        return finderBaseConversationFragment;
    }

    public String U6() {
        return "";
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.afq;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        ((lw.j0) bv4.n0.c(lw.j0.class)).getClass();
        return ph5.o1.a(wm.u.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Fragment fragmentT6 = T6();
        if (fragmentT6 != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("KEY_TALKER_TYPE", getIntent().getIntExtra("KEY_TALKER_TYPE", -1));
            bundle2.putInt("KEY_TALKER_SCENE", getIntent().getIntExtra("KEY_TALKER_SCENE", -1));
            fragmentT6.setArguments(bundle2);
            androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
            i2VarBeginTransaction.k(R.id.gd9, fragmentT6, null);
            i2VarBeginTransaction.f();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        setMMTitle(U6());
    }
}

package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.modelbiz.ui.BizProfileCardFragment;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderAndBizProfileUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderAndBizProfileUI extends MMFinderUI {
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 370;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e26;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.p1.c(jz.class, vi2.p4.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.n7.class)));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        boolean zB = com.tencent.mm.plugin.finder.assist.w7.f97164a.b(getContext());
        boolean zDa = ((sv.h) ((xj.i) bv4.n0.c(xj.i.class))).da();
        if (zB && zDa) {
            setMMTitle(getContext().getString(R.string.ndw));
        } else if (zDa) {
            setMMTitle(getContext().getString(R.string.f46714aj1));
        } else if (zB) {
            setMMTitle(getContext().getString(R.string.clc));
        }
        setBackBtn(new w0(this), 0);
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.k(R.id.t47, new FinderProfileCardFragment(), null);
        ((sv.h) ((xj.i) bv4.n0.c(xj.i.class))).getClass();
        com.tencent.wechat.mm.biz.b bVar = bu0.v0.f17960d;
        BizProfileCardFragment bizProfileCardFragment = bVar != null ? new BizProfileCardFragment(bVar) : null;
        if (bizProfileCardFragment != null) {
            i2VarBeginTransaction.k(R.id.sgd, bizProfileCardFragment, null);
        }
        i2VarBeginTransaction.e();
    }
}

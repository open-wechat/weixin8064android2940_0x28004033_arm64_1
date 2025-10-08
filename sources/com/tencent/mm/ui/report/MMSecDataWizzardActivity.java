package com.tencent.mm.ui.report;

import com.tencent.mm.plugin.mvvmbase.BaseMvvmWizardActivity;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/report/MMSecDataWizzardActivity;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmWizardActivity;", "<init>", "()V", "ui-sec-data_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class MMSecDataWizzardActivity extends BaseMvvmWizardActivity {
    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(vo3.a.class);
    }
}

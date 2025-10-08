package com.tencent.mm.plugin.secdata.ui;

import com.tencent.mm.plugin.mvvmbase.BaseMvvmPresenterActivity;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y80.g;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/secdata/ui/WxPresenterSecDataActivity;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmPresenterActivity;", "<init>", "()V", "secdata-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public abstract class WxPresenterSecDataActivity extends BaseMvvmPresenterActivity {
    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmPresenterActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(g.class);
    }
}

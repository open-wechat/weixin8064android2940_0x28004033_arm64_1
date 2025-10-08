package com.tencent.mm.plugin.secdata.ui;

import bv4.n0;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vo3.a;
import z80.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "secdata-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public abstract class MMSecDataActivity extends BaseMvvmActivity {
    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        ((e) n0.c(e.class)).getClass();
        set.add(a.class);
    }
}

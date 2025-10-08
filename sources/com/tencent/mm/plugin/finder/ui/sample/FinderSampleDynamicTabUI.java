package com.tencent.mm.plugin.finder.ui.sample;

import android.os.Bundle;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import d05.z;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.o1;
import vl2.c;
import vl2.d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/sample/FinderSampleDynamicTabUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "vl2/a", "vl2/b", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderSampleDynamicTabUI extends MMFinderUI {
    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return o1.a(vl2.a.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c1 c1VarA = z.f207384a.a(this).a(vl2.a.class);
        o.f(c1VarA, "get(...)");
        FinderTabUIC.h4((FinderTabUIC) c1VarA, 1, false, 2, null);
        getContentView().postDelayed(new a(this), 4000L);
        getContentView().postDelayed(new b(this), 10000L);
        getContentView().postDelayed(new c(this), 15000L);
        getContentView().postDelayed(new d(this), 20000L);
    }
}

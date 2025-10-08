package com.tencent.mm.feature.openmsg.ui;

import android.os.Bundle;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.feature.openmsg.uic.n0;
import com.tencent.mm.feature.openmsg.uic.q0;
import com.tencent.mm.feature.openmsg.uic.v;
import com.tencent.mm.feature.openmsg.uic.z;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import w60.g;
import w60.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/feature/openmsg/ui/OpenMsgUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "feature-openmsg_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class OpenMsgUI extends BaseMvvmActivity {

    /* renamed from: e, reason: collision with root package name */
    public NestedScrollView f63376e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dre;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean isContentAtTop() {
        NestedScrollView nestedScrollView = this.f63376e;
        return nestedScrollView != null && nestedScrollView.getScrollY() == 0;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f63376e = (NestedScrollView) findViewById(R.id.tkr);
        setMMTitle(getString(R.string.f48484o22));
        findViewById(R.id.tkq).setOnClickListener(new g(this));
        setActionbarColor(getColor(R.color.f35331b));
        setBackBtn(new h(this), R.raw.actionbar_icon_close_black);
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(q0.class);
        set.add(v.class);
        set.add(z.class);
        set.add(n0.class);
    }
}

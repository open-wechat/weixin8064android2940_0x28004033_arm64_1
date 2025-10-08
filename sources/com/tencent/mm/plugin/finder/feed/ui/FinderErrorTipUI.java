package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderErrorTipUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class FinderErrorTipUI extends MMSecDataActivity {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f103390e = oh5.h.a(new g2(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f103391f = oh5.h.a(new e2(this));

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.agk;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getColor(R.color.f35990rk));
        setNavigationbarColor(getColor(R.color.f35990rk));
        getWindow().getDecorView().setSystemUiVisibility(1280);
        s35.n.e(getWindow());
        setMMTitle("");
        hideActionbarLine();
        setBackBtn(new f2(this));
        oh5.g gVar = this.f103391f;
        String str = (String) ((oh5.n) gVar).getValue();
        boolean z16 = str == null || wk5.n0.K(str);
        oh5.g gVar2 = this.f103390e;
        if (z16) {
            ((TextView) ((oh5.n) gVar2).getValue()).setText(R.string.cv_);
        } else {
            ((TextView) ((oh5.n) gVar2).getValue()).setText((String) ((oh5.n) gVar).getValue());
        }
    }
}

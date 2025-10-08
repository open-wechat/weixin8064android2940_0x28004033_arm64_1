package com.tencent.mm.ui.anim;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.b;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import fw4.e0;
import fw4.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mw4.j;
import mw4.k;
import oh5.g;
import oh5.h;
import qo4.l1;
import s35.n;
import tw4.a;

@a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/anim/RepairerSharedElementPreviewActivity;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerSharedElementPreviewActivity extends MMSecDataActivity {

    /* renamed from: e, reason: collision with root package name */
    public final g f185574e = h.a(new e0(this));

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a2t;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finishAfterTransition();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ((j) component(j.class)).f307414d.a(null);
        l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        n.e(getWindow());
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        g gVar = this.f185574e;
        ((ImageView) ((oh5.n) gVar).getValue()).setImageResource(R.drawable.f37998mt);
        ImageView imageView = (ImageView) ((oh5.n) gVar).getValue();
        o.f(imageView, "<get-ivAvatar>(...)");
        k.a(imageView, "soontest", null);
        ((ImageView) ((oh5.n) gVar).getValue()).post(new f0(this));
    }
}

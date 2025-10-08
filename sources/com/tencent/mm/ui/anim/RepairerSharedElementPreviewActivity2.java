package com.tencent.mm.ui.anim;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.b;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import fw4.d;
import fw4.g0;
import fw4.h0;
import fw4.i0;
import fw4.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mw4.j;
import oh5.g;
import oh5.h;
import oh5.n;
import qo4.l1;
import tw4.a;

@a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/anim/RepairerSharedElementPreviewActivity2;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerSharedElementPreviewActivity2 extends MMSecDataActivity {

    /* renamed from: e, reason: collision with root package name */
    public final g f185575e = h.a(new h0(this));

    public RepairerSharedElementPreviewActivity2() {
        h.a(new j0(this));
    }

    public final RecyclerView L6() {
        Object value = ((n) this.f185575e).getValue();
        o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44042c8;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finishAfterTransition();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        ((j) component(j.class)).f307414d.a(null);
        l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        s35.n.e(getWindow());
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        List list = RepairerSharedElementDemo2.f185559n;
        if (list == null) {
            return;
        }
        L6().setLayoutManager(new GridLayoutManager(this, list.size() > 1 ? list.size() <= 4 ? 2 : 3 : 1));
        L6().setAdapter(new d(list, Integer.MAX_VALUE, null, 4, null));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36490c9);
        if (L6().getItemDecorationCount() > 0) {
            L6().S0(0);
        }
        L6().N(new i0(dimensionPixelSize));
        L6().post(new g0(this));
    }
}

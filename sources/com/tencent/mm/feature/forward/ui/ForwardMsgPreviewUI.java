package com.tencent.mm.feature.forward.ui;

import android.os.Bundle;
import androidx.appcompat.app.b;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import m10.c;
import m10.e;
import n10.a;
import n10.m0;
import oh5.g;
import oh5.h;
import oh5.n;
import p55.d;
import p55.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/feature/forward/ui/ForwardMsgPreviewUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "feature-forward_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes3.dex */
public final class ForwardMsgPreviewUI extends BaseMvvmActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f63183f = 0;

    /* renamed from: e, reason: collision with root package name */
    public final g f63184e = h.a(new e(this));

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.drf;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        j bounceView = getBounceView();
        if (bounceView != null) {
            bounceView.setBounceEnabled(false);
        }
        g gVar = this.f63184e;
        hl.b bVar = (hl.b) ((n) gVar).getValue();
        if (bVar.f262493p == null) {
            bVar.f262493p = (WeButton) bVar.f262478a.findViewById(R.id.f40186b02);
        }
        bVar.f262493p.setOnClickListener(new c(this));
        ((hl.b) ((n) gVar).getValue()).a().setOnClickListener(new m10.d(this));
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(m0.class);
        set.add(a.class);
        set.add(l10.c.class);
    }
}

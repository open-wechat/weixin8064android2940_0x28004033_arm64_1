package com.tencent.mm.view.activity;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMComposeActivity;
import com.tencent.mm.ui.n9;
import e50.i;
import java.util.Set;
import kotlin.Metadata;
import p55.d;
import ph5.z;
import qo4.l1;
import t65.f0;
import t65.g;
import t65.l;
import t65.t;
import tw4.a;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/view/activity/ImageQueryGalleryUI;", "Lcom/tencent/mm/ui/MMComposeActivity;", "<init>", "()V", "compose-image-query_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes4.dex */
public final class ImageQueryGalleryUI extends MMComposeActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44031bx;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{f0.class, l.class, t.class, g.class});
    }

    @Override // com.tencent.mm.ui.MMComposeActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        l1.f(this);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        getWindow().setFlags(201327616, 201327616);
        ((i) ((f50.l) n0.c(f50.l.class))).getClass();
        s63.d.f352260a = true;
        n9.d(this);
        getWindow().setFormat(-3);
        hideTitleView();
        setLightNavigationbarIcon();
    }
}

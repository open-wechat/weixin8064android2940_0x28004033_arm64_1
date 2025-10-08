package com.tencent.mm.mj_template.sns.backgroundwork.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import eo.h;
import java.util.Set;
import kotlin.Metadata;
import p55.d;
import ph5.z;
import tw4.a;
import us0.f0;
import us0.k;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes3.dex */
public final class MaasFakeVideoActivity extends MMActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44037ah2;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{k.class, MaasFakeVideoPlayUIC.class, f0.class});
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean booleanExtra = getIntent().getBooleanExtra("intent_video_is_preview", false);
        try {
            if (h.c(19)) {
                if (!booleanExtra) {
                    getWindow().setFlags(201327616, 201327616);
                }
            } else if (!booleanExtra) {
                getWindow().setFlags(1024, 1024);
            }
            getWindow().addFlags(128);
        } catch (Exception e16) {
            m2.n("MicroMsg.MaasFakeVideoActivity", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().clearFlags(2048);
    }
}

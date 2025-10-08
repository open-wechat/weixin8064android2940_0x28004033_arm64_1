package com.tencent.mm.ui.chatting.search.multi;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMComposeActivity;
import cz4.a1;
import cz4.f1;
import cz4.g2;
import cz4.h0;
import cz4.i1;
import cz4.j;
import cz4.k2;
import cz4.n0;
import cz4.p1;
import cz4.s0;
import cz4.u1;
import cz4.v2;
import java.util.Set;
import kotlin.Metadata;
import p55.d;
import ph5.z;
import rg0.a2;

@a2
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/chatting/search/multi/FTSChattingConvMultiTabUI;", "Lcom/tencent/mm/ui/MMComposeActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes7.dex */
public final class FTSChattingConvMultiTabUI extends MMComposeActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bcn;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{g2.class, v2.class, k2.class, h0.class, s0.class, f1.class, u1.class, n0.class, i1.class, cz4.z.class, j.class, a1.class, p1.class});
    }

    @Override // com.tencent.mm.ui.MMComposeActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.FTSChattingConvMultiTabUI", "onCreate", null);
        showMMLogo();
        setMMTitle("");
        setActionbarColor(getContext().getResources().getColor(R.color.a));
    }
}

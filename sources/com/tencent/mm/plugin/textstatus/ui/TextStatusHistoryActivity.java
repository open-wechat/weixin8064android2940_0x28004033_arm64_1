package com.tencent.mm.plugin.textstatus.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.vas.VASActivity;
import java.text.SimpleDateFormat;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusHistoryActivity;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TextStatusHistoryActivity extends VASActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c8h;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putString("KEY_TITLE", is4.a.r(getContext(), R.string.f49113oa3));
        SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
        Fragment fragmentInstantiate = Fragment.instantiate(getContext(), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_text_state_history_v2_and, v55.y.RepairerConfig_TextStatus_NewTextStatusHistory_Int, 1) == 1 ? TextStatusHistoryUI.class.getName() : StatusAlbumUI.class.getName(), new Bundle());
        kotlin.jvm.internal.o.e(fragmentInstantiate, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragment");
        MMFragment mMFragment = (MMFragment) fragmentInstantiate;
        mMFragment.setArguments(bundle2);
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.h(R.id.qcu, mMFragment, null, 1);
        i2VarBeginTransaction.d();
    }
}

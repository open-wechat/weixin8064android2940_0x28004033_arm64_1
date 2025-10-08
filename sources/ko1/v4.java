package ko1;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingNewUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingTabsUI;
import com.tencent.mm.ui.vas.VASCommonFragment;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes10.dex */
public final class v4 extends androidx.fragment.app.e2 {

    /* renamed from: d */
    public final VASCommonFragment[] f292501d;

    public v4(CleanChattingTabsUI cleanChattingTabsUI, FragmentManager fragmentManager) {
        super(fragmentManager, 1);
        VASCommonFragment[] vASCommonFragmentArr = {j45.o0.a(CleanChattingDetailUI.class, new Intent().putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2), false, false, false, null, 60, null), j45.o0.a(CleanChattingNewUI.class, new Intent().putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2), false, false, false, null, 60, null)};
        this.f292501d = vASCommonFragmentArr;
        for (VASCommonFragment vASCommonFragment : vASCommonFragmentArr) {
            vASCommonFragment.V(new u4(vASCommonFragment, cleanChattingTabsUI));
        }
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return 2;
    }

    @Override // androidx.fragment.app.e2
    public Fragment getItem(int i16) {
        return this.f292501d[i16];
    }
}

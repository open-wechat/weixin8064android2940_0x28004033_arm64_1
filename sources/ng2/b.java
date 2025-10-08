package ng2;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import java.util.Map;
import oh5.l;
import ph5.c1;

/* loaded from: classes9.dex */
public final class b implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveSquareTabFragment f311137a;

    public b(NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment) {
        this.f311137a = nearbyLiveSquareTabFragment;
    }

    @Override // tq1.a
    public final Map b(String str) {
        Intent intent;
        l[] lVarArr = new l[2];
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = this.f311137a;
        lVarArr[0] = new l("live_tab_id", Integer.valueOf(nearbyLiveSquareTabFragment.f114605s.getInteger(0)));
        FragmentActivity activity = nearbyLiveSquareTabFragment.getActivity();
        lVarArr[1] = new l("enter_from_type", (activity == null || (intent = activity.getIntent()) == null) ? null : Integer.valueOf(intent.getIntExtra("enter_from_type", -1)));
        return c1.j(lVarArr);
    }
}

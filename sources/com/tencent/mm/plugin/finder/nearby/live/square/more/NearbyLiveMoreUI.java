package com.tencent.mm.plugin.finder.nearby.live.square.more;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import d05.a0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import lg2.a;
import ph5.o1;
import pp2.ja;
import qh2.x;
import ux1.i;
import ux1.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/live/square/more/NearbyLiveMoreUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class NearbyLiveMoreUI extends MMLiveFinderUI {

    /* renamed from: t, reason: collision with root package name */
    public boolean f114599t;

    /* renamed from: s, reason: collision with root package name */
    public final NearbyLiveSquareMoreFragment f114598s = new NearbyLiveSquareMoreFragment();

    /* renamed from: u, reason: collision with root package name */
    public final boolean f114600u = true;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6 */
    public String getF103602s() {
        return "NearbyLiveMoreUI";
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        this.f114599t = true;
        x.f337126a.a();
        super.finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45353c73;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return o1.a(a0.a(i0.a(ja.class)));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.h6z);
        setBackBtn(new a(this));
        boolean z16 = this.f114600u;
        if (z16) {
            getController().q0(getContext().getResources().getColor(R.color.f35353u));
            setBackGroundColorResource(R.color.f35353u);
            setActionbarColor(getContext().getResources().getColor(R.color.f35353u));
            findViewById(R.id.m7r).setBackgroundColor(getResources().getColor(R.color.f35353u));
        }
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        NearbyLiveSquareMoreFragment nearbyLiveSquareMoreFragment = this.f114598s;
        nearbyLiveSquareMoreFragment.setArguments(extras);
        Bundle arguments = nearbyLiveSquareMoreFragment.getArguments();
        if (arguments != null) {
            arguments.putInt("key_use_dark_style", z16 ? 1 : 0);
        }
        i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.h(R.id.g7m, nearbyLiveSquareMoreFragment, null, 1);
        i2VarBeginTransaction.n(nearbyLiveSquareMoreFragment);
        i2VarBeginTransaction.e();
        this.f114599t = false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f114598s.setArguments(intent != null ? intent.getExtras() : null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f114599t) {
            i iVar = o.f376758a;
            o.f376759b = false;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        i iVar = o.f376758a;
        o.f376759b = true;
        super.onResume();
    }
}

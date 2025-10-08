package com.tencent.mm.plugin.appbrand.ui.recommend;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.CommonVideoView;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tw4.a;

@a(19)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/recommend/AppBrandRecommendVideoUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class AppBrandRecommendVideoUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public CommonVideoView f84950e;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        CommonVideoView commonVideoView = this.f84950e;
        if (commonVideoView == null) {
            o.o("videoView");
            throw null;
        }
        if (commonVideoView.isPlaying()) {
            CommonVideoView commonVideoView2 = this.f84950e;
            if (commonVideoView2 == null) {
                o.o("videoView");
                throw null;
            }
            commonVideoView2.pause();
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44181gs;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hideTitleView();
        getWindow().setFlags(1024, 1024);
        View viewFindViewById = findViewById(R.id.f39944zt);
        o.f(viewFindViewById, "findViewById(...)");
        this.f84950e = (CommonVideoView) viewFindViewById;
        String stringExtra = getIntent().getStringExtra("1");
        o.d(stringExtra);
        CommonVideoView commonVideoView = this.f84950e;
        if (commonVideoView == null) {
            o.o("videoView");
            throw null;
        }
        commonVideoView.i(true, stringExtra, 1000);
        CommonVideoView commonVideoView2 = this.f84950e;
        if (commonVideoView2 != null) {
            commonVideoView2.start();
        } else {
            o.o("videoView");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }
}

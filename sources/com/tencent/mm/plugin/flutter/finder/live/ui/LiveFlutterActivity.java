package com.tencent.mm.plugin.flutter.finder.live.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import kotlin.Metadata;
import oh5.g;
import oh5.h;
import oh5.n;
import uq2.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/flutter/finder/live/ui/LiveFlutterActivity;", "Lcom/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity;", "<init>", "()V", "plugin-flutter-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LiveFlutterActivity extends MMFlutterViewActivity {

    /* renamed from: v, reason: collision with root package name */
    public final g f129097v = h.a(new a(this));

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity
    public FrameLayout L6() {
        return (FrameLayout) ((n) this.f129097v).getValue();
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, bd0.r0
    public ViewGroup O2() {
        return L6();
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.f34702dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.MMActivity
    public View provideCustomActivityContentView() {
        return L6();
    }
}

package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class e5 implements com.tencent.mm.ui.widget.dialog.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f68436a;

    public e5(LaunchAAUI launchAAUI, View view) {
        this.f68436a = view;
    }

    @Override // com.tencent.mm.ui.widget.dialog.z0
    public void onShow() {
        this.f68436a.findViewById(R.id.htn).sendAccessibilityEvent(128);
    }
}

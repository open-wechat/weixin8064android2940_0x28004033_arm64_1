package com.tencent.mm.live.core.core.trtc.widget;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class BaseTabSettingFragmentDialog extends BaseSettingFragmentDialog {

    /* renamed from: d, reason: collision with root package name */
    public List f64568d;

    public abstract List O();

    public abstract List P();

    @Override // com.tencent.mm.live.core.core.trtc.widget.BaseSettingFragmentDialog
    public int getLayoutId() {
        return 0;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f64568d = O();
        P();
        if (this.f64568d == null) {
            this.f64568d = new ArrayList();
        }
        throw null;
    }
}

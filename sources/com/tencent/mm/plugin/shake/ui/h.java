package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes9.dex */
public class h implements d4 {

    /* renamed from: d */
    public final /* synthetic */ i f152522d;

    public h(i iVar) {
        this.f152522d = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        View view = this.f152522d.f152527a;
        if (view != null) {
            view.setKeepScreenOn(false);
        }
        return false;
    }
}

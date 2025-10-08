package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes.dex */
public final class a implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseRemarkUI f144652a;

    public a(BaseRemarkUI baseRemarkUI) {
        this.f144652a = baseRemarkUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        BaseRemarkUI baseRemarkUI = this.f144652a;
        if (z16) {
            BaseRemarkUI.L6(baseRemarkUI);
            return;
        }
        m2.j("MicroMsg.BaseRemarkUI", "onCancelClick(): changed but do not save", null);
        baseRemarkUI.g5();
        baseRemarkUI.finish();
    }
}

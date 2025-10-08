package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.autogen.events.RcptRecentAddrEvent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class tj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RcptRecentAddrEvent f152040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsPersonalInfoPreviewUI f152041e;

    public tj(RcptRecentAddrEvent rcptRecentAddrEvent, SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI) {
        this.f152040d = rcptRecentAddrEvent;
        this.f152041e = settingsPersonalInfoPreviewUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dl.np npVar = this.f152040d.f51992h;
        if (npVar.f213687a == 0) {
            List list = npVar.f213698l;
            SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI = this.f152041e;
            settingsPersonalInfoPreviewUI.f151192f = list;
            if (list == null) {
                settingsPersonalInfoPreviewUI.f151192f = new ArrayList();
            }
        }
    }
}

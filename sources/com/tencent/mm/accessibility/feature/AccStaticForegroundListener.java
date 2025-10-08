package com.tencent.mm.accessibility.feature;

import bv4.n0;
import com.tencent.mm.accessibility.core.AccTouchTimeReporter;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.app.q2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/accessibility/feature/AccStaticForegroundListener;", "Lcom/tencent/mm/app/q2;", "", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Loh5/f0;", "onAppForeground", "onAppBackground", "<init>", "()V", "Companion", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class AccStaticForegroundListener extends q2 {
    private static final String TAG = "MicroMsg.AccStaticForegroundListener";

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        AccTouchTimeReporter.INSTANCE.onAppForeground(AccUtil.INSTANCE.isTouchExplorationEnable());
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        ((IAccExptService) n0.c(IAccExptService.class)).initAccConfig();
        AccTouchTimeReporter.INSTANCE.onAppForeground(AccUtil.INSTANCE.isTouchExplorationEnable());
    }
}

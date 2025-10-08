package com.tencent.mm.minigame;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/minigame/c;", "Lcom/tencent/mm/ipcinvoker/g;", "Lcom/tencent/mm/minigame/AppBrandProcessWVARunningNotifyTask$Args;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class c extends com.tencent.mm.ipcinvoker.g<AppBrandProcessWVARunningNotifyTask$Args, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        AppBrandProcessWVARunningNotifyTask$Args data = (AppBrandProcessWVARunningNotifyTask$Args) obj;
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("AppBrandProcessWVARunningNotifyTask", "execute notify wva running, in main process", null);
        Iterator it = ((ArrayList) com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().h(new b(data.f64978d))).iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.appbrand.task.j jVar = (com.tencent.mm.plugin.appbrand.task.j) it.next();
            jVar.f83869n = true;
            m2.j("AppBrandProcessWVARunningNotifyTask", "execute notify wva running, set " + jVar.i() + " -> isRunningWVA = true", null);
        }
    }
}

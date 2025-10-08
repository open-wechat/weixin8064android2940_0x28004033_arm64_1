package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.os.Bundle;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroid/os/Bundle;", "kotlin.jvm.PlatformType", "bundle", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Landroid/os/Bundle;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class c1<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f88838d = new c1();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("openScene", 10000);
        String string = bundle.getString(DownloadInfo.NETTYPE, Platform.UNKNOWN);
        kotlin.jvm.internal.o.d(string);
        uk1.l lVar = uk1.l.f373586a;
        synchronized (uk1.l.class) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Preload.TmplInfoManager", "checkTmpl logic start", null);
            if (w4.o(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Preload.TmplInfoManager", "[checkTmpl] not check, because network is 2g", null);
                return;
            }
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (g0.a().getInt("preload_type", 1) == 3) {
                s1.a("MicroMsg.Preload.TmplInfoManager", "use local file, ignore");
                return;
            }
            if (i16 == -1) {
                uk1.l.f373591f.clear();
            }
            LinkedList linkedListH = uk1.l.h(false);
            if (!linkedListH.isEmpty()) {
                uk1.l.a(linkedListH, i16, string);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Preload.TmplInfoManager", "checkTmpl getLocalTypeInfoList empty. expired time:" + v1.g().getLong("_check_time_colddown", uk1.l.f373590e), null);
            }
        }
    }
}

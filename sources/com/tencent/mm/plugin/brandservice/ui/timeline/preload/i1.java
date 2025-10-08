package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.u8;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/ipcinvoker/type/IPCString;", "kotlin.jvm.PlatformType", "url", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/ipcinvoker/type/IPCString;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes4.dex */
final class i1<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final i1 f88949d = new i1();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        String str = ((IPCString) obj).f64406d;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Preload.BizAppMsgReportMgr", "url is null, err", null);
            return;
        }
        u8 u8Var = new u8();
        u8Var.f411390d = str;
        tj4.a.a(50);
        tj4.a.a(56);
        LinkedList linkedList = new LinkedList();
        linkedList.add(u8Var);
        com.tencent.mm.modelbase.c3.d(tk1.e.a(linkedList, 0).a(), new tk1.c(0, u8Var), false);
    }
}

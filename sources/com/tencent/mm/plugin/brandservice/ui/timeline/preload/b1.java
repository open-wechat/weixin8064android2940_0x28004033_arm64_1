package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.u8;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0004\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "kotlin.jvm.PlatformType", "<anonymous parameter 0>", "Lcom/tencent/mm/ipcinvoker/r;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/ipcinvoker/type/IPCVoid;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes4.dex */
final class b1<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final b1 f88827d = new b1();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Cursor cursorL = rj1.z0.aa().f365171d.l("BizAppMsgReportContext", null, null, null, null, null, "reportTime DESC limit 50");
        LinkedList<tk1.a> linkedList = new LinkedList();
        while (cursorL.moveToNext()) {
            tk1.a aVar = new tk1.a();
            aVar.convertFrom(cursorL);
            linkedList.add(aVar);
        }
        cursorL.close();
        LinkedList linkedList2 = new LinkedList();
        if (linkedList.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Preload.BizAppMsgReportMgr", "[processReportList] list size:%d", Integer.valueOf(linkedList.size()));
            for (tk1.a aVar2 : linkedList) {
                if (x8.K0(aVar2.field_url)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Preload.BizAppMsgReportMgr", "[processReportList] url is null, err", null);
                } else if (System.currentTimeMillis() - aVar2.field_reportTime >= t.f89060a) {
                    tj4.a.b(908, 60, 1, true);
                } else {
                    u8 u8Var = new u8();
                    u8Var.f411390d = aVar2.field_url;
                    u8Var.f411391e = aVar2.field_reportTime;
                    linkedList2.add(u8Var);
                }
            }
        }
        if (linkedList2.size() <= 0) {
            rj1.z0.aa().G0(linkedList);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Preload.BizAppMsgReportMgr", "list is null, return", null);
        } else {
            tj4.a.a(53);
            com.tencent.mm.modelbase.c3.d(tk1.e.a(linkedList2, 1).a(), new tk1.d(linkedList2, linkedList), false);
        }
    }
}

package com.tencent.mm.roomsdk.model.factory;

import com.tencent.mm.autogen.events.OplogServiceResultEvent;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.xn;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ OplogServiceResultEvent f181776d;

    /* renamed from: e */
    public final /* synthetic */ RoomOpLogCallbackFactory$1 f181777e;

    public d(RoomOpLogCallbackFactory$1 roomOpLogCallbackFactory$1, OplogServiceResultEvent oplogServiceResultEvent) {
        this.f181777e = roomOpLogCallbackFactory$1;
        this.f181776d = oplogServiceResultEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        RoomOpLogCallbackFactory$1 roomOpLogCallbackFactory$1 = this.f181777e;
        f fVar = roomOpLogCallbackFactory$1.f181767d;
        if (fVar.f181780g) {
            return;
        }
        fVar.f181780g = true;
        xn xnVar = this.f181776d.f51950g;
        String str = xnVar.f214589b;
        String str2 = xnVar.f214590c;
        int i16 = xnVar.f214588a;
        ns4.b bVar = fVar.f181771d;
        if (bVar != null) {
            if (bVar instanceof ns4.f) {
                ns4.f fVar2 = (ns4.f) bVar;
                fVar2.f314070b = str;
                fVar2.f314069a = i16;
                fVar2.f314071c = str2;
                bVar.a(0, i16, "", bVar);
            } else {
                bVar.a(0, i16, "", bVar);
            }
        }
        r3 r3Var = roomOpLogCallbackFactory$1.f181767d.f181772e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}

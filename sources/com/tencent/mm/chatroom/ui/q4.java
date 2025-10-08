package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class q4 extends ns4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f61472e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ModRemarkRoomNameUI f61473f;

    public q4(ModRemarkRoomNameUI modRemarkRoomNameUI, String str, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f61473f = modRemarkRoomNameUI;
        this.f61471d = str;
        this.f61472e = aVar;
    }

    @Override // ns4.b
    public void a(int i16, int i17, String str, ns4.b bVar) {
        ns4.f fVar = (ns4.f) bVar;
        int i18 = this.f314069a;
        ModRemarkRoomNameUI modRemarkRoomNameUI = this.f61473f;
        if (i18 != 0) {
            this.f61472e.a();
            if (com.tencent.mm.sdk.platformtools.x8.K0(fVar.f314071c) && com.tencent.mm.sdk.platformtools.x8.K0(fVar.f314070b)) {
                return;
            }
            tw4.e1.r(modRemarkRoomNameUI, fVar.f314071c, fVar.f314070b);
            return;
        }
        co.a.makeText(modRemarkRoomNameUI, modRemarkRoomNameUI.getString(R.string.f46558z7), 0).show();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(modRemarkRoomNameUI.f60894p, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
            d3VarN.U1(this.f61471d);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m0(d3VarN);
        }
        modRemarkRoomNameUI.finish();
    }
}

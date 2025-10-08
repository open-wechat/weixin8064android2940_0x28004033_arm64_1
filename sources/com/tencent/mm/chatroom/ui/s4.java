package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class s4 extends ns4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f61511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f61512e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f61513f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ModRemarkRoomNameUI f61514g;

    public s4(ModRemarkRoomNameUI modRemarkRoomNameUI, com.tencent.mm.storage.d3 d3Var, String str, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f61514g = modRemarkRoomNameUI;
        this.f61511d = d3Var;
        this.f61512e = str;
        this.f61513f = aVar;
    }

    @Override // ns4.b
    public void a(int i16, int i17, String str, ns4.b bVar) {
        ns4.f fVar = (ns4.f) bVar;
        int i18 = this.f314069a;
        ModRemarkRoomNameUI modRemarkRoomNameUI = this.f61514g;
        if (i18 != 0) {
            this.f61513f.a();
            if (com.tencent.mm.sdk.platformtools.x8.K0(fVar.f314071c) && com.tencent.mm.sdk.platformtools.x8.K0(fVar.f314070b)) {
                return;
            }
            tw4.e1.r(modRemarkRoomNameUI, fVar.f314071c, fVar.f314070b);
            return;
        }
        co.a.makeText(modRemarkRoomNameUI, modRemarkRoomNameUI.getString(R.string.f46558z7), 0).show();
        com.tencent.mm.storage.d3 d3Var = this.f61511d;
        if (d3Var != null && ((int) d3Var.f61774x2) > 0) {
            d3Var.y1(this.f61512e);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m0(d3Var);
        }
        modRemarkRoomNameUI.finish();
    }
}

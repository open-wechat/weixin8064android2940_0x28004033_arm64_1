package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.chatroom.storage.GroupToolItem;

/* loaded from: classes7.dex */
public class ab implements ib {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pb f186982a;

    public ab(pb pbVar) {
        this.f186982a = pbVar;
    }

    @Override // com.tencent.mm.ui.chatting.component.ib
    public void onClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "iStickToolsCallback click", null);
        Object tag = view.getTag();
        boolean z16 = tag instanceof GroupToolItem;
        pb pbVar = this.f186982a;
        if (z16) {
            GroupToolItem groupToolItem = (GroupToolItem) tag;
            if (com.tencent.mm.sdk.platformtools.x8.D0(groupToolItem.f60756d, "roomaa@app.origin")) {
                pb.i0(pbVar);
            } else if (com.tencent.mm.sdk.platformtools.x8.D0(groupToolItem.f60756d, "roomlive@app.origin")) {
                pb.j0(pbVar);
            } else {
                pb.k0(pbVar, groupToolItem, "1", true);
            }
            pb.l0(pbVar, groupToolItem, true);
        }
        com.tencent.mm.ui.chatting.view.j jVar = pbVar.f187938t;
        if (jVar != null) {
            jVar.b();
        }
    }
}

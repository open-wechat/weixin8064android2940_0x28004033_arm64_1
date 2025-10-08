package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.ui.chatting.ChattingUI;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class sf implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ tf f188086d;

    public sf(tf tfVar) {
        this.f188086d = tfVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.i8 item;
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if (weakReferenceK == null || weakReferenceK.get() == null || !(weakReferenceK.get() instanceof ChattingUI)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("RedPacketPreviewComponent", "show preview", null);
        tf tfVar = this.f188086d;
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) tfVar.f188141e.f186947d.f315264l.e0();
        if (kVar.getCount() == 0 || (item = kVar.getItem(0)) == null) {
            return;
        }
        com.tencent.mm.ui.chatting.viewitems.j4.Z(tfVar.f188141e.f186947d, item);
    }
}

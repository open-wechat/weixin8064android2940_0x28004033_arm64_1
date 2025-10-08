package com.tencent.mm.view.manager;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.o0;
import ht4.u0;

/* loaded from: classes10.dex */
public class m implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f200317d;

    public m(d dVar) {
        this.f200317d = dVar;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "emoji storage notify %s", str);
        if (str == null) {
            return;
        }
        this.f200317d.f200292r.b();
    }
}

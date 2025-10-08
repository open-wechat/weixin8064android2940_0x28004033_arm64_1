package com.tencent.mm.ui;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class hi implements s44.v0 {

    /* renamed from: a */
    public final /* synthetic */ SingleChatInfoUI f195722a;

    public hi(SingleChatInfoUI singleChatInfoUI) {
        this.f195722a = singleChatInfoUI;
    }

    @Override // s44.v0
    public void a(boolean z16, List list) {
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(z16);
        objArr[1] = list != null ? Integer.valueOf(list.size()) : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleChatInfoUI", "tsessionInfos result:%s size:%s", objArr);
        SingleChatInfoUI singleChatInfoUI = this.f195722a;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e64.j jVar = (e64.j) it.next();
                if (jVar != null && jVar.f219175d == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleChatInfoUI", "rspInfo" + jVar.f219175d + ",block:" + jVar.f219188t, null);
                    boolean z17 = jVar.f219188t;
                    boolean z18 = SingleChatInfoUI.f185479y;
                    singleChatInfoUI.Q6(z17);
                    break;
                }
            }
        }
        singleChatInfoUI.f185494v = null;
    }
}

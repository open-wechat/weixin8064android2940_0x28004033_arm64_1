package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;

/* loaded from: classes13.dex */
public class kk implements mw0.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lk f191671a;

    public kk(lk lkVar) {
        this.f191671a = lkVar;
    }

    @Override // mw0.j
    public void a(String str, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "updateSubscribeMsgList success", null);
        lk lkVar = this.f191671a;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = lkVar.f191729d.f191801f;
        String str2 = ChattingItemDyeingTemplate.f190406r1;
        chattingItemDyeingTemplate.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new pk(chattingItemDyeingTemplate));
        nx4.c cVar = lkVar.f191729d.f191801f.f190419s;
        if (cVar != null) {
            cVar.G();
        }
    }

    @Override // mw0.j
    public void j(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "updateSubscribeMsgList onError errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        lk lkVar = this.f191671a;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = lkVar.f191729d.f191801f;
        String str2 = ChattingItemDyeingTemplate.f190406r1;
        chattingItemDyeingTemplate.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new pk(chattingItemDyeingTemplate));
        mk mkVar = lkVar.f191729d;
        tw4.u7.makeText(mkVar.f191801f.f190419s.g(), mkVar.f191801f.f190419s.g().getString(R.string.hdd), 1).show();
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;

/* loaded from: classes13.dex */
public class jk implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lk f191582d;

    public jk(lk lkVar) {
        this.f191582d = lkVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SubscribeMsgRequestResult subscribeMsgRequestResult = (SubscribeMsgRequestResult) obj;
        lk lkVar = this.f191582d;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = lkVar.f191729d.f191801f;
        String str = ChattingItemDyeingTemplate.f190406r1;
        chattingItemDyeingTemplate.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new pk(chattingItemDyeingTemplate));
        if (subscribeMsgRequestResult != null) {
            com.tencent.mm.sdk.platformtools.x3.h(new ik(this, subscribeMsgRequestResult));
            return null;
        }
        mk mkVar = lkVar.f191729d;
        tw4.u7.makeText(mkVar.f191801f.f190419s.g(), mkVar.f191801f.f190419s.g().getString(R.string.hdd), 1).show();
        return null;
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import com.tencent.mm.msgsubscription.api.ISubscribeMsgService$Companion$SubscribeMsgListWrapper;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class lk implements com.tencent.mm.ui.qc {

    /* renamed from: d */
    public final /* synthetic */ mk f191729d;

    public lk(mk mkVar) {
        this.f191729d = mkVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        mk mkVar = this.f191729d;
        if (i16 == 100 && intent != null) {
            SubscribeMsgSettingData subscribeMsgSettingData = (SubscribeMsgSettingData) intent.getParcelableExtra("key_biz_data");
            if (subscribeMsgSettingData != null) {
                ChattingItemDyeingTemplate chattingItemDyeingTemplate = mkVar.f191801f;
                String str = ChattingItemDyeingTemplate.f190406r1;
                chattingItemDyeingTemplate.getClass();
                com.tencent.mm.sdk.platformtools.x3.h(new ok(chattingItemDyeingTemplate));
                ww0.m.f417756a.b(mkVar.f191799d, subscribeMsgSettingData, new jk(this));
                return;
            }
            return;
        }
        if (i16 != 101 || intent == null) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("key_need_update", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "back from SubscribeMsgManagerUI needUpdate: %b", Boolean.valueOf(booleanExtra));
        if (booleanExtra) {
            ISubscribeMsgService$Companion$SubscribeMsgListWrapper iSubscribeMsgService$Companion$SubscribeMsgListWrapper = (ISubscribeMsgService$Companion$SubscribeMsgListWrapper) intent.getParcelableExtra("key_biz_data");
            mw0.i iVarA = mw0.l.f307374a.a("name_biz");
            if (iSubscribeMsgService$Companion$SubscribeMsgListWrapper == null || iVarA == null) {
                return;
            }
            ChattingItemDyeingTemplate chattingItemDyeingTemplate2 = mkVar.f191801f;
            String str2 = ChattingItemDyeingTemplate.f190406r1;
            chattingItemDyeingTemplate2.getClass();
            com.tencent.mm.sdk.platformtools.x3.h(new ok(chattingItemDyeingTemplate2));
            mw0.m mVar = new mw0.m();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            String str3 = mkVar.f191799d;
            if (str3 == null) {
                str3 = "";
            }
            mVar.f307376a = str3;
            ((ArrayList) mVar.f307378c).addAll(iSubscribeMsgService$Companion$SubscribeMsgListWrapper.f67712d);
            mVar.f307379d = iSubscribeMsgService$Companion$SubscribeMsgListWrapper.f67713e;
            mVar.f307384i = new kk(this);
            ((ow0.g) iVarA).m(mVar);
        }
    }
}

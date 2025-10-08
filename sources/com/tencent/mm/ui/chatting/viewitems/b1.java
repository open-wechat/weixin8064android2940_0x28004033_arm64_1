package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateAppBrandNotifyMessageEvent;
import dl.oz;
import java.util.LinkedList;
import wq4.g27;
import wq4.qq5;

/* loaded from: classes7.dex */
public class b1 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f190625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f190626e;

    public b1(h1 h1Var, LinkedList linkedList) {
        this.f190626e = h1Var;
        this.f190625d = linkedList;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        h1 h1Var = this.f190626e;
        h1Var.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new a1(h1Var));
        if (i16 != 0 || i17 != 0) {
            tw4.u7.makeText(h1Var.f191175t.g(), R.string.hd9, 0).show();
            return 0;
        }
        if (((qq5) oVar.f66621b.f66604a) != null) {
            int i18 = 0;
            while (true) {
                LinkedList linkedList = this.f190625d;
                if (i18 >= linkedList.size()) {
                    break;
                }
                g27 g27Var = (g27) linkedList.get(i18);
                if (g27Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemAppBrandNotifyMsg", "scene end, item is null", null);
                } else {
                    UpdateAppBrandNotifyMessageEvent updateAppBrandNotifyMessageEvent = new UpdateAppBrandNotifyMessageEvent();
                    String str2 = g27Var.f399580d;
                    oz ozVar = updateAppBrandNotifyMessageEvent.f52251g;
                    ozVar.f213797a = str2;
                    ozVar.f213798b = g27Var.f399581e == 0;
                    updateAppBrandNotifyMessageEvent.e();
                }
                i18++;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppBrandNotifyMsg", "setReceiveOff failed, response is null!", null);
        }
        return 0;
    }
}

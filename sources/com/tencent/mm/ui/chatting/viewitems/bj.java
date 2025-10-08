package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class bj extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f190661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190662e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, int i16, int i17, zs zsVar) {
        super(i16, i17);
        this.f190662e = chattingItemDyeingTemplate;
        this.f190661d = zsVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) throws Resources.NotFoundException, UnsupportedEncodingException {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$11", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "on fold action click, username: %s", gtVar.f191144b);
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(gtVar.f180291a.j(), "msg", null);
        if (mapC == null || mapC.size() == 0) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$11", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str3 = (String) mapC.get(".msg.fromusername");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str3;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190662e;
        boolean zO0 = ((com.tencent.mm.ui.chatting.component.d7) ((hx4.d0) chattingItemDyeingTemplate.f190419s.f315255c.a(hx4.d0.class))).o0();
        pz4.m0 m0Var = pz4.o0.f332002a;
        if (zO0) {
            hx4.d0 d0Var = (hx4.d0) chattingItemDyeingTemplate.f190419s.f315255c.a(hx4.d0.class);
            com.tencent.mm.storage.i8 i8Var = gtVar.f180291a;
            ((com.tencent.mm.ui.chatting.component.d7) d0Var).getClass();
            str = "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$11";
            str2 = str4;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFoldMsgInfo, msgId: %d, talker: %s, showFoldStyle: %b", Long.valueOf(i8Var.getMsgId()), i8Var.V0(), Boolean.FALSE);
            String strA = m0Var.a(i8Var.j(), "msg", ".msg.appmsg.mmreader.template_detail.msg_control_info.need_fold", "0");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFoldMsgInfo, ret is null", null);
            } else {
                com.tencent.mm.storage.i8 i8VarP1 = com.tencent.mm.storage.i8.P1(i8Var);
                if (i8VarP1 != null) {
                    i8VarP1.g1(strA);
                    ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8VarP1.getMsgId(), i8VarP1, true);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFoldMsgInfo success", null);
                }
            }
        } else {
            str = "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$11";
            str2 = str4;
            hx4.a0 a0Var = (hx4.a0) chattingItemDyeingTemplate.f190419s.f315255c.a(hx4.a0.class);
            com.tencent.mm.storage.i8 i8Var2 = gtVar.f180291a;
            ((com.tencent.mm.ui.chatting.component.l6) a0Var).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFoldMsgInfo, msgId: %d, talker: %s, showFoldStyle: %b", Long.valueOf(i8Var2.getMsgId()), i8Var2.V0(), Boolean.FALSE);
            String strA2 = m0Var.a(i8Var2.j(), "msg", ".msg.appmsg.mmreader.template_detail.msg_control_info.need_fold", "0");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strA2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFoldMsgInfo, ret is null", null);
            } else {
                com.tencent.mm.storage.i8 i8VarP12 = com.tencent.mm.storage.i8.P1(i8Var2);
                if (i8VarP12 != null) {
                    i8VarP12.g1(strA2);
                    ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8VarP12.getMsgId(), i8VarP12, true);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFoldMsgInfo success", null);
                }
            }
        }
        chattingItemDyeingTemplate.j(this.f190661d, chattingItemDyeingTemplate.f190419s, gtVar.f180291a, gtVar.f191144b);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        String str5 = chattingItemDyeingTemplate.H;
        Integer numValueOf = Integer.valueOf(chattingItemDyeingTemplate.P);
        String str6 = chattingItemDyeingTemplate.N;
        Integer numValueOf2 = Integer.valueOf(ChattingItemDyeingTemplate.O0(mapC));
        Integer numValueOf3 = Integer.valueOf(chattingItemDyeingTemplate.M0());
        rw0.c cVar = chattingItemDyeingTemplate.X;
        g0Var.c(11608, str5, str2, 777777, numValueOf, str6, numValueOf2, numValueOf3, cVar.f350274f, Integer.valueOf(chattingItemDyeingTemplate.s1(cVar.f350275g)), chattingItemDyeingTemplate.X.f350276h, "", Integer.valueOf(chattingItemDyeingTemplate.R0()));
        ie0.a.h(this, str, "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class cj extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f190723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190724e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, int i16, int i17, zs zsVar) {
        super(i16, i17);
        this.f190724e = chattingItemDyeingTemplate;
        this.f190723d = zsVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) throws Resources.NotFoundException, UnsupportedEncodingException {
        cj cjVar;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$12", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "on footer action click, username: %s", gtVar.f191144b);
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(gtVar.f180291a.j(), "msg", null);
        if (mapC == null || mapC.size() == 0) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$12", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.msg_control_info.footer_action_type"), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "on footer action click, footActionType: %d", Integer.valueOf(iO));
        if (iO == 1) {
            ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190724e;
            if (!ChattingItemDyeingTemplate.h0(chattingItemDyeingTemplate)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "onFooterActionClick, checkNetwork no network", null);
                ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$12", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
                return;
            }
            String str7 = (String) mapC.get(".msg.fromusername");
            if (str7 == null) {
                str7 = "";
            }
            boolean zFa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(str7);
            ChattingItemDyeingTemplate chattingItemDyeingTemplate2 = this.f190724e;
            boolean z16 = chattingItemDyeingTemplate2.G.f307368b;
            zs zsVar = this.f190723d;
            ChattingItemDyeingTemplate.i0(chattingItemDyeingTemplate2, mapC, true, z16, zsVar.f193227d, str7, zFa);
            boolean zO0 = ((com.tencent.mm.ui.chatting.component.d7) ((hx4.d0) chattingItemDyeingTemplate.f190419s.f315255c.a(hx4.d0.class))).o0();
            pz4.m0 m0Var = pz4.o0.f332002a;
            if (zO0) {
                hx4.d0 d0Var = (hx4.d0) chattingItemDyeingTemplate.f190419s.f315255c.a(hx4.d0.class);
                com.tencent.mm.storage.i8 i8Var = gtVar.f180291a;
                ((com.tencent.mm.ui.chatting.component.d7) d0Var).getClass();
                str5 = "onClick";
                str6 = "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFooterMsgInfo, msgId: %d, talker: %s, showFooterWording: %b", Long.valueOf(i8Var.getMsgId()), i8Var.V0(), Boolean.FALSE);
                String strA = m0Var.a(i8Var.j(), "msg", ".msg.appmsg.mmreader.template_detail.msg_control_info.need_footer", "0");
                if (com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFooterMsgInfo, ret is null", null);
                } else {
                    com.tencent.mm.storage.i8 i8VarP1 = com.tencent.mm.storage.i8.P1(i8Var);
                    if (i8VarP1 != null) {
                        i8VarP1.g1(strA);
                        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8VarP1.getMsgId(), i8VarP1, true);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFooterMsgInfo success", null);
                    }
                }
            } else {
                str5 = "onClick";
                str6 = "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan";
                hx4.a0 a0Var = (hx4.a0) chattingItemDyeingTemplate.f190419s.f315255c.a(hx4.a0.class);
                com.tencent.mm.storage.i8 i8Var2 = gtVar.f180291a;
                ((com.tencent.mm.ui.chatting.component.l6) a0Var).getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFooterMsgInfo, msgId: %d, talker: %s, showFooterWording: %b", Long.valueOf(i8Var2.getMsgId()), i8Var2.V0(), Boolean.FALSE);
                String strA2 = m0Var.a(i8Var2.j(), "msg", ".msg.appmsg.mmreader.template_detail.msg_control_info.need_footer", "0");
                if (com.tencent.mm.sdk.platformtools.x8.K0(strA2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFooterMsgInfo, ret is null", null);
                } else {
                    com.tencent.mm.storage.i8 i8VarP12 = com.tencent.mm.storage.i8.P1(i8Var2);
                    if (i8VarP12 != null) {
                        i8VarP12.g1(strA2);
                        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8VarP12.getMsgId(), i8VarP12, true);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "updateFooterMsgInfo success", null);
                    }
                }
            }
            chattingItemDyeingTemplate.j(zsVar, chattingItemDyeingTemplate.f190419s, gtVar.f180291a, gtVar.f191144b);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str8 = chattingItemDyeingTemplate.H;
            Integer numValueOf = Integer.valueOf(chattingItemDyeingTemplate.P);
            String str9 = chattingItemDyeingTemplate.N;
            Integer numValueOf2 = Integer.valueOf(ChattingItemDyeingTemplate.O0(mapC));
            Integer numValueOf3 = Integer.valueOf(chattingItemDyeingTemplate.M0());
            rw0.c cVar = chattingItemDyeingTemplate.X;
            g0Var.c(11608, str8, str7, 888888, numValueOf, str9, numValueOf2, numValueOf3, cVar.f350274f, Integer.valueOf(chattingItemDyeingTemplate.s1(cVar.f350275g)), chattingItemDyeingTemplate.X.f350276h, "", Integer.valueOf(chattingItemDyeingTemplate.R0()));
            chattingItemDyeingTemplate.f1(true, gtVar.f180291a, mapC, str7);
            cjVar = this;
            str = "(Landroid/view/View;)V";
            str2 = "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$12";
            str3 = str5;
            str4 = str6;
        } else {
            cjVar = this;
            str = "(Landroid/view/View;)V";
            str2 = "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$12";
            str3 = "onClick";
            str4 = "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan";
        }
        ie0.a.h(cjVar, str2, str4, str3, str);
    }
}

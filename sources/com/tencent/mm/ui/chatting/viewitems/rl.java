package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class rl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192309d;

    public rl(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f192309d = chattingItemDyeingTemplate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(gtVar.f180291a.j(), "msg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "values map is null.", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.category.item.template_op_type"), -1);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192309d;
        if (iO == 1) {
            com.tencent.mm.storage.i8 i8Var = gtVar.f180291a;
            ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).aa(chattingItemDyeingTemplate.f190419s.g(), new bu0.m1(0, i8Var.j(), i8Var.P0(), i8Var.getMsgId(), gtVar.f191144b, chattingItemDyeingTemplate.f190419s.v()));
            chattingItemDyeingTemplate.p0(9, chattingItemDyeingTemplate.I, chattingItemDyeingTemplate.H);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str = chattingItemDyeingTemplate.H;
            String str2 = gtVar.f191144b;
            Integer numValueOf = Integer.valueOf(chattingItemDyeingTemplate.P);
            String str3 = chattingItemDyeingTemplate.N;
            Integer numValueOf2 = Integer.valueOf(ChattingItemDyeingTemplate.O0(mapC));
            Integer numValueOf3 = Integer.valueOf(chattingItemDyeingTemplate.M0());
            rw0.c cVar = chattingItemDyeingTemplate.X;
            g0Var.c(11608, str, str2, 0, numValueOf, str3, numValueOf2, numValueOf3, cVar.f350274f, Integer.valueOf(chattingItemDyeingTemplate.s1(cVar.f350275g)), chattingItemDyeingTemplate.X.f350276h, "", Integer.valueOf(chattingItemDyeingTemplate.R0()));
        } else if (iO == 2) {
            String str4 = (String) mapC.get(".msg.appmsg.mmreader.category.item.schedule_username");
            long jU = com.tencent.mm.sdk.platformtools.x8.U((String) mapC.get(".msg.appmsg.mmreader.category.item.schedule_messvrid"), -1L);
            ChattingItemDyeingTemplate.e0(chattingItemDyeingTemplate, view.getContext(), str4, jU);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "[onClick] Remind! username:%s svrMsgId:%s", str4, Long.valueOf(jU));
        }
        chattingItemDyeingTemplate.g1(2, chattingItemDyeingTemplate.f190419s.v(), gtVar.f191144b);
        ChattingItemDyeingTemplate.d0(chattingItemDyeingTemplate, 8, gtVar.f191144b, iO == 1 ? 1 : 2, 0);
        chattingItemDyeingTemplate.c1(4, mapC, "");
        ChattingItemDyeingTemplate.c0(chattingItemDyeingTemplate, 6, gtVar.f180291a);
        if (chattingItemDyeingTemplate.f190425x0) {
            ix4.l0.b(chattingItemDyeingTemplate.f190419s, gtVar.f180291a, mapC, 2);
        }
        ChattingItemDyeingTemplate.a0(chattingItemDyeingTemplate, gtVar, mapC);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

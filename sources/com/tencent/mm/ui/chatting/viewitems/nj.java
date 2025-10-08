package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class nj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191899d;

    public nj(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f191899d = chattingItemDyeingTemplate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "on header (%s) name click", gtVar.f191144b);
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(gtVar.f180291a.j(), "msg", null);
        String str2 = (String) mapC.get(".msg.fromusername");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191899d;
        String str3 = chattingItemDyeingTemplate.H;
        Integer numValueOf = Integer.valueOf(chattingItemDyeingTemplate.P);
        String str4 = chattingItemDyeingTemplate.N;
        Integer numValueOf2 = Integer.valueOf(ChattingItemDyeingTemplate.O0(mapC));
        Integer numValueOf3 = Integer.valueOf(chattingItemDyeingTemplate.M0());
        rw0.c cVar = chattingItemDyeingTemplate.X;
        g0Var.c(11608, str3, str2, 66666, numValueOf, str4, numValueOf2, numValueOf3, cVar.f350274f, Integer.valueOf(chattingItemDyeingTemplate.s1(cVar.f350275g)), chattingItemDyeingTemplate.X.f350276h, "", Integer.valueOf(chattingItemDyeingTemplate.R0()));
        String str5 = (String) mapC.get(".msg.appmsg.mmreader.template_header.weapp_username");
        String str6 = str5 == null ? "" : str5;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
            String str7 = (String) mapC.get(".msg.appmsg.mmreader.template_header.header_jump_url");
            str = str7 != null ? str7 : "";
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", str);
                intent.putExtra("key_enable_teen_mode_check", true);
                intent.putExtra("key_enable_fts_quick", true);
                a0.f(intent, chattingItemDyeingTemplate.f190419s.v());
                oq4.l.j(chattingItemDyeingTemplate.f190419s.g(), "webview", ".ui.tools.WebViewUI", intent, null);
            }
        } else {
            String str8 = (String) mapC.get(".msg.appmsg.mmreader.template_header.weapp_path");
            String str9 = str8 == null ? "" : str8;
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_header.weapp_state"), 0);
            int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_header.weapp_version"), 0);
            String str10 = (String) mapC.get(".msg.appmsg.template_id");
            str = str10 != null ? str10 : "";
            AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
            appBrandStatObject.f82714g = gtVar.f180291a.P0() + ":" + gtVar.f191144b + ":" + chattingItemDyeingTemplate.f190419s.v() + ":" + str;
            appBrandStatObject.f82713f = ChattingItemDyeingTemplate.Z(str);
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Fa(chattingItemDyeingTemplate.f190419s.g(), str6, null, iO, iO2, str9, appBrandStatObject);
        }
        ChattingItemDyeingTemplate.a0(chattingItemDyeingTemplate, gtVar, mapC);
        chattingItemDyeingTemplate.g1(10, chattingItemDyeingTemplate.f190419s.v(), str2);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

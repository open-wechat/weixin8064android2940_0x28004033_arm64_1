package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class yj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f193136d;

    public yj(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f193136d = chattingItemDyeingTemplate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(gtVar.f180291a.j(), "msg", null);
        boolean zY = false;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f193136d;
        if (mapC != null && mapC.size() != 0) {
            com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.we_app_state"), 0);
            if (ChattingItemDyeingTemplate.b0(chattingItemDyeingTemplate, mapC)) {
                zY = com.tencent.mm.sdk.platformtools.x8.y((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.block"), false);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "on app brand(%s) name click, blockProfile: %b", gtVar.f191144b, Boolean.valueOf(zY));
        if (!zY) {
            view.getContext();
            String str = gtVar.f191144b;
            chattingItemDyeingTemplate.getClass();
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(str);
            if (b5VarDa != null) {
                chattingItemDyeingTemplate.p0(1, b5VarDa.field_appId, chattingItemDyeingTemplate.H);
            }
            Intent intent = new Intent();
            intent.putExtra("key_username", str);
            intent.putExtra("key_from_scene", 5);
            if (b5VarDa != null) {
                h21.f5 f5Var = new h21.f5();
                f5Var.f258179a = b5VarDa.field_appId;
                f5Var.f258188j = 6;
                intent.putExtra("key_scene_exposed_params", f5Var.a());
            }
            oq4.l.j(chattingItemDyeingTemplate.f190419s.g(), "appbrand", ".ui.AppBrandProfileUI", intent, null);
            chattingItemDyeingTemplate.g1(10, chattingItemDyeingTemplate.f190419s.v(), gtVar.f191144b);
        }
        ChattingItemDyeingTemplate.c0(chattingItemDyeingTemplate, 4, gtVar.f180291a);
        if (chattingItemDyeingTemplate.f190425x0) {
            ix4.l0.b(chattingItemDyeingTemplate.f190419s, gtVar.f180291a, mapC, 10);
        }
        ChattingItemDyeingTemplate.a0(chattingItemDyeingTemplate, gtVar, mapC);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class sj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f192416e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f192417f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ zs f192418g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192419h;

    public sj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, com.tencent.mm.storage.i8 i8Var, String str, Map map, zs zsVar) {
        this.f192419h = chattingItemDyeingTemplate;
        this.f192415d = i8Var;
        this.f192416e = str;
        this.f192417f = map;
        this.f192418g = zsVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192419h;
        com.tencent.mm.ui.chatting.c6 c6VarX = chattingItemDyeingTemplate.x(chattingItemDyeingTemplate.f190419s);
        if (c6VarX != null) {
            c6VarX.onClick(view);
        }
        com.tencent.mm.storage.i8 i8Var = this.f192415d;
        String strV0 = i8Var.V0();
        String str = this.f192416e;
        chattingItemDyeingTemplate.g1(2, strV0, str);
        boolean z16 = chattingItemDyeingTemplate.f190425x0;
        Map map = this.f192417f;
        if (z16) {
            ix4.l0.b(chattingItemDyeingTemplate.f190419s, i8Var, map, 2);
        }
        ChattingItemDyeingTemplate.d0(chattingItemDyeingTemplate, 8, str, 2, 0);
        chattingItemDyeingTemplate.c1(4, map, "");
        ChattingItemDyeingTemplate.c0(chattingItemDyeingTemplate, 6, i8Var);
        zs zsVar = this.f192418g;
        if (((com.tencent.mm.ui.chatting.component.j0) ((hx4.h) chattingItemDyeingTemplate.f190419s.f315255c.a(hx4.h.class))).j0()) {
            try {
                cm cmVarA = cm.a(map);
                com.tencent.wechat.aff.brand_service.a aVar = com.tencent.wechat.aff.brand_service.a.f202667b;
                com.tencent.wechat.mm.brand_service.w wVar = new com.tencent.wechat.mm.brand_service.w();
                com.tencent.wechat.mm.brand_service.v vVar = new com.tencent.wechat.mm.brand_service.v();
                vVar.f204037g = com.tencent.wechat.mm.brand_service.u.Click;
                vVar.f204036f = System.currentTimeMillis();
                vVar.f204035e = i8Var.V0();
                vVar.f204034d = aVar.b();
                vVar.f204038h = "102_1";
                vVar.f204039i = "template_message";
                String strValueOf = String.valueOf(i8Var.P0());
                if (strValueOf == null) {
                    strValueOf = "";
                }
                vVar.f204040m = strValueOf;
                vVar.f204042o = String.valueOf(zsVar.getAdapterPosition() + 1);
                lf0.g gVar = new lf0.g();
                String str2 = cmVarA.f190738f;
                if (str2 == null) {
                    str2 = "";
                }
                lf0.g gVarH = gVar.h("content", str2);
                gVarH.p("send_timestamp", cmVarA.f190735c);
                vVar.f204044q = gVarH.toString();
                wVar.f204076d = vVar;
                aVar.e(wVar);
            } catch (lf0.f e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "json error: %s" + e16, null);
            }
        }
        ChattingItemDyeingTemplate.a0(chattingItemDyeingTemplate, (gt) view.getTag(), map);
        String str3 = (String) map.get(".msg.appmsg.mmreader.template_header.ecs_overall_jump_info");
        String str4 = str3 != null ? str3 : "";
        if (!TextUtils.isEmpty(str4)) {
            ChattingItemDyeingTemplate.l0(chattingItemDyeingTemplate, str4);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

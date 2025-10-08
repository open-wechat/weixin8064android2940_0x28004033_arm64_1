package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class hl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f191416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f191417e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191418f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f191419g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f191420h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191421i;

    public hl(ChattingItemDyeingTemplate chattingItemDyeingTemplate, int i16, Map map, com.tencent.mm.storage.i8 i8Var, String str, String str2) {
        this.f191421i = chattingItemDyeingTemplate;
        this.f191416d = i16;
        this.f191417e = map;
        this.f191418f = i8Var;
        this.f191419g = str;
        this.f191420h = str2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191421i;
        Map map = this.f191417e;
        int i16 = this.f191416d;
        if (i16 == 1) {
            String str = (String) map.get(".msg.appmsg.mmreader.category.item.schedule_username");
            long jU = com.tencent.mm.sdk.platformtools.x8.U((String) map.get(".msg.appmsg.mmreader.category.item.schedule_messvrid"), -1L);
            ChattingItemDyeingTemplate.e0(chattingItemDyeingTemplate, view.getContext(), str, jU);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(795L, 2L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "[onClick] Remind! username:%s svrMsgId:%s", str, Long.valueOf(jU));
        } else if (i16 == 2) {
            oq4.l.u(view.getContext(), ".ui.AllRemindMsgUI", new Intent(), null);
        }
        if (chattingItemDyeingTemplate.f190425x0) {
            ix4.l0.b(chattingItemDyeingTemplate.f190419s, this.f191418f, map, 3);
        }
        this.f191421i.d1(5, this.f191417e, this.f191419g, "", this.f191420h);
        gt gtVar = (gt) view.getTag();
        ChattingItemDyeingTemplate.a0(chattingItemDyeingTemplate, gtVar, map);
        chattingItemDyeingTemplate.g1(3, chattingItemDyeingTemplate.f190419s.v(), gtVar.f191144b);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$54", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

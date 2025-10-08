package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class wk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f192979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192980e;

    public wk(ChattingItemDyeingTemplate chattingItemDyeingTemplate, Map map) {
        this.f192980e = chattingItemDyeingTemplate;
        this.f192979d = map;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$46", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Map map = this.f192979d;
        String str = (String) map.get(".msg.appmsg.mmreader.template_header.finder_feedid");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str2 = str == null ? "" : str;
        String str3 = (String) map.get(".msg.appmsg.mmreader.template_header.finder_nonceid");
        String str4 = str3 == null ? "" : str3;
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192980e;
        ((dz0.w6) f5Var).vb(chattingItemDyeingTemplate.f190419s.g(), str2, str4, false, 16, qb0.g0.bf(2));
        chattingItemDyeingTemplate.c1(3, map, "");
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$46", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

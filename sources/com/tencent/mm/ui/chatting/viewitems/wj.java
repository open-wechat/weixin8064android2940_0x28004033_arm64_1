package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class wj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f192976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f192977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192978f;

    public wj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str, Map map) {
        this.f192978f = chattingItemDyeingTemplate;
        this.f192976d = str;
        this.f192977e = map;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192978f;
        ((dz0.w6) f5Var).Hb(chattingItemDyeingTemplate.f190419s.g(), this.f192976d, 16, qb0.g0.bf(2));
        Map map = this.f192977e;
        chattingItemDyeingTemplate.c1(2, map, "");
        ChattingItemDyeingTemplate.a0(chattingItemDyeingTemplate, (gt) view.getTag(), map);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

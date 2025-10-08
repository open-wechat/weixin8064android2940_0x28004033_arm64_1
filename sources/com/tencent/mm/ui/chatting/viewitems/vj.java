package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class vj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f192889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192890e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f192891f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192892g;

    public vj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str, com.tencent.mm.storage.i8 i8Var, Map map) {
        this.f192892g = chattingItemDyeingTemplate;
        this.f192889d = str;
        this.f192890e = i8Var;
        this.f192891f = map;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$27", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192892g;
        nx4.c cVar = chattingItemDyeingTemplate.f190419s;
        if (chattingItemDyeingTemplate.f190465h == null) {
            chattingItemDyeingTemplate.f190465h = new com.tencent.mm.ui.chatting.n5(cVar);
        }
        com.tencent.mm.ui.chatting.n5 n5Var = chattingItemDyeingTemplate.f190465h;
        if (n5Var != null) {
            n5Var.onClick(view);
        }
        chattingItemDyeingTemplate.g1(10, chattingItemDyeingTemplate.f190419s.v(), this.f192889d);
        boolean z16 = chattingItemDyeingTemplate.f190425x0;
        Map map = this.f192891f;
        if (z16) {
            ix4.l0.b(chattingItemDyeingTemplate.f190419s, this.f192890e, map, 10);
        }
        ChattingItemDyeingTemplate.a0(chattingItemDyeingTemplate, (gt) view.getTag(), map);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$27", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

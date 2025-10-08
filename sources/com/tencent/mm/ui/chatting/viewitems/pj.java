package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class pj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f192086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192087f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f192088g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192089h;

    public pj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, nx4.c cVar, String str, com.tencent.mm.storage.i8 i8Var, Map map) {
        this.f192089h = chattingItemDyeingTemplate;
        this.f192085d = cVar;
        this.f192086e = str;
        this.f192087f = i8Var;
        this.f192088g = map;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192089h;
        com.tencent.mm.ui.chatting.n5 n5Var = chattingItemDyeingTemplate.f190465h;
        nx4.c cVar = this.f192085d;
        if (n5Var == null) {
            chattingItemDyeingTemplate.f190465h = new com.tencent.mm.ui.chatting.n5(cVar);
        }
        com.tencent.mm.ui.chatting.n5 n5Var2 = chattingItemDyeingTemplate.f190465h;
        if (n5Var2 != null) {
            n5Var2.onClick(view);
        }
        chattingItemDyeingTemplate.g1(10, cVar.v(), this.f192086e);
        boolean z16 = chattingItemDyeingTemplate.f190425x0;
        com.tencent.mm.storage.i8 i8Var = this.f192087f;
        if (z16) {
            ix4.l0.b(cVar, i8Var, this.f192088g, 10);
        }
        ChattingItemDyeingTemplate.c0(chattingItemDyeingTemplate, 4, i8Var);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

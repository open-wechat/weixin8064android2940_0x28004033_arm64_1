package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class qj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f192189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192191f;

    public qj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str, com.tencent.mm.storage.i8 i8Var) {
        this.f192191f = chattingItemDyeingTemplate;
        this.f192189d = str;
        this.f192190e = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192191f;
        com.tencent.mm.ui.chatting.c6 c6VarX = chattingItemDyeingTemplate.x(chattingItemDyeingTemplate.f190419s);
        if (c6VarX != null) {
            c6VarX.onClick(view);
        }
        if (chattingItemDyeingTemplate.Z) {
            ChattingItemDyeingTemplate.d0(chattingItemDyeingTemplate, 8, this.f192189d, 2, 0);
        }
        ChattingItemDyeingTemplate.c0(chattingItemDyeingTemplate, 6, this.f192190e);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$22", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final /* synthetic */ class ChattingItemDyeingTemplate$$f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190443d;

    public /* synthetic */ ChattingItemDyeingTemplate$$f(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f190443d = chattingItemDyeingTemplate;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190443d;
        chattingItemDyeingTemplate.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", chattingItemDyeingTemplate, array);
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).i(view.getContext());
        chattingItemDyeingTemplate.g1(3, chattingItemDyeingTemplate.f190419s.v(), "");
        ie0.a.h(chattingItemDyeingTemplate, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

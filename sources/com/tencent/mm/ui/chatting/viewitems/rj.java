package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class rj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f192306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192307e;

    public rj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str) {
        this.f192307e = chattingItemDyeingTemplate;
        this.f192306d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ChattingItemDyeingTemplate.l0(this.f192307e, this.f192306d);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

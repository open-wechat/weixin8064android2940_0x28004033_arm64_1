package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class uj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f192805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192806e;

    public uj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str) {
        this.f192806e = chattingItemDyeingTemplate;
        this.f192805d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f192805d);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192806e;
        a0.f(intent, chattingItemDyeingTemplate.f190419s.v());
        oq4.l.j(chattingItemDyeingTemplate.f190419s.g(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

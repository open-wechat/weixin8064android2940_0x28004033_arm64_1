package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class aj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xs f190602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190603e;

    public aj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, xs xsVar) {
        this.f190603e = chattingItemDyeingTemplate;
        this.f190602d = xsVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException, UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xs xsVar = this.f190602d;
        xsVar.f193070k.setVisibility(8);
        gt gtVar = (gt) xsVar.f193073n.f193156a.getTag();
        com.tencent.mm.storage.i8 i8Var = gtVar.f180291a;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190603e;
        ChattingItemDyeingTemplate.c0(chattingItemDyeingTemplate, 3, i8Var);
        ChattingItemDyeingTemplate.k0(chattingItemDyeingTemplate, xsVar, gtVar, gtVar.c());
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

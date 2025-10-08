package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes13.dex */
public class pk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192090d;

    public pk(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f192090d = chattingItemDyeingTemplate;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192090d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = chattingItemDyeingTemplate.f190415l1;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        chattingItemDyeingTemplate.f190415l1.dismiss();
    }
}

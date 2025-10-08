package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class ak implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190604a;

    public ak(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f190604a = chattingItemDyeingTemplate;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Boolean bool = (Boolean) obj;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190604a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = chattingItemDyeingTemplate.f190420t;
        if (r3Var != null) {
            r3Var.dismiss();
            chattingItemDyeingTemplate.f190420t = null;
        }
        Boolean boolValueOf = Boolean.valueOf(bool.booleanValue() & chattingItemDyeingTemplate.W);
        chattingItemDyeingTemplate.W = false;
        return boolValueOf;
    }
}

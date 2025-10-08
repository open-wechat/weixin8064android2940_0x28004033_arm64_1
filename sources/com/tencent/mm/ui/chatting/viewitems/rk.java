package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class rk implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192308a;

    public rk(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f192308a = chattingItemDyeingTemplate;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(h21.b5 b5Var) {
        if (b5Var != null) {
            ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192308a;
            String str = chattingItemDyeingTemplate.I;
            chattingItemDyeingTemplate.I = b5Var.field_appId;
        }
    }
}

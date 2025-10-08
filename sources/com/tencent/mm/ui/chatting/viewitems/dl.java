package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class dl implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a */
    public final /* synthetic */ rt f190826a;

    /* renamed from: b */
    public final /* synthetic */ String f190827b;

    /* renamed from: c */
    public final /* synthetic */ ChattingItemDyeingTemplate f190828c;

    public dl(ChattingItemDyeingTemplate chattingItemDyeingTemplate, rt rtVar, String str) {
        this.f190828c = chattingItemDyeingTemplate;
        this.f190826a = rtVar;
        this.f190827b = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(h21.b5 b5Var) {
        if (b5Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new cl(this, b5Var.field_brandIconURL, b5Var.field_nickname));
    }
}

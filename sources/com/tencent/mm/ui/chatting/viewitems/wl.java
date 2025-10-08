package com.tencent.mm.ui.chatting.viewitems;

import java.util.Map;

/* loaded from: classes7.dex */
public class wl implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a */
    public final /* synthetic */ String f192981a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192982b;

    /* renamed from: c */
    public final /* synthetic */ Map f192983c;

    /* renamed from: d */
    public final /* synthetic */ tl f192984d;

    public wl(tl tlVar, String str, com.tencent.mm.storage.i8 i8Var, Map map) {
        this.f192984d = tlVar;
        this.f192981a = str;
        this.f192982b = i8Var;
        this.f192983c = map;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "cancel", null);
        tl tlVar = this.f192984d;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = tlVar.f192724e;
        boolean z16 = chattingItemDyeingTemplate.Z;
        String str = this.f192981a;
        if (z16) {
            ChattingItemDyeingTemplate.d0(chattingItemDyeingTemplate, 9, str, 0, 4);
        }
        ChattingItemDyeingTemplate chattingItemDyeingTemplate2 = tlVar.f192724e;
        com.tencent.mm.storage.i8 i8Var = this.f192982b;
        chattingItemDyeingTemplate2.g1(11, i8Var.V0(), str);
        ChattingItemDyeingTemplate chattingItemDyeingTemplate3 = tlVar.f192724e;
        if (chattingItemDyeingTemplate3.f190425x0) {
            ix4.l0.b(chattingItemDyeingTemplate3.f190419s, i8Var, this.f192983c, 11);
        }
    }
}

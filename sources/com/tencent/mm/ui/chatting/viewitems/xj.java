package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class xj implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f193049a;

    public xj(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f193049a = chattingItemDyeingTemplate;
    }

    @Override // e65.e
    public void a(Object obj) {
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f193049a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = chattingItemDyeingTemplate.f190420t;
        if (r3Var != null) {
            r3Var.dismiss();
            chattingItemDyeingTemplate.f190420t = null;
        }
        chattingItemDyeingTemplate.W = false;
        if (obj instanceof b) {
            b bVar = (b) obj;
            int i16 = bVar.f190621a;
            if (i16 == 0) {
                c.a(15);
            } else if (i16 == 1) {
                c.a(12);
            } else if (i16 == 2) {
                c.a(14);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", bVar.f190622b, null);
        }
    }
}

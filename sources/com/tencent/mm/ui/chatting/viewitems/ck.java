package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class ck implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f190725a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190726b;

    public ck(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str) {
        this.f190726b = chattingItemDyeingTemplate;
        this.f190725a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        final e65.b bVarC = e65.u.c();
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        final String str = this.f190725a;
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0 || !d3VarN.o2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "contact do not exist.(username : %s)", str);
            c.a(2);
            ((nt0.w6) nt0.x7.a()).a(str, "", new nt0.y7() { // from class: com.tencent.mm.ui.chatting.viewitems.ck$$a
                @Override // nt0.y7
                public final void a(String str2, boolean z16) {
                    Boolean boolValueOf = Boolean.valueOf(z16);
                    ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190727a.f190726b;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "flush contact callback, username: %s, success: %b, isUpdatingBizInfo: %b", str2, boolValueOf, Boolean.valueOf(chattingItemDyeingTemplate.W));
                    boolean z17 = chattingItemDyeingTemplate.W;
                    e65.b bVar = bVarC;
                    if (!z17) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "callback when request interrupted by user", null);
                        bVar.a(new b(1, "flush contact fail"));
                        return;
                    }
                    boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    String str3 = str;
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (!str3.equals(str2) || !z16) {
                        bVar.a(new b(1, "flush contact fail"));
                    } else {
                        c.a(11);
                        bVar.c(Boolean.TRUE);
                    }
                }
            });
        } else {
            bVarC.c(Boolean.TRUE);
        }
        return Boolean.FALSE;
    }
}

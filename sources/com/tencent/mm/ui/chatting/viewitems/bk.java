package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class bk implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f190663a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190664b;

    public bk(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str) {
        this.f190664b = chattingItemDyeingTemplate;
        this.f190663a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        final e65.b bVarC = e65.u.c();
        final String str = this.f190663a;
        vj.o oVarB = bu0.z.b(str);
        if (oVarB == null || com.tencent.mm.sdk.platformtools.x8.K0(oVarB.field_appId)) {
            if (oVarB == null) {
                vj.o oVar = new vj.o();
                oVar.field_username = str;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "insert stub bizInfo, username: %s, success: %b", str, Boolean.valueOf(bu0.x2.Ka().update(oVar, new String[0])));
            }
            c.a(3);
            if (!bu0.x2.da().c(str, new bu0.c() { // from class: com.tencent.mm.ui.chatting.viewitems.bk$$a
                @Override // bu0.c
                public final void a(boolean z16, String str2) {
                    Boolean boolValueOf = Boolean.valueOf(z16);
                    ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190665a.f190664b;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "flush bizInfo callback, username: %s, success: %b, isUpdatingBizInfo: %b", str2, boolValueOf, Boolean.valueOf(chattingItemDyeingTemplate.W));
                    boolean z17 = chattingItemDyeingTemplate.W;
                    e65.b bVar = bVarC;
                    if (!z17) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "callback when request interrupted by user", null);
                        bVar.a(new b(2, "flush bizInfo fail"));
                        return;
                    }
                    boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!str2.equals(str) || !z16) {
                        bVar.a(new b(2, "flush bizInfo fail"));
                    } else {
                        c.a(13);
                        bVar.c(Boolean.TRUE);
                    }
                }
            })) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "try2UpdateBizAttributes fail", null);
                bVarC.a(new b(2, "flush bizInfo fail"));
            }
        } else {
            bVarC.c(Boolean.TRUE);
        }
        return null;
    }
}

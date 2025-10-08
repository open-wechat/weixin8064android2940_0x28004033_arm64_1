package com.tencent.mm.ui.chatting.viewitems;

import java.util.Map;

/* loaded from: classes7.dex */
public class uk implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f192807a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192808b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ rt f192809c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f192810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f192811e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192812f;

    public uk(ChattingItemDyeingTemplate chattingItemDyeingTemplate, Map map, com.tencent.mm.storage.i8 i8Var, rt rtVar, zs zsVar, String str) {
        this.f192812f = chattingItemDyeingTemplate;
        this.f192807a = map;
        this.f192808b = i8Var;
        this.f192809c = rtVar;
        this.f192810d = zsVar;
        this.f192811e = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(h21.b5 b5Var) {
        if (b5Var == null) {
            return;
        }
        String str = b5Var.field_appId;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192812f;
        chattingItemDyeingTemplate.I = str;
        chattingItemDyeingTemplate.G.f307367a = !((b5Var.field_appOpt & 1) > 0);
        com.tencent.mm.sdk.platformtools.x3.h(new tk(this));
    }
}

package com.tencent.mm.ui.chatting.viewitems;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class gk implements mw0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f191108a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeakReference f191109b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191110c;

    public gk(ChattingItemDyeingTemplate chattingItemDyeingTemplate, Map map, WeakReference weakReference) {
        this.f191110c = chattingItemDyeingTemplate;
        this.f191108a = map;
        this.f191109b = weakReference;
    }

    @Override // mw0.g
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "try2HandleOtherTypeBizMsgLogic onError", null);
    }

    @Override // mw0.g
    public void b(String str, mw0.h hVar) {
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191110c;
        if (str.equals(chattingItemDyeingTemplate.H)) {
            Map map = this.f191108a;
            if (chattingItemDyeingTemplate.V0(map)) {
                WeakReference weakReference = chattingItemDyeingTemplate.f190416p0;
                if (weakReference.get() != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "try2HandleOtherTypeBizMsgLogic onUpdated templateId: %s, isSubscribed: %b, switchOpen: %b", str, Boolean.valueOf(hVar.f307367a), Boolean.valueOf(hVar.f307368b));
                    ChattingItemDyeingTemplate chattingItemDyeingTemplate2 = (ChattingItemDyeingTemplate) weakReference.get();
                    mw0.h hVar2 = new mw0.h(hVar.f307367a, hVar.f307368b);
                    chattingItemDyeingTemplate2.G = hVar2;
                    hVar2.f307370d = hVar.f307370d;
                    hVar2.f307369c = hVar.f307369c;
                    hVar2.f307371e = hVar.f307371e;
                    hVar2.f307372f = hVar.f307372f;
                    WeakReference weakReference2 = this.f191109b;
                    if (weakReference2.get() != null) {
                        chattingItemDyeingTemplate.i1((rt) weakReference2.get(), (hVar.f307367a && hVar.f307368b) ? 8 : 0, map);
                    }
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = chattingItemDyeingTemplate2.Y;
                    if (i1Var != null && i1Var.i()) {
                        chattingItemDyeingTemplate2.Y.u();
                    }
                    hx4.a0 a0Var = (hx4.a0) chattingItemDyeingTemplate2.f190419s.f315255c.a(hx4.a0.class);
                    ((HashMap) ((com.tencent.mm.ui.chatting.component.l6) a0Var).f187721o).put(chattingItemDyeingTemplate.H, Boolean.valueOf((hVar.f307367a && hVar.f307368b) ? false : true));
                }
            }
        }
    }
}

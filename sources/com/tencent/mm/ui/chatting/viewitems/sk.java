package com.tencent.mm.ui.chatting.viewitems;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class sk implements mw0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f192420a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeakReference f192421b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f192422c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192424e;

    public sk(ChattingItemDyeingTemplate chattingItemDyeingTemplate, String str, WeakReference weakReference, Map map, com.tencent.mm.storage.i8 i8Var) {
        this.f192424e = chattingItemDyeingTemplate;
        this.f192420a = str;
        this.f192421b = weakReference;
        this.f192422c = map;
        this.f192423d = i8Var;
    }

    @Override // mw0.g
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "getSubscribeStatus onError", null);
    }

    @Override // mw0.g
    public void b(String str, mw0.h hVar) {
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192424e;
        if (str.equals(chattingItemDyeingTemplate.H)) {
            WeakReference weakReference = chattingItemDyeingTemplate.f190416p0;
            if (weakReference.get() != null) {
                boolean z16 = hVar.f307367a;
                ChattingItemDyeingTemplate chattingItemDyeingTemplate2 = (ChattingItemDyeingTemplate) weakReference.get();
                mw0.h hVar2 = new mw0.h(hVar.f307367a, hVar.f307368b);
                chattingItemDyeingTemplate2.G = hVar2;
                hVar2.f307370d = hVar.f307370d;
                hVar2.f307369c = hVar.f307369c;
                hVar2.f307371e = hVar.f307371e;
                hVar2.f307372f = hVar.f307372f;
                WeakReference weakReference2 = this.f192421b;
                if (weakReference2.get() != null) {
                    this.f192424e.T0(this.f192422c, this.f192423d, ((zs) weakReference2.get()).f193227d, true, chattingItemDyeingTemplate2.G, true);
                    ChattingItemDyeingTemplate.m0(chattingItemDyeingTemplate, (zs) weakReference2.get(), this.f192422c, this.f192423d, this.f192420a);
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

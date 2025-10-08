package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class fk implements mw0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f191038a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191039b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WeakReference f191040c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f191041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191042e;

    public fk(ChattingItemDyeingTemplate chattingItemDyeingTemplate, Map map, com.tencent.mm.storage.i8 i8Var, WeakReference weakReference, String str) {
        this.f191042e = chattingItemDyeingTemplate;
        this.f191038a = map;
        this.f191039b = i8Var;
        this.f191040c = weakReference;
        this.f191041d = str;
    }

    @Override // mw0.g
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "getSubscribeStatus onError", null);
    }

    @Override // mw0.g
    public void b(String str, mw0.h hVar) {
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191042e;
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
                WeakReference weakReference2 = this.f191040c;
                zs zsVar = (zs) weakReference2.get();
                com.tencent.mm.storage.i8 i8Var = this.f191039b;
                Map map = this.f191038a;
                if (zsVar == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "tplHolder ref is not alive", null);
                } else {
                    rt rtVar = zsVar.f193227d;
                    if (hVar.f307367a && hVar.f307368b) {
                        chattingItemDyeingTemplate.i1(rtVar, 8, map);
                        rtVar.P.setText(chattingItemDyeingTemplate.f190419s.q().getString(R.string.hd_));
                    } else {
                        chattingItemDyeingTemplate.i1(rtVar, 0, map);
                        rtVar.P.setText(chattingItemDyeingTemplate.f190419s.q().getString(R.string.hda));
                    }
                    rtVar.O.setTag(R.id.k7s, i8Var);
                }
                if (weakReference2.get() != null) {
                    ChattingItemDyeingTemplate.m0(chattingItemDyeingTemplate, (zs) weakReference2.get(), map, i8Var, this.f191041d);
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

package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class hj implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mw0.h f191413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f191414e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191415f;

    public hj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, mw0.h hVar, boolean z16) {
        this.f191415f = chattingItemDyeingTemplate;
        this.f191413d = hVar;
        this.f191414e = z16;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        boolean z16 = this.f191413d.f307367a;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191415f;
        if (!z16) {
            g4Var.d(3, chattingItemDyeingTemplate.f190419s.q().getColor(R.color.f35572fp), chattingItemDyeingTemplate.f190419s.q().getString(R.string.hcx));
        } else if (this.f191414e) {
            g4Var.d(4, chattingItemDyeingTemplate.f190419s.q().getColor(R.color.f36314a31), chattingItemDyeingTemplate.f190419s.q().getString(R.string.hcm));
        } else {
            g4Var.d(3, chattingItemDyeingTemplate.f190419s.q().getColor(R.color.f35572fp), chattingItemDyeingTemplate.f190419s.q().getString(R.string.hcw));
        }
    }
}

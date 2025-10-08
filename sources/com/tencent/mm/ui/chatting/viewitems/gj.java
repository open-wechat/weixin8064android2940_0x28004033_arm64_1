package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.ui.chatting.view.FoldableCellLayout;

/* loaded from: classes7.dex */
public class gj implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FoldableCellLayout f191105d;

    /* renamed from: e */
    public final /* synthetic */ hx4.a0 f191106e;

    /* renamed from: f */
    public final /* synthetic */ ChattingItemDyeingTemplate f191107f;

    public gj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, FoldableCellLayout foldableCellLayout, hx4.a0 a0Var) {
        this.f191107f = chattingItemDyeingTemplate;
        this.f191105d = foldableCellLayout;
        this.f191106e = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f191105d.e(new fj(this));
    }
}

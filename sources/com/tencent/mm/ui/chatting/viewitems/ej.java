package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.ui.chatting.view.FoldableCellLayout;

/* loaded from: classes7.dex */
public class ej implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FoldableCellLayout f190938d;

    /* renamed from: e */
    public final /* synthetic */ hx4.d0 f190939e;

    /* renamed from: f */
    public final /* synthetic */ ChattingItemDyeingTemplate f190940f;

    public ej(ChattingItemDyeingTemplate chattingItemDyeingTemplate, FoldableCellLayout foldableCellLayout, hx4.d0 d0Var) {
        this.f190940f = chattingItemDyeingTemplate;
        this.f190938d = foldableCellLayout;
        this.f190939e = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f190938d.e(new dj(this));
    }
}

package com.tencent.mm.ui.chatting.component;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class f2 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187365d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f187366e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f187367f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g2 f187368g;

    public f2(g2 g2Var, com.tencent.mm.storage.i8 i8Var, LinkedList linkedList, LinkedList linkedList2) {
        this.f187368g = g2Var;
        this.f187365d = i8Var;
        this.f187366e = linkedList;
        this.f187367f = linkedList2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        this.f187368g.s0(this.f187365d, 2, this.f187366e, this.f187367f.size(), 0, 1, "");
    }
}

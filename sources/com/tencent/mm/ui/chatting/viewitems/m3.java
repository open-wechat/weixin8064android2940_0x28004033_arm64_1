package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingAskShareMvvmView;

/* loaded from: classes7.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju0.d f191758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(ju0.d dVar) {
        super(1);
        this.f191758d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        k3 holder = (k3) obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        ChattingAskShareMvvmView chattingAskShareMvvmView = holder.f191620b;
        if (chattingAskShareMvvmView != null) {
            chattingAskShareMvvmView.setViewModel(this.f191758d);
        }
        return oh5.f0.f319900a;
    }
}

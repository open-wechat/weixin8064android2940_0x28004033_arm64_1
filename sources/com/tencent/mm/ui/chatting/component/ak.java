package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public final class ak extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ kk f186995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(kk kkVar) {
        super(2);
        this.f186995d = kkVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int i16;
        nj oldStatus = (nj) obj;
        nj newStatus = (nj) obj2;
        kotlin.jvm.internal.o.g(oldStatus, "oldStatus");
        kotlin.jvm.internal.o.g(newStatus, "newStatus");
        LoadableTextView loadableTextView = this.f186995d.f187679m;
        if (loadableTextView == null) {
            kotlin.jvm.internal.o.o("resultTv");
            throw null;
        }
        if (newStatus == nj.f187856d) {
            loadableTextView.setText("");
            i16 = 4;
        } else {
            i16 = 0;
        }
        loadableTextView.setVisibility(i16);
        return oh5.f0.f319900a;
    }
}

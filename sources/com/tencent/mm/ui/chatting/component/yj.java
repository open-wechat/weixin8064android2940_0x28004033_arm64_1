package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public final class yj extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ kk f188390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj(kk kkVar) {
        super(2);
        this.f188390d = kkVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        nj oldStatus = (nj) obj;
        nj newStatus = (nj) obj2;
        kotlin.jvm.internal.o.g(oldStatus, "oldStatus");
        kotlin.jvm.internal.o.g(newStatus, "newStatus");
        nj njVar = nj.f187856d;
        kk kkVar = this.f188390d;
        if (newStatus == njVar) {
            TranslateControllerView translateControllerView = kkVar.f187678i;
            if (translateControllerView == null) {
                kotlin.jvm.internal.o.o("controllerView");
                throw null;
            }
            com.tencent.mm.sdk.platformtools.m2.j(translateControllerView.f186940e, "showLanguage: ", null);
            translateControllerView.post(new lj(translateControllerView));
        } else {
            TranslateControllerView translateControllerView2 = kkVar.f187678i;
            if (translateControllerView2 == null) {
                kotlin.jvm.internal.o.o("controllerView");
                throw null;
            }
            com.tencent.mm.sdk.platformtools.m2.j(translateControllerView2.f186940e, "hideLanguage: ", null);
            translateControllerView2.post(new kj(translateControllerView2));
        }
        return oh5.f0.f319900a;
    }
}

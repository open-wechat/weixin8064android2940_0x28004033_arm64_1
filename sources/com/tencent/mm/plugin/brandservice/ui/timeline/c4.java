package com.tencent.mm.plugin.brandservice.ui.timeline;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTimeLineSettingUI f88692d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(BizTimeLineSettingUI bizTimeLineSettingUI, Continuation continuation) {
        super(2, continuation);
        this.f88692d = bizTimeLineSettingUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c4(this.f88692d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((c4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return null;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.ui.base.preference.r preferenceScreen = this.f88692d.getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen);
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).m("biz_msg_rec_loading_pref", false);
        return null;
    }
}

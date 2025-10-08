package com.tencent.mm.plugin.voiceprint.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.w1;
import tw4.u7;

/* loaded from: classes.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f166195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VoicePrintStateSettingUI f166196e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(r3 r3Var, VoicePrintStateSettingUI voicePrintStateSettingUI, Continuation continuation) {
        super(2, continuation);
        this.f166195d = r3Var;
        this.f166196e = voicePrintStateSettingUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f166195d, this.f166196e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h0 h0Var = (h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f166195d.dismiss();
        int i16 = VoicePrintStateSettingUI.f166146g;
        VoicePrintStateSettingUI voicePrintStateSettingUI = this.f166196e;
        voicePrintStateSettingUI.getClass();
        m2.j("MicroMsg.VoicePrintStateSettingUI", "showError", null);
        u7.g(voicePrintStateSettingUI.getContext(), voicePrintStateSettingUI.getContext().getString(R.string.k9o));
        boolean z16 = (w1.p() & 131072) == 131072;
        m2.e("MicroMsg.VoicePrintStateSettingUI", "check error, show local state " + z16, null);
        VoicePrintStateSettingUI.K6(voicePrintStateSettingUI, z16);
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.voiceprint.ui;

import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f166197d;

    /* renamed from: e */
    public /* synthetic */ Object f166198e;

    /* renamed from: f */
    public final /* synthetic */ int f166199f;

    /* renamed from: g */
    public final /* synthetic */ VoicePrintStateSettingUI f166200g;

    /* renamed from: h */
    public final /* synthetic */ r3 f166201h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(int i16, VoicePrintStateSettingUI voicePrintStateSettingUI, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f166199f = i16;
        this.f166200g = voicePrintStateSettingUI;
        this.f166201h = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i0 i0Var = new i0(this.f166199f, this.f166200g, this.f166201h, continuation);
        i0Var.f166198e = obj;
        return i0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e4  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voiceprint.ui.i0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

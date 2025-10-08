package com.tencent.mm.pluginsdk.ui.chat;

import android.view.MotionEvent;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;

/* loaded from: classes3.dex */
public class f1 implements k55.r {

    /* renamed from: a */
    public final /* synthetic */ g1 f179995a;

    public f1(g1 g1Var) {
        this.f179995a = g1Var;
    }

    public void a(int i16, MotionEvent event) {
        SpeechInputLayout speechInputLayoutM0;
        SpeechInputLayout speechInputLayoutM02;
        j4 j4Var = this.f179995a.f180015a.D2;
        if (j4Var != null) {
            com.tencent.mm.ui.chatting.component.y6 y6Var = (com.tencent.mm.ui.chatting.component.y6) ((hx4.c0) j4Var.a().f315255c.a(hx4.c0.class));
            y6Var.getClass();
            kotlin.jvm.internal.o.g(event, "event");
            SpeechInputLayout speechInputLayoutM03 = y6Var.m0();
            boolean z16 = false;
            int curV2TStatus = speechInputLayoutM03 != null ? speechInputLayoutM03.getCurV2TStatus() : 0;
            int action = event.getAction();
            if (action == 0) {
                if (curV2TStatus == 0 || (speechInputLayoutM0 = y6Var.m0()) == null) {
                    return;
                }
                speechInputLayoutM0.d(0);
                return;
            }
            if (action == 1 || action == 3) {
                iw0.i iVar = y6Var.f188365i;
                if (iVar != null && iVar.f273169p && !iVar.a()) {
                    z16 = true;
                }
                if (!z16 || (speechInputLayoutM02 = y6Var.m0()) == null) {
                    return;
                }
                speechInputLayoutM02.d(1);
            }
        }
    }
}

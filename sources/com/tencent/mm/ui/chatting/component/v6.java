package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class v6 implements com.tencent.mm.pluginsdk.ui.a3 {

    /* renamed from: a */
    public final /* synthetic */ y6 f188236a;

    public v6(y6 y6Var) {
        this.f188236a = y6Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.a3
    public void a() {
        y6 y6Var = this.f188236a;
        TextView textViewK0 = y6Var.k0();
        if (textViewK0 != null && textViewK0.getVisibility() == 0) {
            y6Var.l0().C("show_btn_guide", true);
        }
        y6Var.q0(false);
    }

    @Override // com.tencent.mm.pluginsdk.ui.a3
    public void b(int i16) {
        SpeechInputLayout speechInputLayoutM0;
        y6 y6Var = this.f188236a;
        ChatFooter chatFooterJ0 = y6Var.j0();
        String lastText = chatFooterJ0 != null ? chatFooterJ0.getLastText() : null;
        if (!(lastText == null || wk5.n0.K(lastText)) || (speechInputLayoutM0 = y6Var.m0()) == null) {
            return;
        }
        speechInputLayoutM0.d(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.a3
    public void c() throws Resources.NotFoundException {
        ChatFooter chatFooterJ0 = this.f188236a.j0();
        if (chatFooterJ0 != null) {
            chatFooterJ0.X0();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.a3
    public void onHide() {
        y6 y6Var = this.f188236a;
        View viewI0 = y6.i0(y6Var);
        if (viewI0 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewI0, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/ChattingVoice2TxtComponent$initSpeechInputLayout$2", "onHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI0.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewI0, "com/tencent/mm/ui/chatting/component/ChattingVoice2TxtComponent$initSpeechInputLayout$2", "onHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        y6Var.q0(false);
    }

    @Override // com.tencent.mm.pluginsdk.ui.a3
    public void onShow() {
        y6 y6Var = this.f188236a;
        View viewI0 = y6.i0(y6Var);
        if (viewI0 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewI0, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/ChattingVoice2TxtComponent$initSpeechInputLayout$2", "onShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI0.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewI0, "com/tencent/mm/ui/chatting/component/ChattingVoice2TxtComponent$initSpeechInputLayout$2", "onShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            jw0.j.f284401a.b(viewI0, 1, y6Var.f186947d.v());
            if (y6Var.f188369p) {
                return;
            }
            y6Var.q0(false);
        }
    }
}

package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class s1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180207d;

    public s1(ChatFooter chatFooter) {
        this.f180207d = chatFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$38", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        iq.b.f271872c = true;
        ChatFooter chatFooter = this.f180207d;
        v4 v4Var = chatFooter.Q;
        if (v4Var != null) {
            v4Var.p(view);
        }
        if (chatFooter.O1 == 2) {
            chatFooter.X0();
        } else {
            if (chatFooter.V) {
                chatFooter.e0();
            }
            chatFooter.V0();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_EMOJI_CAPTURE_OUTER_EMOJI_BUTTON_RED_DOT_BOOLEAN;
            if (!r2VarD.o(y2Var, false)) {
                rg0.j1.u().d().x(y2Var, Boolean.TRUE);
                View viewFindViewById = chatFooter.f179681e.findViewById(R.id.bqs);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$38", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$38", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$38", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

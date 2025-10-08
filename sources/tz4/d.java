package tz4;

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.qd;
import com.tencent.mm.ui.chatting.viewitems.wp;

/* loaded from: classes7.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final void a(nx4.c ui6, LinearLayout autoTranslationButton, TextView autoTranslationText, i8 msg, Activity context) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(autoTranslationButton, "autoTranslationButton");
        kotlin.jvm.internal.o.g(autoTranslationText, "autoTranslationText");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(context, "context");
        d8 d8Var = msg.W1;
        if (d8Var instanceof wp) {
            b(((wp) d8Var).f192992e, autoTranslationButton, autoTranslationText, msg, context);
            autoTranslationButton.setOnClickListener(new b(context, msg, d8Var, ui6));
        } else if (d8Var instanceof qd) {
            b(((qd) d8Var).f192163f, autoTranslationButton, autoTranslationText, msg, context);
            autoTranslationButton.setOnClickListener(new c(context, msg, d8Var, ui6));
        }
    }

    public final void b(int i16, LinearLayout linearLayout, TextView textView, i8 i8Var, Activity activity) {
        if (i16 == 1) {
            linearLayout.setVisibility(0);
            textView.setText(is4.a.r(activity, R.string.ncw));
            m2.j("MicroMsg.ChattingItemTextFrom", "auto translation tail button at " + i8Var.getMsgId() + ": " + ((Object) textView.getText()), null);
            return;
        }
        if (i16 != 2) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        textView.setText(is4.a.r(activity, R.string.nbm));
        m2.j("MicroMsg.ChattingItemTextFrom", "auto translation tail button at " + i8Var.getMsgId() + ": " + ((Object) textView.getText()), null);
    }
}

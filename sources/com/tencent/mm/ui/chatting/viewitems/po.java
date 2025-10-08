package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class po {
    public po(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.CharSequence] */
    public final void a(nx4.c ui6, nx0.j0 j0Var, lo holder) {
        String str;
        String str2;
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(holder, "holder");
        String str3 = "";
        if (j0Var == null || (str = j0Var.f315050a) == null) {
            str = "";
        }
        ImageView imageView = holder.f191740b;
        if (imageView != null) {
            imageView.setBackgroundResource(R.drawable.bhm);
        }
        a0.P(holder.f191740b, str);
        TextView textView = holder.f191743e;
        if (textView != null) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Activity activityG = ui6.g();
            if (j0Var != null && (str2 = j0Var.f315051b) != null) {
                str3 = str2;
            }
            TextView textView2 = holder.f191743e;
            kotlin.jvm.internal.o.d(textView2);
            float textSize = textView2.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG, str3, textSize));
        }
        TextView textView3 = holder.f191741c;
        if (textView3 != null) {
            textView3.setText(R.string.b4x);
        }
        String str4 = j0Var != null ? j0Var.f315054e : null;
        String str5 = j0Var != null ? j0Var.f315055f : null;
        String strSa = str5;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            mx0.b0 b0Var = (mx0.b0) bv4.n0.c(mx0.b0.class);
            Activity activityG2 = ui6.g();
            TextView textView4 = holder.f191742d;
            kotlin.jvm.internal.o.d(textView4);
            strSa = ((ox0.i2) b0Var).Sa(activityG2, str4, str5, textView4.getTextSize());
        }
        if (strSa == null || strSa.length() == 0) {
            TextView textView5 = holder.f191742d;
            if (textView5 == null) {
                return;
            }
            textView5.setVisibility(8);
            return;
        }
        TextView textView6 = holder.f191742d;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        TextView textView7 = holder.f191742d;
        if (textView7 == null) {
            return;
        }
        textView7.setText(strSa);
    }

    public final void b(nx4.c ui6, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        if (i8Var == null) {
            return;
        }
        Intent intent = new Intent(ui6.g(), (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_content", nt0.g9.l(ui6.B(), i8Var.j(), i8Var.J0()));
        intent.putExtra("Retr_Msg_Type", 8);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(ui6, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemOpenIMKefuNameCard$Companion", "transmitCard", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ui6.W((Intent) arrayList.get(0));
        ie0.a.f(ui6, "com/tencent/mm/ui/chatting/viewitems/ChattingItemOpenIMKefuNameCard$Companion", "transmitCard", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}

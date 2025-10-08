package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ResendAllFailNormalMsgEvent;

/* loaded from: classes7.dex */
public class u7 implements DialogInterface.OnClickListener {
    public u7(w7 w7Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        new ResendAllFailNormalMsgEvent().e();
    }
}

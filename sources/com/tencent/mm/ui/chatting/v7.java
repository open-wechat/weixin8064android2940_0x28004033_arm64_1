package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.OmitAllFailNormalMsgEvent;

/* loaded from: classes7.dex */
public class v7 implements DialogInterface.OnClickListener {
    public v7(w7 w7Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        new OmitAllFailNormalMsgEvent().e();
    }
}

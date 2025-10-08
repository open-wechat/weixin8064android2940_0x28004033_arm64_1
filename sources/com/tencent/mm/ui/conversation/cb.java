package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ResendAllFailNormalMsgEvent;

/* loaded from: classes7.dex */
public class cb implements DialogInterface.OnClickListener {
    public cb(eb ebVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        new ResendAllFailNormalMsgEvent().e();
    }
}

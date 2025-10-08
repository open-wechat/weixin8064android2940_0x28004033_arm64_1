package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.OmitAllFailNormalMsgEvent;

/* loaded from: classes7.dex */
public class db implements DialogInterface.OnClickListener {
    public db(eb ebVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        new OmitAllFailNormalMsgEvent().e();
    }
}

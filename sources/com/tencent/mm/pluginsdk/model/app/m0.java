package com.tencent.mm.pluginsdk.model.app;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ResendMsgEvent;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class m0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i8 f178737d;

    public m0(i8 i8Var) {
        this.f178737d = i8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ResendMsgEvent resendMsgEvent = new ResendMsgEvent();
        resendMsgEvent.f52051g.f214287a = this.f178737d;
        resendMsgEvent.e();
    }
}

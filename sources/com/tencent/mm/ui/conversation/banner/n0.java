package com.tencent.mm.ui.conversation.banner;

import android.content.DialogInterface;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes7.dex */
public class n0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o0 f194654d;

    public n0(o0 o0Var) {
        this.f194654d = o0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        j1.u().d().x(y2.USERINFO_STORAGE_PERMISSION_BANNER_1_CLOSED_FLAG_BOOLEAN_SYNC, Boolean.TRUE);
        this.f194654d.j();
    }
}

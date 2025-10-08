package com.tencent.mm.ui.chatting;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class r6 implements com.tencent.mm.pluginsdk.ui.tools.o6 {

    /* renamed from: a */
    public final /* synthetic */ t6 f190090a;

    public r6(t6 t6Var) {
        this.f190090a = t6Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.o6
    public void a() {
        this.f190090a.f190183g.setText(R.string.azq);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.o6
    public void onSuccess(int i16) {
        t6 t6Var = this.f190090a;
        t6Var.f190186j = i16;
        t6Var.c();
    }
}

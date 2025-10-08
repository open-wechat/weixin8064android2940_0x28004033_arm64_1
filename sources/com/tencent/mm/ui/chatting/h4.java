package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class h4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f189584d;

    public h4(d4 d4Var) {
        this.f189584d = d4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.multitalk.model.y yVar = (com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class);
        d4 d4Var = this.f189584d;
        if (!((com.tencent.mm.plugin.multitalk.model.d2) yVar).ya(d4Var.E())) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            co.a.makeText(context, context.getString(R.string.f48409h34), 0).show();
            return;
        }
        com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE.Z = new h4$$a();
        if (((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).fa(d4Var.E())) {
            return;
        }
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        co.a.makeText(context2, context2.getString(R.string.h1k), 0).show();
    }
}

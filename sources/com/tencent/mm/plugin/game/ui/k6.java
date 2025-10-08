package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class k6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f133009d;

    /* renamed from: e */
    public final /* synthetic */ m6 f133010e;

    public k6(m6 m6Var, String str) {
        this.f133010e = m6Var;
        this.f133009d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m6 m6Var = this.f133010e;
        aw2.f.u(m6Var.f133036d, this.f133009d);
        Context context = m6Var.f133036d;
        com.tencent.mm.plugin.game.model.b bVar = m6Var.f133037e;
        com.tencent.mm.game.report.l.g(context, bVar.f131779h2, bVar.f131780i2, bVar.f131781j2, 17, bVar.field_appId, m6Var.f133039g, bVar.f131777f2, bVar.f131788q2);
    }
}

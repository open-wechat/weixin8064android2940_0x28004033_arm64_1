package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f69568d;

    /* renamed from: e */
    public final /* synthetic */ j f69569e;

    public h(j jVar, Context context) {
        this.f69569e = jVar;
        this.f69568d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        j jVar = this.f69569e;
        com.tencent.mm.modelbase.n1 n1VarC = jVar.c(jVar.f69623c, jVar.f69622b.getSecImgCode());
        rg0.j1.d().g(n1VarC);
        Context context = this.f69568d;
        tw4.e1.P(context, context.getString(R.string.yv), this.f69568d.getString(R.string.gic), true, true, new g(this, n1VarC));
    }
}

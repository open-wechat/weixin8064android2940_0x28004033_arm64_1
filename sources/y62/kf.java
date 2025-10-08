package y62;

import android.content.Context;
import android.content.DialogInterface;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class kf implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ag f431107d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f431108e;

    /* renamed from: f */
    public final /* synthetic */ zw2 f431109f;

    public kf(ag agVar, kotlin.jvm.internal.c0 c0Var, zw2 zw2Var) {
        this.f431107d = agVar;
        this.f431108e = c0Var;
        this.f431109f = zw2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        ag agVar = this.f431107d;
        com.tencent.mm.sdk.platformtools.m2.j(agVar.f430229m, "dialog ok isInstall:" + this.f431108e.f292771d, null);
        com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
        Context contextB3 = agVar.B3();
        String string = this.f431109f.getString(3);
        if (string == null) {
            string = "";
        }
        b3Var.c(contextB3, string);
        if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
            com.tencent.mm.plugin.finder.assist.x2.f97169a.b(8);
        }
    }
}

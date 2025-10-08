package vz4;

import android.content.DialogInterface;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class k implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f387686d;

    /* renamed from: e */
    public final /* synthetic */ i8 f387687e;

    /* renamed from: f */
    public final /* synthetic */ l f387688f;

    /* renamed from: g */
    public final /* synthetic */ String f387689g;

    public k(nx4.c cVar, i8 i8Var, l lVar, String str) {
        this.f387686d = cVar;
        this.f387687e = i8Var;
        this.f387688f = lVar;
        this.f387689g = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        l lVar = this.f387688f;
        nx4.c cVar = this.f387686d;
        i8 i8Var = this.f387687e;
        com.tencent.mm.ui.chatting.viewitems.x1.c(cVar, i8Var, lVar.w(cVar, i8Var));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17509, 2, this.f387689g);
    }
}
